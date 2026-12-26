package com.mybudget.app.data

import android.database.sqlite.SQLiteConstraintException
import androidx.room.testing.MigrationTestHelper
import androidx.sqlite.db.SupportSQLiteDatabase
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.io.IOException

@RunWith(AndroidJUnit4::class)
class RoomMigrationTest {
    private val context = InstrumentationRegistry.getInstrumentation().targetContext
    private val testDbName = "room-v5-v6-test.db"

    @get:Rule
    val helper = MigrationTestHelper(
        InstrumentationRegistry.getInstrumentation(),
        AppDatabase::class.java,
        emptyList(),
        FrameworkSQLiteOpenHelperFactory()
    )

    @After
    fun tearDown() {
        context.deleteDatabase(testDbName)
    }

    @Test
    fun migration5To6_preservesRowsAndBackfillsOnlyValidMetadata() {
        // Close the fixture connection before MigrationTestHelper opens the same
        // database for migration. Keeping both connections open can lock the DB
        // or make the test behave differently across Android SQLite versions.
        createV5Fixture().close()

        val migrated = helper.runMigrationsAndValidate(
            testDbName,
            6,
            true,
            AppDatabase.MIGRATION_5_6
        )

        migrated.query("SELECT COUNT(*) FROM accounts").use { cursor ->
            cursor.moveToFirst()
            assertEquals(3, cursor.getInt(0))
        }
        migrated.query("SELECT COUNT(*) FROM account_entries").use { cursor ->
            cursor.moveToFirst()
            assertEquals(8, cursor.getInt(0))
        }
        migrated.query("SELECT COUNT(*) FROM transactions").use { cursor ->
            cursor.moveToFirst()
            assertEquals(7, cursor.getInt(0))
        }

        verifyAccount(migrated, "account-cash", "Cash", "active", 250000L)
        verifyAccount(migrated, "account-bank", "Bank", "active", 750000L)
        verifyAccount(migrated, "account-old", "Savings", "archived", 125000L)

        migrated.query(
            "SELECT entryType, deltaLaari, linkedTransactionId FROM account_entries WHERE id = 'entry-expense'"
        ).use { cursor ->
            cursor.moveToFirst()
            assertEquals("expense", cursor.getString(0))
            assertEquals(-50000L, cursor.getLong(1))
            assertEquals("tx-expense", cursor.getString(2))
        }
        migrated.query(
            "SELECT entryType, deltaLaari, linkedTransactionId FROM account_entries WHERE id = 'entry-income'"
        ).use { cursor ->
            cursor.moveToFirst()
            assertEquals("income", cursor.getString(0))
            assertEquals(300000L, cursor.getLong(1))
            assertEquals("tx-income", cursor.getString(2))
        }
        migrated.query(
            "SELECT entryType, deltaLaari, linkedTransactionId FROM account_entries WHERE id = 'entry-fund'"
        ).use { cursor ->
            cursor.moveToFirst()
            assertEquals("budget_fund", cursor.getString(0))
            assertEquals(-100000L, cursor.getLong(1))
            assertEquals("tx-fund", cursor.getString(2))
        }
        migrated.query(
            "SELECT entryType, deltaLaari, linkedTransactionId FROM account_entries WHERE id = 'entry-return'"
        ).use { cursor ->
            cursor.moveToFirst()
            assertEquals("budget_return", cursor.getString(0))
            assertEquals(40000L, cursor.getLong(1))
            assertEquals("tx-return", cursor.getString(2))
        }

        verifyTransferPair(migrated, "tx-transfer-valid", "entry-transfer-out", "account-cash", "account-bank")
        verifyTransferPair(migrated, "tx-transfer-valid", "entry-transfer-in", "account-bank", "account-cash")

        migrated.query(
            "SELECT transferId, counterAccountId, entryType FROM account_entries WHERE id = 'entry-transfer-ambiguous'"
        ).use { cursor ->
            cursor.moveToFirst()
            assertNull(cursor.getString(0))
            assertNull(cursor.getString(1))
            assertEquals("TRANSFER_IN", cursor.getString(2))
        }
        migrated.query(
            "SELECT transferId, counterAccountId, entryType FROM account_entries WHERE id = 'entry-transfer-incomplete'"
        ).use { cursor ->
            cursor.moveToFirst()
            assertNull(cursor.getString(0))
            assertNull(cursor.getString(1))
            assertEquals("TRANSFER_OUT", cursor.getString(2))
        }

        migrated.query(
            "SELECT bankName, accountNumber, actualBankCheckLaari, archivedAt FROM accounts WHERE id = 'account-cash'"
        ).use { cursor ->
            cursor.moveToFirst()
            assertTrue(cursor.isNull(0))
            assertTrue(cursor.isNull(1))
            assertTrue(cursor.isNull(2))
            assertTrue(cursor.isNull(3))
        }
        migrated.query(
            "SELECT counterAccountArchived, subType, month, date, counterAccountName FROM account_entries WHERE id = 'entry-expense'"
        ).use { cursor ->
            cursor.moveToFirst()
            assertEquals(0L, cursor.getLong(0))
            assertTrue(cursor.isNull(1))
            assertTrue(cursor.isNull(2))
            assertTrue(cursor.isNull(3))
            assertTrue(cursor.isNull(4))
        }

        migrated.close()
    }

