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
        require(parsed.optInt("databaseVersion") == AppDatabase.SCHEMA_VERSION) {
            "This backup was made by an incompatible database version."
        }
        val tables = parsed.optJSONObject("tables") ?: throw IllegalArgumentException("Backup data is missing.")

        database.withTransaction {
            val sqlite = database.openHelper.writableDatabase
            val schema = TABLES.associateWith { readColumns(sqlite, it) }
            require(tables.length() == TABLES.size && tables.keys().asSequence().toSet() == TABLES.toSet()) {
                "Backup does not contain the expected database tables."
            }
            val validated = TABLES.associateWith { table ->
                validateTable(table, tables.getJSONArray(table), schema.getValue(table))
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
