package com.mybudget.app.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface TransactionDao {
    @Query("SELECT * FROM transactions WHERE status = 'active' AND mode = :mode ORDER BY timestamp DESC")
    fun activeByMode(mode: String): Flow<List<TransactionEntity>>

    @Query("SELECT * FROM transactions WHERE status = 'active' AND kind = :kind AND mode = :mode ORDER BY timestamp DESC")
    fun activeByKind(kind: String, mode: String): Flow<List<TransactionEntity>>

    @Query("SELECT * FROM transactions WHERE status = 'active' AND mode = :mode ORDER BY timestamp DESC")
    fun observeActive(mode: String): Flow<List<TransactionEntity>>

    @Query("SELECT * FROM transactions WHERE status='active' AND mode=:mode AND :familyId IS NOT NULL AND familyId=:familyId ORDER BY timestamp DESC")
    fun observeFamily(mode: String, familyId: String?): Flow<List<TransactionEntity>>

    @Query("SELECT * FROM transactions WHERE status = 'active' AND kind = :kind AND mode = :mode AND timestamp BETWEEN :start AND :end ORDER BY timestamp DESC")
    suspend fun activeInWindow(kind: String, mode: String, start: Long, end: Long): List<TransactionEntity>

    @Query("SELECT * FROM transactions WHERE id = :id LIMIT 1")
    suspend fun findById(id: String): TransactionEntity?

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(transaction: TransactionEntity)

    @Update
    suspend fun update(transaction: TransactionEntity)

    @Transaction
    @Query("UPDATE transactions SET status='deleted', deletedAt=:deletedAt WHERE id=:id")
    suspend fun archive(id: String, deletedAt: Long)

    @Query("SELECT * FROM transactions WHERE mode = :mode ORDER BY timestamp DESC")
    fun allHistory(mode: String): Flow<List<TransactionEntity>>

    @Query("SELECT COALESCE(SUM(amountLaari),0) FROM transactions WHERE status='active' AND mode=:mode AND monthKey=:monthKey AND kind=:kind")
    suspend fun sumMonth(mode: String, monthKey: String, kind: String): Long

    @Query("SELECT COALESCE(SUM(amountLaari),0) FROM transactions WHERE status='active' AND mode=:mode AND monthKey=:monthKey AND kind=:kind")
    fun observeMonthTotal(mode: String, monthKey: String, kind: String): Flow<Long>
}

@Dao
interface AccountDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAccount(account: AccountEntity)

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertEntry(entry: AccountEntryEntity)

    @Query("SELECT * FROM accounts WHERE id=:accountId LIMIT 1")
    suspend fun findAccount(accountId: String): AccountEntity?

    @Query("SELECT * FROM accounts WHERE status='active'")
    fun activeAccounts(): Flow<List<AccountEntity>>

    @Query("SELECT * FROM accounts WHERE status='archived' ORDER BY archivedAt DESC, name ASC")
    fun archivedAccounts(): Flow<List<AccountEntity>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertAccountOrThrow(account: AccountEntity)

    @Update
    suspend fun updateAccount(account: AccountEntity)

    @Query("""
        SELECT COALESCE(openingBalanceLaari,0) +
        (SELECT COALESCE(SUM(deltaLaari),0) FROM account_entries
         WHERE account_entries.accountId = accounts.id AND status='active')
        FROM accounts WHERE id=:accountId
    """)
    suspend fun balanceLaari(accountId: String): Long?

    @Query("""
        SELECT COALESCE(openingBalanceLaari,0) +
        (SELECT COALESCE(SUM(deltaLaari),0) FROM account_entries
         WHERE account_entries.accountId = accounts.id AND status='active')
        FROM accounts WHERE id=:accountId
    """)
    fun observeBalance(accountId: String): Flow<Long>

    @Query("SELECT * FROM account_entries WHERE accountId=:accountId AND status='active' ORDER BY timestamp DESC")
    fun entries(accountId: String): Flow<List<AccountEntryEntity>>

    @Query("SELECT * FROM account_entries WHERE accountId=:accountId ORDER BY timestamp DESC")
    fun entryHistory(accountId: String): Flow<List<AccountEntryEntity>>

    @Query("SELECT * FROM account_entries WHERE linkedTransactionId=:transactionId AND status='active'")
    suspend fun entriesForTransaction(transactionId: String): List<AccountEntryEntity>

    @Update
    suspend fun updateEntry(entry: AccountEntryEntity)

    @Query("UPDATE account_entries SET status='deleted' WHERE linkedTransactionId=:transactionId")
    suspend fun reverseByTransaction(transactionId: String)
}

