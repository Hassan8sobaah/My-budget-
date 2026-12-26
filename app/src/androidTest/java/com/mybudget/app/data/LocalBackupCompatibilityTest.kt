package com.mybudget.app.data

import android.net.Uri
import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import kotlinx.coroutines.runBlocking
import org.json.JSONArray
import org.json.JSONObject
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File

@RunWith(AndroidJUnit4::class)
class LocalBackupCompatibilityTest {
    private val context = InstrumentationRegistry.getInstrumentation().targetContext
    private val dbName = "backup-compat-v6-test.db"
    private val passphrase = "long-enough-test-passphrase".toCharArray()

    @After
    fun tearDown() {
        context.deleteDatabase(dbName)
        context.cacheDir.listFiles()?.forEach { file ->
            if (file.name.startsWith("my-budget-test-")) file.delete()
        }
    }

    @Test
    fun restoresValidV5BackupAndDefaultsV6Fields() = runBlocking {
        val db = openDatabase()
        val backup = writeEncryptedBackup(
            "my-budget-test-v5.backup",
            buildBackupJson(
                databaseVersion = 5,
                includeUnknownAccountColumn = false
            )
        )

        db.accountDao().insertAccount(
            AccountEntity("existing-account", "Existing", "Bank", 111000L)
        )

        LocalBackupManager(db).restore(
            context.contentResolver,
            Uri.fromFile(backup),
            passphrase
        )

        val account = db.accountDao().findAccount("v5-account")
        assertEquals("V5 Account", account?.name)
        assertEquals(500000L, account?.openingBalanceLaari)
        assertNull(account?.bankName)
        assertNull(account?.accountNumber)
        assertNull(account?.actualBankCheckLaari)
        assertNull(account?.archivedAt)

        val transaction = db.transactionDao().findById("v5-transaction")
        assertEquals("V5 transaction", transaction?.description)
        assertEquals(TransactionKind.EXPENSE, transaction?.kind)

        val entries = db.accountDao().entriesForTransaction("v5-transaction")
        assertEquals(1, entries.size)
        assertEquals(-25000L, entries.single().deltaLaari)
        assertNull(entries.single().entryType)
        assertFalse(entries.single().counterAccountArchived)

        assertNull(db.accountDao().findAccount("existing-account"))
        db.close()
    }

    @Test
    fun exportsAndRestoresValidV6BackupWithMetadata() = runBlocking {
        val db = openDatabase()
        val account = AccountEntity(
            id = "v6-account",
            name = "V6 Bank",
            type = "Bank",
            openingBalanceLaari = 900000L,
            status = "active",
            bankName = "Test Bank",
            accountNumber = "last4-1234",
            actualBankCheckLaari = 895000L,
            archivedAt = null
        )
        db.accountDao().insertAccount(account)
        db.transactionDao().insert(
            TransactionEntity(
                id = "v6-transfer",
                amountLaari = 50000L,
                description = "V6 transfer",
                category = "Transfer",
                timestamp = 2000L,
                monthKey = "2026-12",
                mode = "PERSONAL",
                accountId = "v6-account",
                accountTransactionId = "v6-transfer",
                source = "ACCOUNT_TRANSFER",
                kind = TransactionKind.TRANSFER
            )
        )
        db.accountDao().insertEntry(
            AccountEntryEntity(
                id = "v6-entry-out",
                accountId = "v6-account",
                linkedTransactionId = "v6-transfer",
                deltaLaari = -50000L,
                description = "V6 transfer",
                timestamp = 2000L,
                entryType = "TRANSFER_OUT",
                month = "2026-12",
                transferId = "v6-transfer",
                counterAccountId = "v6-counter",
                counterAccountArchived = true,
                counterAccountName = "Counter"
            )
        )

        val backup = File(context.cacheDir, "my-budget-test-v6.backup")
        if (backup.exists()) backup.delete()
        LocalBackupManager(db).export(
            context.contentResolver,
            Uri.fromFile(backup),
            passphrase
        )

        db.accountDao().insertAccount(
            AccountEntity("extra-account", "Extra", "Cash", 1L)
        )

        LocalBackupManager(db).restore(
            context.contentResolver,
            Uri.fromFile(backup),
            passphrase
        )

        val restoredAccount = db.accountDao().findAccount("v6-account")
        assertEquals("Test Bank", restoredAccount?.bankName)
        assertEquals("last4-1234", restoredAccount?.accountNumber)
        assertEquals(895000L, restoredAccount?.actualBankCheckLaari)
        assertNull(db.accountDao().findAccount("extra-account"))

        val entry = db.accountDao().entriesForTransaction("v6-transfer").single()
        assertEquals("TRANSFER_OUT", entry.entryType)
        assertEquals("v6-transfer", entry.transferId)
        assertEquals("v6-counter", entry.counterAccountId)
        assertTrue(entry.counterAccountArchived)
        assertEquals("Counter", entry.counterAccountName)
        db.close()
    }