    private fun createV5Fixture(): SupportSQLiteDatabase {
        val db = helper.createDatabase(testDbName, 5)

        db.execSQL("INSERT INTO accounts VALUES ('account-cash','Cash','Bank',250000,'active')")
        db.execSQL("INSERT INTO accounts VALUES ('account-bank','Bank','Bank',750000,'active')")
        db.execSQL("INSERT INTO accounts VALUES ('account-old','Savings','Savings',125000,'archived')")

        db.execSQL("INSERT INTO transactions VALUES ('tx-expense',50000,'Expense','Food',1001,'2026-12','PERSONAL',NULL,'account-cash',NULL,'CASH','active',NULL,'EXPENSE',NULL)")
        db.execSQL("INSERT INTO transactions VALUES ('tx-income',300000,'Income','Salary',1002,'2026-12','PERSONAL',NULL,'account-bank',NULL,'CASH','active',NULL,'INCOME',NULL)")
        db.execSQL("INSERT INTO transactions VALUES ('tx-fund',100000,'Budget funding','Budget',1003,'2026-12','PERSONAL',NULL,'account-cash',NULL,'BUDGET_FUNDING','active',NULL,'BUDGET_FUNDING',NULL)")
        db.execSQL("INSERT INTO transactions VALUES ('tx-return',40000,'Budget return','Budget',1004,'2026-12','PERSONAL',NULL,'account-cash',NULL,'BUDGET_RETURN','active',NULL,'BUDGET_RETURN',NULL)")
        db.execSQL("INSERT INTO transactions VALUES ('tx-transfer-valid',90000,'Transfer','Transfer',1005,'2026-12','PERSONAL',NULL,'account-cash','tx-transfer-valid','ACCOUNT_TRANSFER','active',NULL,'TRANSFER',NULL)")
        db.execSQL("INSERT INTO transactions VALUES ('tx-transfer-incomplete',25000,'Incomplete transfer','Transfer',1006,'2026-12','PERSONAL',NULL,'account-cash','tx-transfer-incomplete','ACCOUNT_TRANSFER','active',NULL,'TRANSFER',NULL)")
        db.execSQL("INSERT INTO transactions VALUES ('tx-transfer-ambiguous',10000,'Ambiguous transfer','Transfer',1007,'2026-12','PERSONAL',NULL,'account-cash','tx-transfer-ambiguous','ACCOUNT_TRANSFER','active',NULL,'TRANSFER',NULL)")

        db.execSQL("INSERT INTO account_entries VALUES ('entry-expense','account-cash','tx-expense',-50000,'Expense',1001,'active')")
        db.execSQL("INSERT INTO account_entries VALUES ('entry-income','account-bank','tx-income',300000,'Income',1002,'active')")
        db.execSQL("INSERT INTO account_entries VALUES ('entry-fund','account-cash','tx-fund',-100000,'Budget funding',1003,'active')")
        db.execSQL("INSERT INTO account_entries VALUES ('entry-return','account-cash','tx-return',40000,'Budget return',1004,'active')")
        db.execSQL("INSERT INTO account_entries VALUES ('entry-transfer-out','account-cash','tx-transfer-valid',-90000,'Transfer out',1005,'active')")
        db.execSQL("INSERT INTO account_entries VALUES ('entry-transfer-in','account-bank','tx-transfer-valid',90000,'Transfer in',1005,'active')")
        db.execSQL("INSERT INTO account_entries VALUES ('entry-transfer-incomplete','account-cash','tx-transfer-incomplete',-25000,'Incomplete',1006,'active')")
        db.execSQL("INSERT INTO account_entries VALUES ('entry-transfer-ambiguous','account-cash','tx-transfer-ambiguous',10000,'Ambiguous',1007,'active')")

        return db
    }

    private fun verifyAccount(db: SupportSQLiteDatabase, id: String, name: String, status: String, balance: Long) {
        db.query("SELECT name, status, openingBalanceLaari FROM accounts WHERE id = '$id'").use { cursor ->
            cursor.moveToFirst()
            assertEquals(name, cursor.getString(0))
            assertEquals(status, cursor.getString(1))
            assertEquals(balance, cursor.getLong(2))
        }
    }

    private fun verifyTransferPair(db: SupportSQLiteDatabase, transactionId: String, entryId: String, accountId: String, counterId: String) {
        db.query(
            "SELECT accountId, linkedTransactionId, transferId, counterAccountId FROM account_entries WHERE id = '$entryId'"
        ).use { cursor ->
            cursor.moveToFirst()
            assertEquals(accountId, cursor.getString(0))
            assertEquals(transactionId, cursor.getString(1))
            assertEquals(transactionId, cursor.getString(2))
            assertEquals(counterId, cursor.getString(3))
        }
    }
}
