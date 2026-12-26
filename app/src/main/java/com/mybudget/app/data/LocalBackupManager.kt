package com.mybudget.app.data

import android.content.ContentResolver
import android.net.Uri
import androidx.room.withTransaction
import androidx.sqlite.db.SupportSQLiteDatabase
import java.io.ByteArrayOutputStream
import java.io.IOException
import java.nio.charset.StandardCharsets
import java.security.SecureRandom
import java.util.LinkedHashMap
import javax.crypto.AEADBadTagException
import javax.crypto.Cipher
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.PBEKeySpec
import javax.crypto.spec.SecretKeySpec
import org.json.JSONArray
import org.json.JSONObject

class LocalBackupManager(private val database: AppDatabase) {
    suspend fun export(resolver: ContentResolver, destination: Uri, passphrase: CharArray) {
        requirePassphrase(passphrase)
        val snapshot = database.withTransaction {
            createSnapshot(database.openHelper.readableDatabase)
        }
        val encrypted = BackupCrypto.encrypt(snapshot.toByteArray(StandardCharsets.UTF_8), passphrase)
        val output = resolver.openOutputStream(destination)
            ?: throw IOException("The selected backup destination could not be opened.")
        output.use { it.write(encrypted) }
    }

    suspend fun restore(resolver: ContentResolver, source: Uri, passphrase: CharArray) {
        requirePassphrase(passphrase)
        val input = resolver.openInputStream(source)
            ?: throw IOException("The selected backup file could not be opened.")
        val encrypted = input.use { readLimited(it, MAX_BACKUP_BYTES) }
        val plaintext = BackupCrypto.decrypt(encrypted, passphrase)
        val parsed = JSONObject(String(plaintext, StandardCharsets.UTF_8))
        require(parsed.optInt("formatVersion") == FORMAT_VERSION) { "Unsupported backup format." }
        val sourceDatabaseVersion = parsed.optInt("databaseVersion")
        require(sourceDatabaseVersion == 5 || sourceDatabaseVersion == 6) {
            "This backup was made by an incompatible database version."
        }
        val tables = parsed.optJSONObject("tables") ?: throw IllegalArgumentException("Backup data is missing.")

        database.withTransaction {
            val sqlite = database.openHelper.writableDatabase
            val schema = TABLES.associateWith { readColumns(sqlite, it) }
            require(tables.length() == TABLES.size && tables.keys().asSequence().toSet() == TABLES.toSet()) {
                "Backup does not contain the expected database tables."
            }
            TABLES.forEach { table ->
                val liveColumns = schema.getValue(table)
                val expectedColumns = V6_COLUMNS.getValue(table)
                require(liveColumns.size == expectedColumns.size) {
                    "The current database does not match the expected v6 schema."
                }
                expectedColumns.forEachIndexed { index, expected ->
                    val live = liveColumns[index]
                    require(
                        live.name == expected.name &&
                            live.type == expected.type &&
                            live.notNull == expected.notNull &&
                            live.primaryKey == expected.primaryKey
                    ) { "The current database does not match the expected v6 schema." }
                }
            }
            val validated = TABLES.associateWith { table ->
                val sourceRows = tables.getJSONArray(table)
                val sourceColumns = if (sourceDatabaseVersion == 5) {
                    V5_COLUMNS.getValue(table)
                } else {
                    V6_COLUMNS.getValue(table)
                }
                val sourceValidated = validateTable(table, sourceRows, sourceColumns)
                if (sourceDatabaseVersion == 5) {
                    val compatibleRows = addVersion6Defaults(table, sourceRows)
                    validateTable(table, compatibleRows, V6_COLUMNS.getValue(table))
                } else {
                    sourceValidated
                }
            }
            TABLES.asReversed().forEach { table -> sqlite.execSQL("DELETE FROM \"$table\"") }
            TABLES.forEach { table ->
                val columns = schema.getValue(table)
                validated.getValue(table).forEach { row ->
                    insertRow(sqlite, table, columns, row)
                }
            }
        }
    }