    @Test
    fun invalidV5BackupDoesNotChangeExistingDatabase() = runBlocking {
        val db = openDatabase()
        db.accountDao().insertAccount(
            AccountEntity("keep-account", "Keep Me", "Bank", 777000L)
        )

        val unknownColumnJson = buildBackupJson(
            databaseVersion = 5,
            includeUnknownAccountColumn = true
        )
        val unknownColumnBackup = writeEncryptedBackup(
            "my-budget-test-invalid-column.backup",
            unknownColumnJson
        )
        assertRestoreFailsWithoutChange(db, unknownColumnBackup)
        assertEquals("Keep Me", db.accountDao().findAccount("keep-account")?.name)

        val missingTableJson = buildBackupJson(databaseVersion = 5)
        val root = JSONObject(missingTableJson.toString())
        root.getJSONObject("tables").remove("receipt_items")
        val missingTableBackup = writeEncryptedBackup(
            "my-budget-test-missing-table.backup",
            root
        )
        assertRestoreFailsWithoutChange(db, missingTableBackup)
        assertEquals("Keep Me", db.accountDao().findAccount("keep-account")?.name)

        db.close()
    }

    @Test
    fun duplicatePrimaryKeyRowsRollbackRestoreWithoutChangingExistingData() = runBlocking {
        val db = openDatabase()
        db.accountDao().insertAccount(
            AccountEntity("keep-account", "Keep Me", "Bank", 777000L)
        )

        val duplicateRows = buildBackupJson(databaseVersion = 5)
        val accounts = duplicateRows.getJSONObject("tables").getJSONArray("accounts")
        accounts.put(JSONObject(accounts.getJSONObject(0).toString()))

        val backup = writeEncryptedBackup(
            "my-budget-test-duplicate-primary-key.backup",
            duplicateRows
        )

        try {
            LocalBackupManager(db).restore(
                context.contentResolver,
                Uri.fromFile(backup),
                passphrase
            )
            fail("Duplicate primary-key rows must fail restore.")
        } catch (_: Exception) {
            // The insertion failure must roll back the whole Room transaction.
        }

        assertEquals(
            "Keep Me",
            db.accountDao().findAccount("keep-account")?.name,
            "A failed restore must leave the original database unchanged."
        )
        assertNull(db.accountDao().findAccount("v5-account"))
        db.close()
    }

    private fun openDatabase(): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, dbName)
            .addMigrations(
                AppDatabase.MIGRATION_1_2,
                AppDatabase.MIGRATION_2_3,
                AppDatabase.MIGRATION_3_4,
                AppDatabase.MIGRATION_4_5,
                AppDatabase.MIGRATION_5_6
            )
            .build()

    private suspend fun assertRestoreFailsWithoutChange(db: AppDatabase, backup: File) {
        try {
            LocalBackupManager(db).restore(
                context.contentResolver,
                Uri.fromFile(backup),
                passphrase
            )
            fail("Invalid backup must be rejected.")
        } catch (_: IllegalArgumentException) {
            // Expected validation failure.
        } catch (_: org.json.JSONException) {
            // Also an invalid malformed backup.
        }
    }

    private fun writeEncryptedBackup(name: String, json: JSONObject): File {
        val file = File(context.cacheDir, name)
        if (file.exists()) file.delete()
        file.writeBytes(BackupCrypto.encrypt(json.toString().toByteArray(Charsets.UTF_8), passphrase))
        return file
    }

    private fun buildBackupJson(
        databaseVersion: Int,
        includeUnknownAccountColumn: Boolean = false
    ): JSONObject {
        val tables = JSONObject()
        val tableNames = listOf(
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
        tableNames.forEach { tables.put(it, JSONArray()) }

        val transaction = JSONObject()
            .put("id", "v5-transaction")
            .put("amountLaari", 25000L)
            .put("description", "V5 transaction")
            .put("category", "Food")
            .put("timestamp", 1500L)
            .put("monthKey", "2026-12")
            .put("mode", "PERSONAL")
            .put("familyId", JSONObject.NULL)
            .put("accountId", "v5-account")
            .put("accountTransactionId", "v5-transaction")
            .put("source", "CASH")
            .put("status", "active")
            .put("deletedAt", JSONObject.NULL)
            .put("kind", "EXPENSE")
            .put("referenceHash", JSONObject.NULL)
        tables.getJSONArray("transactions").put(transaction)

        val account = JSONObject()
            .put("id", "v5-account")
            .put("name", "V5 Account")
            .put("type", "Bank")
            .put("openingBalanceLaari", 500000L)
            .put("status", "active")
        if (databaseVersion == 6) {
            account
                .put("bankName", JSONObject.NULL)
                .put("accountNumber", JSONObject.NULL)
                .put("actualBankCheckLaari", JSONObject.NULL)
                .put("archivedAt", JSONObject.NULL)
        } else if (includeUnknownAccountColumn) {
            account.put("unknownColumn", "not allowed")
        }
        tables.getJSONArray("accounts").put(account)

        val entry = JSONObject()
            .put("id", "v5-entry")
            .put("accountId", "v5-account")
            .put("linkedTransactionId", "v5-transaction")
            .put("deltaLaari", -25000L)
            .put("description", "V5 transaction")
            .put("timestamp", 1500L)
            .put("status", "active")
        if (databaseVersion == 6) {
            entry
                .put("entryType", "expense")
                .put("subType", JSONObject.NULL)
                .put("month", "2026-12")
                .put("date", JSONObject.NULL)
                .put("transferId", JSONObject.NULL)
                .put("counterAccountId", JSONObject.NULL)
                .put("counterAccountArchived", 0)
                .put("counterAccountName", JSONObject.NULL)
        }
        tables.getJSONArray("account_entries").put(entry)

        return JSONObject()
            .put("formatVersion", 1)
            .put("databaseVersion", databaseVersion)
            .put("tables", tables)
    }
}
