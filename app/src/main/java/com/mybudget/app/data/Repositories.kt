package com.mybudget.app.data

import java.util.Calendar
import java.util.UUID
import androidx.room.withTransaction

object Laari {
    fun parseMvr(value: String): Long? {
        val text = value.trim()
        if (!Regex("^\\d+(?:\\.\\d{1,2})?$").matches(text)) return null
        val parts = text.split('.')
        val whole = parts[0].toLongOrNull() ?: return null
        val fraction = (parts.getOrNull(1) ?: "").padEnd(2, '0')
        val fractionValue = if (fraction.isEmpty()) 0 else fraction.toLongOrNull() ?: return null
        if (whole > (Long.MAX_VALUE - fractionValue) / 100) return null
        return whole * 100 + fractionValue
    }

    fun format(laari: Long): String {
        val amount = java.math.BigInteger.valueOf(laari).abs()
        val parts = amount.divideAndRemainder(java.math.BigInteger.valueOf(100))
        val wholeText = java.text.NumberFormat.getIntegerInstance(java.util.Locale.US).format(parts[0])
        val sign = if (laari < 0) "-" else ""
        return sign + wholeText + "." + parts[1].toString().padStart(2, '0')
    }
}

data class ReceiptItemInput(
    val description: String,
    val quantityMilli: Long,
    val unitPriceLaari: Long?,
    val totalLaari: Long?,
    val unit: String,
    val packageSize: String?
)

fun monthKey(timestamp: Long = System.currentTimeMillis(), calendar: Calendar = Calendar.getInstance()): String {
    calendar.timeInMillis = timestamp
    return "${calendar.get(Calendar.YEAR)}-${(calendar.get(Calendar.MONTH) + 1).toString().padStart(2, '0')}"
}

