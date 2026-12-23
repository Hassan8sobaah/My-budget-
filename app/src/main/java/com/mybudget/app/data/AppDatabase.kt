package com.mybudget.app.data

import androidx.room.Database
import androidx.room.migration.Migration
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        TransactionEntity::class,
        AccountEntity::class,
        AccountEntryEntity::class,
        BudgetEntity::class,
        SavingsGoalEntity::class,
        ShoppingItemEntity::class,
        PriceRecordEntity::class,
        BillEntity::class,
        PlanEntity::class,
        ReceiptRecordEntity::class,
        DuplicatePaymentAlertEntity::class,
        CategoryEntity::class,
        BillPaymentEntity::class,
        ReceiptItemEntity::class
    ],
    version = 5,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun transactionDao(): TransactionDao
    abstract fun accountDao(): AccountDao
    abstract fun budgetDao(): BudgetDao
    abstract fun categoryDao(): CategoryDao
    abstract fun billDao(): BillDao
    abstract fun shoppingDao(): ShoppingDao
    abstract fun priceDao(): PriceDao
    abstract fun planDao(): PlanDao
    abstract fun savingsGoalDao(): SavingsGoalDao
    abstract fun receiptDao(): ReceiptDao

    companion object {
        const val SCHEMA_VERSION = 5

        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "ALTER TABLE transactions ADD COLUMN kind TEXT NOT NULL DEFAULT 'EXPENSE'"
                )
                db.execSQL(
                    """
                    INSERT INTO account_entries (id, accountId, linkedTransactionId, deltaLaari, description, timestamp, status)
                    SELECT 'migration-v2-' || t.id, t.accountId, t.id, -t.amountLaari, t.description, t.timestamp, 'active'
                    FROM transactions t
                    WHERE t.status = 'active'
                      AND t.accountId IS NOT NULL
                      AND t.kind = 'EXPENSE'
                      AND NOT EXISTS (
                          SELECT 1 FROM account_entries e
                          WHERE e.linkedTransactionId = t.id AND e.status = 'active'
                      )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE budgets_new (
                        monthKey TEXT NOT NULL,
                        mode TEXT NOT NULL,
                        familyId TEXT,
                        budgetLimitLaari INTEGER NOT NULL,
                        spentLaari INTEGER NOT NULL,
                        fundedLaari INTEGER NOT NULL,
                        returnedLaari INTEGER NOT NULL,
                        PRIMARY KEY(monthKey, mode)
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    INSERT INTO budgets_new (monthKey, mode, familyId, budgetLimitLaari, spentLaari, fundedLaari, returnedLaari)
                    SELECT monthKey, mode, familyId, budgetLimitLaari, spentLaari, fundedLaari, returnedLaari
                    FROM budgets
                    """.trimIndent()
                )
                db.execSQL("DROP TABLE budgets")
                db.execSQL("ALTER TABLE budgets_new RENAME TO budgets")
            }
        }

        val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE categories (
                        mode TEXT NOT NULL,
                        name TEXT NOT NULL,
                        monthlyLimitLaari INTEGER NOT NULL,
                        color TEXT NOT NULL DEFAULT 'mint',
                        PRIMARY KEY(mode, name)
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE bill_payments (
                        id TEXT NOT NULL PRIMARY KEY,
                        billId TEXT NOT NULL,
                        amountLaari INTEGER NOT NULL,
                        paidAt INTEGER NOT NULL,
                        method TEXT NOT NULL,
                        note TEXT
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE receipt_items (
                        id TEXT NOT NULL PRIMARY KEY,
                        receiptId TEXT NOT NULL,
                        description TEXT NOT NULL,
                        quantityMilli INTEGER NOT NULL,
                        unitPriceLaari INTEGER,
                        totalLaari INTEGER,
                        userConfirmed INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
            }
        }

        val MIGRATION_3_4 = object : Migration(3, 4) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE transactions ADD COLUMN referenceHash TEXT")
            }
        }

        val MIGRATION_4_5 = object : Migration(4, 5) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE receipt_records ADD COLUMN mode TEXT NOT NULL DEFAULT 'PERSONAL'")
                db.execSQL("ALTER TABLE receipt_records ADD COLUMN familyId TEXT")
            }
        }
    }
}