@Dao
interface BudgetDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(budget: BudgetEntity)

    @Query("SELECT * FROM budgets WHERE monthKey=:monthKey AND mode=:mode LIMIT 1")
    suspend fun find(monthKey: String, mode: String): BudgetEntity?

    @Query("SELECT * FROM budgets WHERE monthKey=:monthKey AND mode=:mode LIMIT 1")
    fun observe(monthKey: String, mode: String): Flow<BudgetEntity?>

    @Query("SELECT * FROM budgets WHERE mode=:mode ORDER BY monthKey DESC")
    fun history(mode: String): Flow<List<BudgetEntity>>

    @Query("UPDATE budgets SET spentLaari=:spent WHERE monthKey=:monthKey AND mode=:mode")
    suspend fun updateSpent(monthKey: String, mode: String, spent: Long)
}

@Dao
interface CategoryDao {
    @Query("SELECT * FROM categories WHERE mode=:mode ORDER BY name")
    fun observe(mode: String): Flow<List<CategoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun save(category: CategoryEntity)

    @Query("DELETE FROM categories WHERE mode=:mode AND name=:name")
    suspend fun delete(mode: String, name: String)
}

@Dao
interface BillDao {
    @Query("SELECT * FROM bills WHERE status='active' ORDER BY dueDate")
    fun observeBills(): Flow<List<BillEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun save(bill: BillEntity)

    @Update
    suspend fun update(bill: BillEntity)

    @Query("SELECT * FROM bill_payments WHERE billId=:billId ORDER BY paidAt DESC")
    fun observePayments(billId: String): Flow<List<BillPaymentEntity>>

    @Query("SELECT * FROM bill_payments ORDER BY paidAt DESC")
    fun observeAllPayments(): Flow<List<BillPaymentEntity>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertPayment(payment: BillPaymentEntity)
}

@Dao
interface ShoppingDao {
    @Query("SELECT * FROM shopping_items WHERE mode=:mode ORDER BY purchased, name")
    fun observe(mode: String): Flow<List<ShoppingItemEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun save(item: ShoppingItemEntity)

    @Update
    suspend fun update(item: ShoppingItemEntity)
}

@Dao
interface PriceDao {
    @Query("SELECT * FROM price_records ORDER BY timestamp DESC")
    fun observe(): Flow<List<PriceRecordEntity>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(record: PriceRecordEntity)
}

@Dao
interface PlanDao {
    @Query("SELECT * FROM plans ORDER BY completed, dueDate")
    fun observe(): Flow<List<PlanEntity>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(plan: PlanEntity)

    @Update
    suspend fun update(plan: PlanEntity)
}

@Dao
interface SavingsGoalDao {
    @Query("SELECT * FROM savings_goals WHERE status='active' ORDER BY name")
    fun observe(): Flow<List<SavingsGoalEntity>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(goal: SavingsGoalEntity)

    @Update
    suspend fun update(goal: SavingsGoalEntity)
}

@Dao
interface ReceiptDao {
    @Query("SELECT * FROM receipt_records WHERE ((:mode = 'PERSONAL' AND familyId IS NULL) OR (:mode = 'FAMILY' AND familyId = :familyId)) ORDER BY timestamp DESC")
    fun observe(mode: String, familyId: String?): Flow<List<ReceiptRecordEntity>>

    @Query(
        """
        SELECT EXISTS(
            SELECT 1 FROM receipt_records r
            WHERE r.shopName = :shopName COLLATE NOCASE
              AND r.mode = :mode
              AND ((:mode = 'PERSONAL' AND r.familyId IS NULL) OR (:mode = 'FAMILY' AND r.familyId = :familyId))
              AND r.totalLaari = :totalLaari
              AND r.receiptDate BETWEEN :dayStart AND :dayEnd
              AND (SELECT COUNT(*) FROM receipt_items i WHERE i.receiptId = r.id) = :itemCount
        )
        """
    )
    suspend fun hasDuplicate(
        shopName: String,
        mode: String,
        familyId: String?,
        totalLaari: Long,
        dayStart: Long,
        dayEnd: Long,
        itemCount: Int
    ): Boolean

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(receipt: ReceiptRecordEntity)

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertItems(items: List<ReceiptItemEntity>)

    @Query("SELECT * FROM receipt_items WHERE receiptId=:receiptId")
    suspend fun items(receiptId: String): List<ReceiptItemEntity>
}