    private fun createSnapshot(sqlite: SupportSQLiteDatabase): String {
        val integrity = sqlite.query("PRAGMA integrity_check")
        val integrityResult = integrity.use { if (it.moveToFirst()) it.getString(0) else null }
        check(integrityResult == "ok") { "Local database integrity check failed; backup was not created." }
        val root = JSONObject()
            .put("formatVersion", FORMAT_VERSION)
            .put("databaseVersion", AppDatabase.SCHEMA_VERSION)
        val tables = JSONObject()
        for (table in TABLES) {
            val rows = JSONArray()
            val cursor = sqlite.query("SELECT * FROM \"$table\"")
            cursor.use {
                val columns = (0 until it.columnCount).map(it::getColumnName)
                while (it.moveToNext()) {
                    val row = JSONObject()
                    columns.forEachIndexed { index, name ->
                        when (it.getType(index)) {
                            android.database.Cursor.FIELD_TYPE_NULL -> row.put(name, JSONObject.NULL)
                            android.database.Cursor.FIELD_TYPE_INTEGER -> row.put(name, it.getLong(index))
                            android.database.Cursor.FIELD_TYPE_FLOAT -> row.put(name, it.getDouble(index))
                            android.database.Cursor.FIELD_TYPE_STRING -> row.put(name, it.getString(index))
                            android.database.Cursor.FIELD_TYPE_BLOB -> throw IllegalStateException("Unexpected binary value in $table.")
                        }
                    }
                    rows.put(row)
                    require(rows.length() <= MAX_ROWS_PER_TABLE) { "Too many rows in $table to export." }
                }
            }
            tables.put(table, rows)
        }
        return root.put("tables", tables).toString()
    }

    private fun readColumns(sqlite: SupportSQLiteDatabase, table: String): List<Column> {
        val cursor = sqlite.query("PRAGMA table_info(\"$table\")")
        return cursor.use {
            buildList {
                while (it.moveToNext()) {
                    add(
                        Column(
                            name = it.getString(it.getColumnIndexOrThrow("name")),
                            type = it.getString(it.getColumnIndexOrThrow("type")).uppercase(),
                            notNull = it.getInt(it.getColumnIndexOrThrow("notnull")) != 0,
                            primaryKey = it.getInt(it.getColumnIndexOrThrow("pk")) != 0
                        )
                    )
                }
            }
        }
    }

    private fun addVersion6Defaults(table: String, rows: JSONArray): JSONArray {
            val result = JSONArray()
            for (index in 0 until rows.length()) {
                val row = JSONObject(rows.getJSONObject(index).toString())
                when (table) {
                    "accounts" -> {
                        row.put("bankName", JSONObject.NULL)
                        row.put("accountNumber", JSONObject.NULL)
                        row.put("actualBankCheckLaari", JSONObject.NULL)
                        row.put("archivedAt", JSONObject.NULL)
                    }
                    "account_entries" -> {
                        row.put("entryType", JSONObject.NULL)
                        row.put("subType", JSONObject.NULL)
                        row.put("month", JSONObject.NULL)
                        row.put("date", JSONObject.NULL)
                        row.put("transferId", JSONObject.NULL)
                        row.put("counterAccountId", JSONObject.NULL)
                        row.put("counterAccountArchived", 0)
                        row.put("counterAccountName", JSONObject.NULL)
                    }
                }
                result.put(row)
            }
            return result
    }