class FinancialRepository(
    private val database: AppDatabase,
    private val transactions: TransactionDao,
    private val accounts: AccountDao,
    private val budgets: BudgetDao
) {
    suspend fun hasDuplicateReceipt(
        shopName: String,
        receiptDateMillis: Long?,
        totalLaari: Long,
        itemCount: Int,
        mode: String,
        familyId: String?
    ): Boolean {
        if (shopName.isBlank() || receiptDateMillis == null || totalLaari <= 0 || itemCount < 0) return false
        require(mode == "PERSONAL" || mode == "FAMILY")
        require(mode != "FAMILY" || !familyId.isNullOrBlank())
        val start = Calendar.getInstance().apply {
            timeInMillis = receiptDateMillis
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        val end = (start.clone() as Calendar).apply {
            add(Calendar.DAY_OF_MONTH, 1)
            add(Calendar.MILLISECOND, -1)
        }
        return database.receiptDao().hasDuplicate(
            shopName.trim(),
            mode,
            familyId,
            totalLaari,
            start.timeInMillis,
            end.timeInMillis,
            itemCount
        )
    }

    suspend fun saveReceipt(
        shopName: String,
        receiptDateMillis: Long,
        totalLaari: Long,
        gstLaari: Long?,
        uncertainTax: Boolean,
        category: String,
        mode: String,
        familyId: String?,
        items: List<ReceiptItemInput>
    ): String {
        require(shopName.isNotBlank() && shopName.length <= 120)
        require(receiptDateMillis > 0)
        require(totalLaari > 0)
        require(gstLaari == null || gstLaari in 0..totalLaari)
        require(category.isNotBlank() && category.length <= 80)
        require(mode == "PERSONAL" || mode == "FAMILY")
        require(mode != "FAMILY" || !familyId.isNullOrBlank())
        require(items.size <= 100)
        items.forEach { item ->
            require(item.description.isNotBlank() && item.description.length <= 120)
            require(item.quantityMilli > 0)
            require(item.unitPriceLaari == null || item.unitPriceLaari >= 0)
            require(item.totalLaari == null || item.totalLaari >= 0)
            require(item.unit.isNotBlank() && item.unit.length <= 40)
            require(item.packageSize == null || item.packageSize.length <= 80)
        }

        val receiptId = UUID.randomUUID().toString()
        val recordedAt = System.currentTimeMillis()
        return database.withTransaction {
            database.receiptDao().insert(
                ReceiptRecordEntity(
                    id = receiptId,
                    shopName = shopName.trim(),
                    receiptDate = receiptDateMillis,
                    totalLaari = totalLaari,
                    gstLaari = gstLaari,
                    uncertainTax = uncertainTax,
                    rawText = "",
                    confirmedByUser = true,
                    timestamp = recordedAt,
                    mode = mode,
                    familyId = familyId
                )
            )
            val receiptItems = items.map { item ->
                ReceiptItemEntity(
                    id = UUID.randomUUID().toString(),
                    receiptId = receiptId,
                    description = item.description.trim(),
                    quantityMilli = item.quantityMilli,
                    unitPriceLaari = item.unitPriceLaari,
                    totalLaari = item.totalLaari,
                    userConfirmed = true
                )
            }
            if (receiptItems.isNotEmpty()) database.receiptDao().insertItems(receiptItems)
            if (mode == "PERSONAL") {
                items.forEach { item ->
                    val unitPrice = item.unitPriceLaari ?: return@forEach
                    if (unitPrice > 0) {
                        database.priceDao().insert(
                            PriceRecordEntity(
                                id = UUID.randomUUID().toString(),
                                productName = item.description.trim(),
                                shopName = shopName.trim(),
                                unit = item.unit,
                                packageSize = item.packageSize,
                                priceLaari = unitPrice,
                                timestamp = receiptDateMillis
                            )
                        )
                    }
                }
            }
            addTransaction(
                amountLaari = totalLaari,
                description = shopName.trim(),
                category = category,
                mode = mode,
                source = "BILL",
                kind = TransactionKind.EXPENSE,
                timestamp = receiptDateMillis,
                familyId = familyId
            )
            receiptId
        }
    }

    suspend fun addTransaction(
        amountLaari: Long,
        description: String,
        category: String,
        mode: String,
        accountId: String? = null,
        source: String = "CASH",
        kind: String = TransactionKind.EXPENSE,
        timestamp: Long = System.currentTimeMillis(),
        familyId: String? = null,
        referenceHash: String? = null,
        transactionId: String? = null
    ): String {
        require(amountLaari > 0)
        require(description.isNotBlank())
        require(kind == TransactionKind.EXPENSE || kind == TransactionKind.INCOME)
        val now = timestamp
        val id = transactionId ?: UUID.randomUUID().toString()
        val transaction = TransactionEntity(
            id = id,
            amountLaari = amountLaari,
            description = description.trim(),
            category = category,
            timestamp = now,
            monthKey = monthKey(now),
            mode = mode,
            familyId = familyId,
            accountId = accountId,
            accountTransactionId = null,
            source = source,
            kind = kind,
            referenceHash = referenceHash
        )
        database.withTransaction {
            if (accountId != null) {
                require(accounts.findAccount(accountId)?.status == "active") { "Account is unavailable." }
            }
            transactions.insert(transaction)
            if (accountId != null) {
                accounts.insertEntry(
                    AccountEntryEntity(
                        id = UUID.randomUUID().toString(),
                        accountId = accountId,
                        linkedTransactionId = id,
                        deltaLaari = accountDelta(kind, amountLaari),
                        description = description.trim(),
                        timestamp = now,
                        entryType = if (kind == TransactionKind.INCOME) "income" else "expense",
                        month = transaction.monthKey
                    )
                )
            }
            recalculateMonth(mode, transaction.monthKey)
        }
        return id
    }

    suspend fun editTransaction(id: String, amountLaari: Long, description: String, category: String, timestamp: Long): Boolean {
        require(amountLaari > 0)
        require(description.isNotBlank())
        return database.withTransaction {
            val existing = transactions.findById(id)?.takeIf { it.status == "active" } ?: return@withTransaction false
            val linkedEntries = accounts.entriesForTransaction(id)
            if (existing.kind == TransactionKind.TRANSFER) {
                if (!updateTransferEntries(existing, linkedEntries, amountLaari, description, timestamp)) {
                    return@withTransaction false
                }
            } else if (existing.accountId != null) {
                val oldEntry = linkedEntries.singleOrNull()
                if (oldEntry == null) return@withTransaction false
                accounts.updateEntry(
                    oldEntry.copy(
                        deltaLaari = accountDelta(existing.kind, amountLaari),
                        description = description.trim(),
                        timestamp = timestamp,
                        entryType = when (existing.kind) {
                            TransactionKind.INCOME -> "income"
                            TransactionKind.BUDGET_FUNDING -> "budget_fund"
                            TransactionKind.BUDGET_RETURN -> "budget_return"
                            else -> "expense"
                        },
                        month = monthKey(timestamp)
                    )
                )
            }

            val updated = existing.copy(
                amountLaari = amountLaari,
                description = description.trim(),
                category = category,
                timestamp = timestamp,
                monthKey = monthKey(timestamp)
            )
            if (existing.kind == TransactionKind.BUDGET_FUNDING || existing.kind == TransactionKind.BUDGET_RETURN) {
                adjustBudgetBalance(existing, -existing.amountLaari)
                adjustBudgetBalance(updated, updated.amountLaari)
            }
            transactions.update(updated)
            recalculateMonth(existing.mode, existing.monthKey)
            if (updated.monthKey != existing.monthKey) {
                recalculateMonth(existing.mode, updated.monthKey)
            }
            true
        }
    }

    suspend fun deleteTransaction(id: String): Boolean {
        return database.withTransaction {
            val existing = transactions.findById(id)?.takeIf { it.status == "active" } ?: return@withTransaction false
            accounts.reverseByTransaction(id)
            transactions.archive(id, System.currentTimeMillis())
            adjustBudgetBalance(existing, -existing.amountLaari)
            recalculateMonth(existing.mode, existing.monthKey)
            true
        }
    }

    suspend fun transfer(sourceAccountId: String, destinationAccountId: String, amountLaari: Long, description: String): Boolean {
        require(description.isNotBlank())
        if (sourceAccountId == destinationAccountId || amountLaari <= 0) return false
        return database.withTransaction {
            val source = accounts.findAccount(sourceAccountId)?.takeIf { it.status == "active" }
                ?: return@withTransaction false
            val destination = accounts.findAccount(destinationAccountId)?.takeIf { it.status == "active" }
                ?: return@withTransaction false
            val sourceBalance = accounts.balanceLaari(source.id) ?: return@withTransaction false
            if (sourceBalance < amountLaari) return@withTransaction false

            val now = System.currentTimeMillis()
            val id = UUID.randomUUID().toString()
            val memo = description.trim()
            transactions.insert(
                TransactionEntity(
                    id = id,
                    amountLaari = amountLaari,
                    description = memo,
                    category = "Transfer",
                    timestamp = now,
                    monthKey = monthKey(now),
                    mode = "PERSONAL",
                    accountId = sourceAccountId,
                    accountTransactionId = id,
                    source = "ACCOUNT_TRANSFER",
                    kind = TransactionKind.TRANSFER
                )
            )
            accounts.insertEntry(AccountEntryEntity(
                UUID.randomUUID().toString(), sourceAccountId, id, -amountLaari, memo, now,
                entryType = "TRANSFER_OUT",
                month = monthKey(now),
                transferId = id,
                counterAccountId = destinationAccountId
            ))
            accounts.insertEntry(AccountEntryEntity(
                UUID.randomUUID().toString(), destinationAccountId, id, amountLaari, memo, now,
                entryType = "TRANSFER_IN",
                month = monthKey(now),
                transferId = id,
                counterAccountId = sourceAccountId
            ))
            true
        }
    }

    suspend fun fundBudget(accountId: String, amountLaari: Long, mode: String = "PERSONAL"): Boolean {
        require(amountLaari > 0)
        return database.withTransaction {
            val account = accounts.findAccount(accountId)?.takeIf { it.status == "active" }
                ?: return@withTransaction false
            if ((accounts.balanceLaari(account.id) ?: 0L) < amountLaari) return@withTransaction false

            val now = System.currentTimeMillis()
            val id = UUID.randomUUID().toString()
            val key = monthKey(now)
            val existing = budgets.find(key, mode) ?: emptyBudget(key, mode)
            transactions.insert(
                TransactionEntity(
                    id, amountLaari, "Budget funding", "Budget", now, key, mode,
                    accountId = accountId,
                    accountTransactionId = id,
                    source = "BUDGET_FUNDING",
                    kind = TransactionKind.BUDGET_FUNDING
                )
            )
            accounts.insertEntry(AccountEntryEntity(
                UUID.randomUUID().toString(), accountId, id, -amountLaari, "Budget funding", now,
                entryType = "budget_fund",
                month = key
            ))
            budgets.upsert(existing.copy(fundedLaari = Math.addExact(existing.fundedLaari, amountLaari)))
            true
        }
    }

    suspend fun returnBudget(accountId: String, amountLaari: Long, mode: String = "PERSONAL"): Boolean {
        require(amountLaari > 0)
        return database.withTransaction {
            val account = accounts.findAccount(accountId)?.takeIf { it.status == "active" }
                ?: return@withTransaction false
            val now = System.currentTimeMillis()
            val key = monthKey(now)
            val existing = budgets.find(key, mode) ?: return@withTransaction false
            val available = existing.fundedLaari - existing.returnedLaari
            if (amountLaari > available) return@withTransaction false

            val id = UUID.randomUUID().toString()
            transactions.insert(
                TransactionEntity(
                    id, amountLaari, "Unspent budget returned", "Budget", now, key, mode,
                    accountId = accountId,
                    accountTransactionId = id,
                    source = "BUDGET_RETURN",
                    kind = TransactionKind.BUDGET_RETURN
                )
            )
            accounts.insertEntry(AccountEntryEntity(
                UUID.randomUUID().toString(), accountId, id, amountLaari, "Unspent budget returned", now,
                entryType = "budget_return",
                month = key
            ))
            budgets.upsert(existing.copy(returnedLaari = Math.addExact(existing.returnedLaari, amountLaari)))
            true
        }
    }

    private suspend fun updateTransferEntries(
        transaction: TransactionEntity,
        entries: List<AccountEntryEntity>,
        newAmount: Long,
        description: String,
        timestamp: Long
    ): Boolean {
        if (entries.size != 2) return false
        val outgoing = entries.singleOrNull { it.deltaLaari < 0 } ?: return false
        val incoming = entries.singleOrNull { it.deltaLaari > 0 } ?: return false
        if (outgoing.deltaLaari != -transaction.amountLaari || incoming.deltaLaari != transaction.amountLaari) return false
        val currentBalance = accounts.balanceLaari(outgoing.accountId) ?: return false
        val balanceBeforeTransfer = currentBalance - outgoing.deltaLaari
        if (balanceBeforeTransfer < newAmount) return false

        val key = monthKey(timestamp)
        accounts.updateEntry(outgoing.copy(deltaLaari = -newAmount, description = description.trim(), timestamp = timestamp, month = key))
        accounts.updateEntry(incoming.copy(deltaLaari = newAmount, description = description.trim(), timestamp = timestamp, month = key))
        return true
    }

    private suspend fun adjustBudgetBalance(transaction: TransactionEntity, delta: Long) {
        if (transaction.kind != TransactionKind.BUDGET_FUNDING && transaction.kind != TransactionKind.BUDGET_RETURN) return
        val budget = budgets.find(transaction.monthKey, transaction.mode) ?: emptyBudget(transaction.monthKey, transaction.mode)
        if (transaction.kind == TransactionKind.BUDGET_FUNDING) {
            val funded = Math.addExact(budget.fundedLaari, delta)
            check(funded >= budget.returnedLaari) { "Budget funding ledger is inconsistent." }
            budgets.upsert(budget.copy(fundedLaari = funded))
        } else {
            val returned = Math.addExact(budget.returnedLaari, delta)
            check(returned >= 0 && returned <= budget.fundedLaari) { "Budget return ledger is inconsistent." }
            budgets.upsert(budget.copy(returnedLaari = returned))
        }
    }

    private suspend fun recalculateMonth(mode: String, key: String) {
        val spent = transactions.sumMonth(mode, key, TransactionKind.EXPENSE)
        val existing = budgets.find(key, mode)
        budgets.upsert((existing ?: emptyBudget(key, mode)).copy(spentLaari = spent))
    }

    private fun emptyBudget(key: String, mode: String) = BudgetEntity(
        monthKey = key,
        mode = mode,
        familyId = null,
        budgetLimitLaari = 0,
        spentLaari = 0,
        fundedLaari = 0
    )

    private fun accountDelta(kind: String, amountLaari: Long): Long =
        if (kind == TransactionKind.INCOME || kind == TransactionKind.BUDGET_RETURN) amountLaari else -amountLaari
}
