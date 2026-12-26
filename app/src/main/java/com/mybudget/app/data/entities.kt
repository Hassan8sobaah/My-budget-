package com.mybudget.app.data

import androidx.room.Entity
import androidx.room.ColumnInfo
import androidx.room.PrimaryKey

object TransactionKind {
    const val EXPENSE = "EXPENSE"
    const val INCOME = "INCOME"
    const val TRANSFER = "TRANSFER"
    const val BUDGET_FUNDING = "BUDGET_FUNDING"
    const val BUDGET_RETURN = "BUDGET_RETURN"
}

@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey val id: String,
    val amountLaari: Long,
    val description: String,
    val category: String,
    val timestamp: Long,
    val monthKey: String,
    val mode: String,
    val familyId: String? = null,
    val accountId: String? = null,
    val accountTransactionId: String? = null,
    val source: String,
    val status: String = "active",
    val deletedAt: Long? = null,
    @ColumnInfo(defaultValue = "'EXPENSE'")
    val kind: String = TransactionKind.EXPENSE,
    val referenceHash: String? = null
)

@Entity(tableName = "accounts")
data class AccountEntity(
    @PrimaryKey val id: String,
    val name: String,
    val type: String,
    val openingBalanceLaari: Long,
    val status: String = "active",
    val bankName: String? = null,
    val accountNumber: String? = null,
    val actualBankCheckLaari: Long? = null,
    val archivedAt: Long? = null
)

@Entity(tableName = "account_entries")
data class AccountEntryEntity(
    @PrimaryKey val id: String,
    val accountId: String,
    val linkedTransactionId: String?,
    val deltaLaari: Long,
    val description: String,
    val timestamp: Long,
    val status: String = "active",
    val entryType: String? = null,
    val subType: String? = null,
    val month: String? = null,
    val date: String? = null,
    val transferId: String? = null,
    val counterAccountId: String? = null,
    @ColumnInfo(defaultValue = "0") val counterAccountArchived: Boolean = false,
    val counterAccountName: String? = null
)

@Entity(tableName = "budgets", primaryKeys = ["monthKey", "mode"])
data class BudgetEntity(
    val monthKey: String,
    val mode: String,
    val familyId: String?,
    val budgetLimitLaari: Long,
    val spentLaari: Long,
    val fundedLaari: Long,
    val returnedLaari: Long = 0
)

@Entity(tableName = "savings_goals")
data class SavingsGoalEntity(
    @PrimaryKey val id: String,
    val name: String,
    val targetLaari: Long,
    val savedLaari: Long,
    val accountId: String?,
    val status: String = "active"
)

@Entity(tableName = "shopping_items")
data class ShoppingItemEntity(
    @PrimaryKey val id: String,
    val name: String,
    val quantity: Double,
    val unit: String,
    val unitPriceLaari: Long,
    val category: String,
    val purchased: Boolean,
    val mode: String,
    val familyId: String?
)

@Entity(tableName = "price_records")
data class PriceRecordEntity(
    @PrimaryKey val id: String,
    val productName: String,
    val shopName: String,
    val unit: String,
    val packageSize: String?,
    val priceLaari: Long,
    val timestamp: Long
)

@Entity(tableName = "bills")
data class BillEntity(
    @PrimaryKey val id: String,
    val name: String,
    val amountLaari: Long,
    val dueDate: Long,
    val recurrence: String,
    val paid: Boolean,
    val category: String,
    val status: String = "active"
)

@Entity(tableName = "plans")
data class PlanEntity(
    @PrimaryKey val id: String,
    val name: String,
    val dueDate: Long?,
    val priority: String,
    val reminderEnabled: Boolean,
    val completed: Boolean
)

@Entity(tableName = "receipt_records")
data class ReceiptRecordEntity(
    @PrimaryKey val id: String,
    val shopName: String?,
    val receiptDate: Long?,
    val totalLaari: Long?,
    val gstLaari: Long?,
    val uncertainTax: Boolean,
    val rawText: String,
    val confirmedByUser: Boolean,
    val timestamp: Long,
    @ColumnInfo(defaultValue = "'PERSONAL'") val mode: String = "PERSONAL",
    val familyId: String? = null
)

@Entity(tableName = "duplicate_payment_alerts")
data class DuplicatePaymentAlertEntity(
    @PrimaryKey val id: String,
    val firstTransactionId: String,
    val secondTransactionId: String,
    val amountLaari: Long,
    val merchantName: String?,
    val windowMinutes: Int,
    val status: String,
    val timestamp: Long
)

@Entity(tableName = "categories", primaryKeys = ["mode", "name"])
data class CategoryEntity(
    val mode: String,
    val name: String,
    val monthlyLimitLaari: Long,
    val color: String = "mint"
)

@Entity(tableName = "bill_payments")
data class BillPaymentEntity(
    @PrimaryKey val id: String,
    val billId: String,
    val amountLaari: Long,
    val paidAt: Long,
    val method: String,
    val note: String?
)

@Entity(tableName = "receipt_items")
data class ReceiptItemEntity(
    @PrimaryKey val id: String,
    val receiptId: String,
    val description: String,
    val quantityMilli: Long,
    val unitPriceLaari: Long?,
    val totalLaari: Long?,
    val userConfirmed: Boolean
)