    private fun validateTable(table: String, array: JSONArray, columns: List<Column>): List<Map<String, Any?>> {
        require(array.length() <= MAX_ROWS_PER_TABLE) { "Backup has too many rows in a table." }
        val expectedColumns = columns.map { it.name }.toSet()
        return (0 until array.length()).map { index ->
            val row = array.optJSONObject(index) ?: throw IllegalArgumentException("Backup contains a malformed row.")
            require(row.keys().asSequence().toSet() == expectedColumns) { "Backup row columns do not match the database." }
            val values = LinkedHashMap<String, Any?>()
            columns.forEach { column ->
                val value = row.get(column.name).let { if (it === JSONObject.NULL) null else it }
                require(!column.notNull || value != null) { "Backup is missing required data." }
                if (value != null) {
                    when {
                        column.type.contains("INT") -> require(value is Number && value.toDouble().isFinite() && value.toDouble() == value.toLong().toDouble()) {
                            "Backup contains an invalid integer value."
                        }
                        column.type.contains("TEXT") -> require(value is String) { "Backup contains invalid text data." }
                        column.type.contains("REAL") -> require(value is Number && value.toDouble().isFinite()) {
                            "Backup contains an invalid number."
                        }
                    }
                }
                values[column.name] = value
            }
            validateDomainRow(table, values)
            values
        }
    }

    private fun validateDomainRow(table: String, row: Map<String, Any?>) {
        fun integer(name: String): Long = (row[name] as? Number)?.toLong()
            ?: throw IllegalArgumentException("Backup is missing numeric $name data.")
        fun optionalInteger(name: String): Long? = (row[name] as? Number)?.toLong()
        fun text(name: String): String = row[name] as? String
            ?: throw IllegalArgumentException("Backup is missing $name data.")

        when (table) {
            "transactions" -> {
                require(integer("amountLaari") > 0)
                require(text("kind") in setOf(
                    TransactionKind.EXPENSE,
                    TransactionKind.INCOME,
                    TransactionKind.TRANSFER,
                    TransactionKind.BUDGET_FUNDING,
                    TransactionKind.BUDGET_RETURN
                ))
                require(text("status") in setOf("active", "deleted"))
            }
            "account_entries" -> require(text("status") in setOf("active", "deleted"))
            "budgets" -> {
                require(integer("budgetLimitLaari") >= 0)
                require(integer("spentLaari") >= 0)
                require(integer("fundedLaari") >= 0)
                require(integer("returnedLaari") in 0..integer("fundedLaari"))
            }
            "savings_goals" -> {
                require(integer("targetLaari") > 0)
                require(integer("savedLaari") >= 0)
            }
            "shopping_items" -> {
                val quantity = (row["quantity"] as? Number)?.toDouble()
                    ?: throw IllegalArgumentException("Backup contains an invalid shopping quantity.")
                require(quantity.isFinite() && quantity > 0)
                require(integer("unitPriceLaari") >= 0)
            }
            "price_records" -> require(integer("priceLaari") >= 0)
            "bills" -> require(integer("amountLaari") > 0)
            "bill_payments" -> require(integer("amountLaari") > 0)
            "receipt_records" -> {
                require(optionalInteger("totalLaari")?.let { it > 0 } != false)
                require(optionalInteger("gstLaari")?.let { it >= 0 } != false)
            }
            "receipt_items" -> {
                require(integer("quantityMilli") > 0)
                require(optionalInteger("unitPriceLaari")?.let { it >= 0 } != false)
                require(optionalInteger("totalLaari")?.let { it >= 0 } != false)
            }
            "categories" -> require(integer("monthlyLimitLaari") >= 0)
            "duplicate_payment_alerts" -> {
                require(integer("amountLaari") > 0)
                require(integer("windowMinutes") in listOf(5L, 10L, 15L, 30L))
            }
        }
    }

    private fun insertRow(
        sqlite: SupportSQLiteDatabase,
        table: String,
        columns: List<Column>,
        row: Map<String, Any?>
    ) {
        val names = columns.joinToString(",") { "\"${it.name}\"" }
        val placeholders = columns.joinToString(",") { "?" }
        val statement = sqlite.compileStatement("INSERT INTO \"$table\" ($names) VALUES ($placeholders)")
        try {
            columns.forEachIndexed { index, column ->
                when (val value = row[column.name]) {
                    null -> statement.bindNull(index + 1)
                    is String -> statement.bindString(index + 1, value)
                    is Boolean -> statement.bindLong(index + 1, if (value) 1 else 0)
                    is Number -> if (column.type.contains("INT")) {
                        statement.bindLong(index + 1, value.toLong())
                    } else {
                        statement.bindDouble(index + 1, value.toDouble())
                    }
                    else -> throw IllegalArgumentException("Backup contains an unsupported field value.")
                }
            }
            statement.executeInsert()
        } finally {
            statement.close()
        }
    }

    private fun readLimited(input: java.io.InputStream, maxBytes: Int): ByteArray {
        val output = ByteArrayOutputStream()
        val buffer = ByteArray(DEFAULT_BUFFER_SIZE)
        var total = 0
        while (true) {
            val count = input.read(buffer)
            if (count < 0) break
            total += count
            require(total <= maxBytes) { "Backup file exceeds the supported size." }
            output.write(buffer, 0, count)
        }
        return output.toByteArray()
    }

    private fun requirePassphrase(passphrase: CharArray) {
        require(passphrase.size >= 12) { "Use a backup passphrase with at least 12 characters." }
    }

    private data class Column(val name: String, val type: String, val notNull: Boolean, val primaryKey: Boolean)

    companion object {
        private const val FORMAT_VERSION = 1
        private const val MAX_BACKUP_BYTES = 50 * 1024 * 1024
        private const val MAX_ROWS_PER_TABLE = 100_000
        private val V5_COLUMNS = mapOf(
            "transactions" to listOf(
                Column("id", "TEXT", true, true),
                Column("amountLaari", "INTEGER", true, false),
                Column("description", "TEXT", true, false),
                Column("category", "TEXT", true, false),
                Column("timestamp", "INTEGER", true, false),
                Column("monthKey", "TEXT", true, false),
                Column("mode", "TEXT", true, false),
                Column("familyId", "TEXT", false, false),
                Column("accountId", "TEXT", false, false),
                Column("accountTransactionId", "TEXT", false, false),
                Column("source", "TEXT", true, false),
                Column("status", "TEXT", true, false),
                Column("deletedAt", "INTEGER", false, false),
                Column("kind", "TEXT", true, false),
                Column("referenceHash", "TEXT", false, false)
            ),
            "accounts" to listOf(
                Column("id", "TEXT", true, true),
                Column("name", "TEXT", true, false),
                Column("type", "TEXT", true, false),
                Column("openingBalanceLaari", "INTEGER", true, false),
                Column("status", "TEXT", true, false)
            ),
            "account_entries" to listOf(
                Column("id", "TEXT", true, true),
                Column("accountId", "TEXT", true, false),
                Column("linkedTransactionId", "TEXT", false, false),
                Column("deltaLaari", "INTEGER", true, false),
                Column("description", "TEXT", true, false),
                Column("timestamp", "INTEGER", true, false),
                Column("status", "TEXT", true, false)
            ),
            "budgets" to listOf(
                Column("monthKey", "TEXT", true, true),
                Column("mode", "TEXT", true, true),
                Column("familyId", "TEXT", false, false),
                Column("budgetLimitLaari", "INTEGER", true, false),
                Column("spentLaari", "INTEGER", true, false),
                Column("fundedLaari", "INTEGER", true, false),
                Column("returnedLaari", "INTEGER", true, false)
            ),
            "savings_goals" to listOf(
                Column("id", "TEXT", true, true),
                Column("name", "TEXT", true, false),
                Column("targetLaari", "INTEGER", true, false),
                Column("savedLaari", "INTEGER", true, false),
                Column("accountId", "TEXT", false, false),
                Column("status", "TEXT", true, false)
            ),
            "shopping_items" to listOf(
                Column("id", "TEXT", true, true),
                Column("name", "TEXT", true, false),
                Column("quantity", "REAL", true, false),
                Column("unit", "TEXT", true, false),
                Column("unitPriceLaari", "INTEGER", true, false),
                Column("category", "TEXT", true, false),
                Column("purchased", "INTEGER", true, false),
                Column("mode", "TEXT", true, false),
                Column("familyId", "TEXT", false, false)
            ),
            "price_records" to listOf(
                Column("id", "TEXT", true, true),
                Column("productName", "TEXT", true, false),
                Column("shopName", "TEXT", true, false),
                Column("unit", "TEXT", true, false),
                Column("packageSize", "TEXT", false, false),
                Column("priceLaari", "INTEGER", true, false),
                Column("timestamp", "INTEGER", true, false)
            ),
            "bills" to listOf(
                Column("id", "TEXT", true, true),
                Column("name", "TEXT", true, false),
                Column("amountLaari", "INTEGER", true, false),
                Column("dueDate", "INTEGER", true, false),
                Column("recurrence", "TEXT", true, false),
                Column("paid", "INTEGER", true, false),
                Column("category", "TEXT", true, false),
                Column("status", "TEXT", true, false)
            ),
            "plans" to listOf(
                Column("id", "TEXT", true, true),
                Column("name", "TEXT", true, false),
                Column("dueDate", "INTEGER", false, false),
                Column("priority", "TEXT", true, false),
                Column("reminderEnabled", "INTEGER", true, false),
                Column("completed", "INTEGER", true, false)
            ),
            "receipt_records" to listOf(
                Column("id", "TEXT", true, true),
                Column("shopName", "TEXT", false, false),
                Column("receiptDate", "INTEGER", false, false),
                Column("totalLaari", "INTEGER", false, false),
                Column("gstLaari", "INTEGER", false, false),
                Column("uncertainTax", "INTEGER", true, false),
                Column("rawText", "TEXT", true, false),
                Column("confirmedByUser", "INTEGER", true, false),
                Column("timestamp", "INTEGER", true, false),
                Column("mode", "TEXT", true, false),
                Column("familyId", "TEXT", false, false)
            ),
            "duplicate_payment_alerts" to listOf(
                Column("id", "TEXT", true, true),
                Column("firstTransactionId", "TEXT", true, false),
                Column("secondTransactionId", "TEXT", true, false),
                Column("amountLaari", "INTEGER", true, false),
                Column("merchantName", "TEXT", false, false),
                Column("windowMinutes", "INTEGER", true, false),
                Column("status", "TEXT", true, false),
                Column("timestamp", "INTEGER", true, false)
            ),
            "categories" to listOf(
                Column("mode", "TEXT", true, true),
                Column("name", "TEXT", true, true),
                Column("monthlyLimitLaari", "INTEGER", true, false),
                Column("color", "TEXT", true, false)
            ),
            "bill_payments" to listOf(
                Column("id", "TEXT", true, true),
                Column("billId", "TEXT", true, false),
                Column("amountLaari", "INTEGER", true, false),
                Column("paidAt", "INTEGER", true, false),
                Column("method", "TEXT", true, false),
                Column("note", "TEXT", false, false)
            ),
            "receipt_items" to listOf(
                Column("id", "TEXT", true, true),
                Column("receiptId", "TEXT", true, false),
                Column("description", "TEXT", true, false),
                Column("quantityMilli", "INTEGER", true, false),
                Column("unitPriceLaari", "INTEGER", false, false),
                Column("totalLaari", "INTEGER", false, false),
                Column("userConfirmed", "INTEGER", true, false)
            )
        )

        private val V6_COLUMNS = mapOf(
            "transactions" to V5_COLUMNS.getValue("transactions"),
            "accounts" to V5_COLUMNS.getValue("accounts") + listOf(
                Column("bankName", "TEXT", false, false),
                Column("accountNumber", "TEXT", false, false),
                Column("actualBankCheckLaari", "INTEGER", false, false),
                Column("archivedAt", "INTEGER", false, false)
            ),
            "account_entries" to V5_COLUMNS.getValue("account_entries") + listOf(
                Column("entryType", "TEXT", false, false),
                Column("subType", "TEXT", false, false),
                Column("month", "TEXT", false, false),
                Column("date", "TEXT", false, false),
                Column("transferId", "TEXT", false, false),
                Column("counterAccountId", "TEXT", false, false),
                Column("counterAccountArchived", "INTEGER", true, false),
                Column("counterAccountName", "TEXT", false, false)
            ),
            "budgets" to V5_COLUMNS.getValue("budgets"),
            "savings_goals" to V5_COLUMNS.getValue("savings_goals"),
            "shopping_items" to V5_COLUMNS.getValue("shopping_items"),
            "price_records" to V5_COLUMNS.getValue("price_records"),
            "bills" to V5_COLUMNS.getValue("bills"),
            "plans" to V5_COLUMNS.getValue("plans"),
            "receipt_records" to V5_COLUMNS.getValue("receipt_records"),
            "duplicate_payment_alerts" to V5_COLUMNS.getValue("duplicate_payment_alerts"),
            "categories" to V5_COLUMNS.getValue("categories"),
            "bill_payments" to V5_COLUMNS.getValue("bill_payments"),
            "receipt_items" to V5_COLUMNS.getValue("receipt_items")
        )
        private val TABLES = listOf(
            "transactions",
            "accounts",
            "account_entries",
            "budgets",
            "savings_goals",
            "shopping_items",
            "price_records",
            "bills",
            "plans",
            "receipt_records",
            "duplicate_payment_alerts",
            "categories",
            "bill_payments",
            "receipt_items"
        )
    }
}

internal object BackupCrypto {
    private val MAGIC = "MYBUDGET".toByteArray(StandardCharsets.US_ASCII)
    private const val SALT_BYTES = 16
    private const val NONCE_BYTES = 12
    private const val KEY_BITS = 256
    private const val ITERATIONS = 150_000

    fun encrypt(plaintext: ByteArray, passphrase: CharArray): ByteArray {
        require(passphrase.size >= 12) { "Use a backup passphrase with at least 12 characters." }
        val random = SecureRandom()
        val salt = ByteArray(SALT_BYTES).also(random::nextBytes)
        val nonce = ByteArray(NONCE_BYTES).also(random::nextBytes)
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.ENCRYPT_MODE, deriveKey(passphrase, salt), GCMParameterSpec(128, nonce))
        val encrypted = cipher.doFinal(plaintext)
        return MAGIC + byteArrayOf(1) + salt + nonce + encrypted
    }

    fun decrypt(encrypted: ByteArray, passphrase: CharArray): ByteArray {
        require(passphrase.size >= 12) { "Use the backup passphrase with at least 12 characters." }
        val headerSize = MAGIC.size + 1 + SALT_BYTES + NONCE_BYTES
        require(encrypted.size > headerSize && encrypted.copyOfRange(0, MAGIC.size).contentEquals(MAGIC)) {
            "This is not a MY BUDGET backup file."
        }
        require(encrypted[MAGIC.size] == 1.toByte()) { "Unsupported backup encryption version." }
        val saltStart = MAGIC.size + 1
        val nonceStart = saltStart + SALT_BYTES
        val salt = encrypted.copyOfRange(saltStart, nonceStart)
        val nonce = encrypted.copyOfRange(nonceStart, headerSize)
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.DECRYPT_MODE, deriveKey(passphrase, salt), GCMParameterSpec(128, nonce))
        return try {
            cipher.doFinal(encrypted, headerSize, encrypted.size - headerSize)
        } catch (_: AEADBadTagException) {
            throw IllegalArgumentException("The passphrase is incorrect or the backup file is damaged.")
        }
    }

    private fun deriveKey(passphrase: CharArray, salt: ByteArray): SecretKeySpec {
        val spec = PBEKeySpec(passphrase, salt, ITERATIONS, KEY_BITS)
        return try {
            val bytes = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).encoded
            SecretKeySpec(bytes, "AES")
        } finally {
            spec.clearPassword()
        }
    }
}
