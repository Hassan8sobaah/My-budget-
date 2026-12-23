package com.mybudget.app.ui

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.room.withTransaction
import com.mybudget.app.data.AccountDao
import com.mybudget.app.data.AccountEntity
import com.mybudget.app.data.AppDatabase
import com.mybudget.app.data.BillEntity
import com.mybudget.app.data.BillPaymentEntity
import com.mybudget.app.data.BudgetEntity
import com.mybudget.app.data.CategoryEntity
import com.mybudget.app.data.FinancialRepository
import com.mybudget.app.data.Laari
import com.mybudget.app.data.LocalBackupManager
import com.mybudget.app.data.PlanEntity
import com.mybudget.app.data.PriceRecordEntity
import com.mybudget.app.data.SavingsGoalEntity
import com.mybudget.app.data.ShoppingItemEntity
import com.mybudget.app.data.TransactionEntity
import com.mybudget.app.data.TransactionKind
import com.mybudget.app.data.monthKey
import com.mybudget.app.feature.duplicate.BankSenderAllowlist
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.DateFormat
import java.util.Date
import java.util.UUID

private val defaultCategories = listOf("Food", "Transport", "Bills", "Health", "Shopping", "Other")

@Composable
internal fun PageBody(content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        content = content
    )
}

@Composable
internal fun PageSection(title: String, content: @Composable ColumnScope.() -> Unit) {
    SoftCard {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(title, style = androidx.compose.material3.MaterialTheme.typography.titleMedium)
            content()
        }
    }
}

@Composable
private fun AmountField(value: String, onValueChange: (String) -> Unit, label: String = "Amount (MVR)") {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )
}

private fun amountLaari(input: String): Long =
    Laari.parseMvr(input) ?: throw IllegalArgumentException("Enter a valid MVR amount with up to two decimal places.")

private suspend fun performAction(setError: (String?) -> Unit, action: suspend () -> Unit) {
    try {
        action()
        setError(null)
    } catch (cancelled: CancellationException) {
        throw cancelled
    } catch (error: Exception) {
        setError(error.message ?: "The operation could not be completed.")
    }
}

private fun formatDate(timestamp: Long): String =
    DateFormat.getDateTimeInstance(DateFormat.MEDIUM, DateFormat.SHORT).format(Date(timestamp))

@Composable
fun HomeScreen(database: AppDatabase, repository: FinancialRepository) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val currentMonth = remember { monthKey() }
    val transactions by remember { database.transactionDao().observeActive("PERSONAL") }
        .collectAsState(initial = emptyList())
    val budget by remember { database.budgetDao().observe(currentMonth, "PERSONAL") }
        .collectAsState(initial = null)
    var amount by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var category by remember { mutableStateOf(defaultCategories.first()) }
    var isIncome by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }
    var editing by remember { mutableStateOf<TransactionEntity?>(null) }
    var deleting by remember { mutableStateOf<TransactionEntity?>(null) }
    var editAmount by remember { mutableStateOf("") }
    var editDescription by remember { mutableStateOf("") }
    var editCategory by remember { mutableStateOf("") }
    val expenses = transactions.filter { it.kind == TransactionKind.EXPENSE && it.monthKey == currentMonth }
    val income = transactions.filter { it.kind == TransactionKind.INCOME && it.monthKey == currentMonth }
    val spentLaari = expenses.fold(0L) { total, transaction -> Math.addExact(total, transaction.amountLaari) }
    val incomeLaari = income.fold(0L) { total, transaction -> Math.addExact(total, transaction.amountLaari) }
    val limit = budget?.budgetLimitLaari ?: 0L

    PageBody {
        PageSection("Monthly overview · MVR") {
            Text("Spent  ${Laari.format(spentLaari)}")
            Text("Income  ${Laari.format(incomeLaari)}")
            Text("Budget  ${Laari.format(limit)}")
            Text("Remaining  ${Laari.format(limit - spentLaari)}")
            LinearProgressIndicator(
                progress = { if (limit > 0) (spentLaari.toFloat() / limit).coerceIn(0f, 1f) else 0f },
                modifier = Modifier.fillMaxWidth()
            )
        }
        PageSection("Add a transaction") {
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(selected = !isIncome, onClick = { isIncome = false })
                Text("Expense")
                RadioButton(selected = isIncome, onClick = { isIncome = true })
                Text("Income")
            }
            AmountField(amount, { amount = it })
            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Description / merchant") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = category,
                onValueChange = { category = it },
                label = { Text("Category") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            error?.let { Text(it, color = androidx.compose.material3.MaterialTheme.colorScheme.error) }
            Button(
                onClick = {
                    scope.launch {
                        performAction({ error = it }) {
                            repository.addTransaction(
                                amountLaari(amount),
                                description,
                                category,
                                "PERSONAL",
                                source = "MANUAL",
                                kind = if (isIncome) TransactionKind.INCOME else TransactionKind.EXPENSE
                            )
                            amount = ""
                            description = ""
                        }
                    }
                },
                enabled = amount.isNotBlank() && description.isNotBlank()
            ) {
                Text(if (isIncome) "Save Income" else "Save Expense")
            }
        }
        PageSection("Recent transactions") {
            if (transactions.isEmpty()) {
                Text("No transactions recorded yet. Enter one manually; records stay on this device.")
            } else {
                transactions.take(8).forEach { transaction ->
                    SpendRow(
                        transaction,
                        onEdit = { selected ->
                            editing = selected
                            editAmount = Laari.format(selected.amountLaari)
                            editDescription = selected.description
                            editCategory = selected.category
                        },
                        onDelete = { deleting = it }
                    )
                }
            }
        }
    }
    editing?.let { transaction ->
        AlertDialog(
            onDismissRequest = { editing = null },
            title = { Text("Edit transaction") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    AmountField(editAmount, { editAmount = it })
                    OutlinedTextField(editDescription, { editDescription = it }, label = { Text("Description") })
                    OutlinedTextField(editCategory, { editCategory = it }, label = { Text("Category") })
                    error?.let { Text(it, color = androidx.compose.material3.MaterialTheme.colorScheme.error) }
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    scope.launch {
                        performAction({ error = it }) {
                            check(repository.editTransaction(
                                transaction.id,
                                amountLaari(editAmount),
                                editDescription,
                                editCategory,
                                transaction.timestamp
                            )) { "Transaction was not updated." }
                            editing = null
                        }
                    }
                }) { Text("Save") }
            },
            dismissButton = { TextButton(onClick = { editing = null }) { Text("Cancel") } }
        )
    }
    deleting?.let { transaction ->
        AlertDialog(
            onDismissRequest = { deleting = null },
            title = { Text("Delete transaction?") },
            text = { Text("The transaction will be archived and excluded from current totals. Its history will remain in the database.") },
            confirmButton = {
                TextButton(onClick = {
                    scope.launch {
                        performAction({ error = it }) {
                            check(repository.deleteTransaction(transaction.id)) { "Transaction was not deleted." }
                            deleting = null
                        }
                    }
                }) { Text("Archive") }
            },
            dismissButton = { TextButton(onClick = { deleting = null }) { Text("Cancel") } }
        )
    }
}

@Composable
private fun SpendRow(
    transaction: TransactionEntity,
    onEdit: ((TransactionEntity) -> Unit)? = null,
    onDelete: ((TransactionEntity) -> Unit)? = null
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text(transaction.description)
            Text("${transaction.category} · ${formatDate(transaction.timestamp)}", style = androidx.compose.material3.MaterialTheme.typography.bodySmall)
        }
        Text(
            "${when (transaction.kind) {
                TransactionKind.INCOME -> "+"
                TransactionKind.TRANSFER -> "↔ "
                else -> "-"
            }}${Laari.format(transaction.amountLaari)}",
            color = if (transaction.kind == TransactionKind.INCOME) androidx.compose.material3.MaterialTheme.colorScheme.primary
            else androidx.compose.material3.MaterialTheme.colorScheme.onSurface
        )
    }
    if (onEdit != null || onDelete != null) {
        Row {
            onEdit?.let { TextButton(onClick = { it(transaction) }) { Text("Edit") } }
            onDelete?.let { TextButton(onClick = { it(transaction) }) { Text("Delete") } }
        }
    }
    HorizontalDivider()
}

@Composable
fun BudgetScreen(database: AppDatabase) {
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    val currentMonth = remember { monthKey() }
    val budget by remember { database.budgetDao().observe(currentMonth, "PERSONAL") }.collectAsState(initial = null)
    val categories by remember { database.categoryDao().observe("PERSONAL") }.collectAsState(initial = emptyList())
    val spent by remember {
        database.transactionDao().observeMonthTotal("PERSONAL", currentMonth, TransactionKind.EXPENSE)
    }.collectAsState(initial = 0L)
    var limitText by remember(budget?.budgetLimitLaari) {
        mutableStateOf(budget?.budgetLimitLaari?.let(Laari::format) ?: "")
    }
    var categoryName by remember { mutableStateOf("") }
    var categoryLimit by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    val remaining = (budget?.budgetLimitLaari ?: 0L) - spent

    PageBody {
        PageSection("Monthly limit") {
            Text("${currentMonth} · MVR")
            AmountField(limitText, { limitText = it }, "Monthly budget limit (MVR)")
            Text("Spent ${Laari.format(spent)} · Remaining ${Laari.format(remaining)}")
            Button(onClick = {
                scope.launch {
                    performAction({ error = it }) {
                        val limit = amountLaari(limitText)
                        database.withTransaction {
                            val current = database.budgetDao().find(currentMonth, "PERSONAL")
                            database.budgetDao().upsert(
                                (current ?: BudgetEntity(currentMonth, "PERSONAL", null, 0, spent, 0)).copy(
                                    budgetLimitLaari = limit
                                )
                            )
                        }
                    }
                }
            }) { Text("Save monthly limit") }
        }
        PageSection("Category limits") {
            OutlinedTextField(categoryName, { categoryName = it }, label = { Text("Category name") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            AmountField(categoryLimit, { categoryLimit = it }, "Category limit (MVR)")
            Button(onClick = {
                scope.launch {
                    performAction({ error = it }) {
                        require(categoryName.isNotBlank()) { "Enter a category name." }
                        database.categoryDao().save(
                            CategoryEntity("PERSONAL", categoryName.trim(), amountLaari(categoryLimit))
                        )
                        categoryName = ""
                        categoryLimit = ""
                    }
                }
            }, enabled = categoryName.isNotBlank() && categoryLimit.isNotBlank()) { Text("Add / update category") }
            categories.forEach {
                Text("${it.name} · limit ${Laari.format(it.monthlyLimitLaari)}")
            }
        }
        error?.let { Text(it, color = androidx.compose.material3.MaterialTheme.colorScheme.error) }
        PageSection("History is preserved") {
            Text("Changing this month’s limit never removes transactions or resets past months.")
            val history by remember { database.budgetDao().history("PERSONAL") }.collectAsState(initial = emptyList())
            history.forEach { Text("${it.monthKey} · ${Laari.format(it.spentLaari)} spent / ${Laari.format(it.budgetLimitLaari)} limit") }
        }
    }
}

@Composable
fun BankScreen(database: AppDatabase, repository: FinancialRepository) {
    val scope = rememberCoroutineScope()
    val accounts by remember { database.accountDao().activeAccounts() }.collectAsState(initial = emptyList())
    val goals by remember { database.savingsGoalDao().observe() }.collectAsState(initial = emptyList())
    var accountName by remember { mutableStateOf("") }
    var accountType by remember { mutableStateOf("Bank") }
    var openingAmount by remember { mutableStateOf("") }
    var sourceId by remember { mutableStateOf("") }
    var destinationId by remember { mutableStateOf("") }
    var transferAmount by remember { mutableStateOf("") }
    var transferNote by remember { mutableStateOf("") }
    var goalName by remember { mutableStateOf("") }
    var goalTarget by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    if (sourceId.isBlank() && accounts.isNotEmpty()) sourceId = accounts.first().id
    if (destinationId.isBlank() && accounts.size > 1) destinationId = accounts[1].id

    PageBody {
        PageSection("Your accounts") {
            if (accounts.isEmpty()) Text("Add an account to track local balances and transfers.")
            accounts.forEach { AccountBalanceRow(it, database.accountDao()) }
            OutlinedTextField(accountName, { accountName = it }, label = { Text("Account name") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(accountType, { accountType = it }, label = { Text("Account type") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            AmountField(openingAmount, { openingAmount = it }, "Opening balance (MVR)")
            Button(onClick = {
                scope.launch {
                    performAction({ error = it }) {
                        require(accountName.isNotBlank()) { "Enter an account name." }
                        database.accountDao().insertAccountOrThrow(
                            AccountEntity(UUID.randomUUID().toString(), accountName.trim(), accountType.trim(), amountLaari(openingAmount))
                        )
                        accountName = ""
                        openingAmount = ""
                    }
                }
            }, enabled = accountName.isNotBlank() && openingAmount.isNotBlank()) { Text("Add account") }
        }
        PageSection("Transfer between accounts") {
            if (accounts.size < 2) {
                Text("Add at least two accounts before recording a transfer.")
            } else {
                AccountSelector("From", sourceId, accounts) { sourceId = it }
                AccountSelector("To", destinationId, accounts) { destinationId = it }
                AmountField(transferAmount, { transferAmount = it })
                OutlinedTextField(transferNote, { transferNote = it }, label = { Text("Transfer note") }, modifier = Modifier.fillMaxWidth())
                Button(onClick = {
                    scope.launch {
                        performAction({ error = it }) {
                            require(sourceId != destinationId) { "Choose two different accounts." }
                            check(repository.transfer(sourceId, destinationId, amountLaari(transferAmount), transferNote.ifBlank { "Account transfer" })) {
                                "The transfer could not be completed; check the account balance."
                            }
                            transferAmount = ""
                            transferNote = ""
                        }
                    }
                }, enabled = transferAmount.isNotBlank()) { Text("Record transfer") }
            }
        }
        PageSection("Savings goals") {
            OutlinedTextField(goalName, { goalName = it }, label = { Text("Goal name") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            AmountField(goalTarget, { goalTarget = it }, "Target (MVR)")
            Button(onClick = {
                scope.launch {
                    performAction({ error = it }) {
                        require(goalName.isNotBlank()) { "Enter a goal name." }
                        database.savingsGoalDao().insert(
                            SavingsGoalEntity(UUID.randomUUID().toString(), goalName.trim(), amountLaari(goalTarget), 0, null)
                        )
                        goalName = ""
                        goalTarget = ""
                    }
                }
            }, enabled = goalName.isNotBlank() && goalTarget.isNotBlank()) { Text("Create goal") }
            goals.forEach { goal ->
                Text("${goal.name} · ${Laari.format(goal.savedLaari)} of ${Laari.format(goal.targetLaari)}")
            }
        }
        error?.let { Text(it, color = androidx.compose.material3.MaterialTheme.colorScheme.error) }
    }
}

@Composable
private fun AccountBalanceRow(account: AccountEntity, dao: AccountDao) {
    val balance by remember(account.id) { dao.observeBalance(account.id) }
        .collectAsState(initial = account.openingBalanceLaari)
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text("${account.name} · ${account.type}")
        Text(Laari.format(balance))
    }
}

@Composable
private fun AccountSelector(
    label: String,
    selectedId: String,
    accounts: List<AccountEntity>,
    onSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val selected = accounts.firstOrNull { it.id == selectedId }?.name ?: label
    androidx.compose.foundation.layout.Box {
        OutlinedButton(onClick = { expanded = true }) { Text("$label: $selected") }
        androidx.compose.material3.DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            accounts.forEach { account ->
                androidx.compose.material3.DropdownMenuItem(
                    text = { Text(account.name) },
                    onClick = {
                        onSelected(account.id)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
fun FamilyBudgetScreen(database: AppDatabase, repository: FinancialRepository) {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("local_family", Context.MODE_PRIVATE) }
    var familyName by remember { mutableStateOf(prefs.getString("name", "") ?: "") }
    var familyId by remember { mutableStateOf(prefs.getString("id", null)) }
    var amount by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    val transactions by remember(familyId) {
        database.transactionDao().observeFamily("FAMILY", familyId)
    }.collectAsState(initial = emptyList())
    val scope = rememberCoroutineScope()

    PageBody {
        PageSection("Household budget · stored on this device") {
            Text("Personal records remain in a separate Room mode. Cloud sharing is not active.")
            if (familyId == null) {
                OutlinedTextField(familyName, { familyName = it }, label = { Text("Household name") }, modifier = Modifier.fillMaxWidth())
                Button(onClick = {
                    val id = UUID.randomUUID().toString()
                    familyId = id
                    prefs.edit().putString("id", id).putString("name", familyName.ifBlank { "My household" }).apply()
                    if (familyName.isBlank()) familyName = "My household"
                }, enabled = familyName.isNotBlank()) { Text("Create local household") }
            } else {
                Text(familyName.ifBlank { "My household" })
                Text("Local household ID: ${familyId!!.take(8)}…")
                OutlinedButton(onClick = {
                    prefs.edit().remove("id").remove("name").apply()
                    familyId = null
                }) { Text("Close local household") }
            }
        }
        if (familyId != null) {
            PageSection("Add household transaction") {
                AmountField(amount, { amount = it })
                OutlinedTextField(description, { description = it }, label = { Text("Description") }, modifier = Modifier.fillMaxWidth())
                error?.let { Text(it, color = androidx.compose.material3.MaterialTheme.colorScheme.error) }
                Button(onClick = {
                    scope.launch {
                        performAction({ error = it }) {
                            repository.addTransaction(
                                amountLaari(amount),
                                description,
                                "Household",
                                "FAMILY",
                                source = "MANUAL",
                                familyId = familyId
                            )
                            amount = ""
                            description = ""
                        }
                    }
                }, enabled = amount.isNotBlank() && description.isNotBlank()) { Text("Save locally") }
            }
            PageSection("Household history") {
                transactions.forEach { SpendRow(it) }
                if (transactions.isEmpty()) Text("No household transactions yet.")
            }
        }
        PageSection("Sync setup required") {
            Text("No google-services.json or Firebase project configuration is present. No household data is uploaded and QR invitations or cloud member synchronization are unavailable until Firebase is configured and security rules are deployed.")
        }
    }
}

@Composable
fun ShoppingScreen(database: AppDatabase) {
    val scope = rememberCoroutineScope()
    val items by remember { database.shoppingDao().observe("PERSONAL") }.collectAsState(initial = emptyList())
    var name by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("1") }
    var unit by remember { mutableStateOf("each") }
    var error by remember { mutableStateOf<String?>(null) }
    PageBody {
        PageSection("Add to shopping list") {
            OutlinedTextField(name, { name = it }, label = { Text("Item") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(quantity, { quantity = it }, label = { Text("Quantity") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), modifier = Modifier.fillMaxWidth())
            OutlinedTextField(unit, { unit = it }, label = { Text("Unit") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            error?.let { Text(it, color = androidx.compose.material3.MaterialTheme.colorScheme.error) }
            Button(onClick = {
                scope.launch {
                    performAction({ error = it }) {
                        val parsedQuantity = quantity.toDoubleOrNull()
                        require(name.isNotBlank() && parsedQuantity != null && parsedQuantity > 0) { "Enter an item and a positive quantity." }
                        database.shoppingDao().save(
                            ShoppingItemEntity(UUID.randomUUID().toString(), name.trim(), parsedQuantity, unit.trim(), 0, "Other", false, "PERSONAL", null)
                        )
                        name = ""
                    }
                }
            }, enabled = name.isNotBlank()) { Text("Add item") }
        }
        PageSection("Your list") {
            if (items.isEmpty()) Text("Your list is empty.")
            items.forEach { item ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(item.name)
                        Text("${item.quantity} ${item.unit}")
                    }
                    Switch(checked = item.purchased, onCheckedChange = { purchased ->
                        scope.launch { database.shoppingDao().update(item.copy(purchased = purchased)) }
                    })
                }
                HorizontalDivider()
            }
        }
    }
}

@Composable
fun PricesScreen(database: AppDatabase) {
    val scope = rememberCoroutineScope()
    val records by remember { database.priceDao().observe() }.collectAsState(initial = emptyList())
    var product by remember { mutableStateOf("") }
    var shop by remember { mutableStateOf("") }
    var unit by remember { mutableStateOf("each") }
    var price by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    PageBody {
        PageSection("Record a local price") {
            OutlinedTextField(product, { product = it }, label = { Text("Product") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(shop, { shop = it }, label = { Text("Shop") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(unit, { unit = it }, label = { Text("Unit") }, modifier = Modifier.fillMaxWidth())
            AmountField(price, { price = it }, "Price (MVR)")
            error?.let { Text(it, color = androidx.compose.material3.MaterialTheme.colorScheme.error) }
            Button(onClick = {
                scope.launch {
                    performAction({ error = it }) {
                        require(product.isNotBlank() && shop.isNotBlank()) { "Enter product and shop." }
                        database.priceDao().insert(
                            PriceRecordEntity(UUID.randomUUID().toString(), product.trim(), shop.trim(), unit.trim(), null, amountLaari(price), System.currentTimeMillis())
                        )
                        product = ""
                        price = ""
                    }
                }
            }, enabled = product.isNotBlank() && shop.isNotBlank() && price.isNotBlank()) { Text("Save price") }
        }
        PageSection("Recent prices") {
            if (records.isEmpty()) Text("No prices recorded yet; this list works offline.")
            records.take(100).forEach {
                Text("${it.productName} · ${it.shopName} · MVR ${Laari.format(it.priceLaari)} / ${it.unit}")
                HorizontalDivider()
            }
        }
    }
}

@Composable
fun ReportScreen(database: AppDatabase) {
    val currentMonth = remember { monthKey() }
    val transactions by remember { database.transactionDao().observeActive("PERSONAL") }
        .collectAsState(initial = emptyList())
    val monthExpenses = transactions.filter { it.kind == TransactionKind.EXPENSE && it.monthKey == currentMonth }
    val total = monthExpenses.fold(0L) { value, item -> Math.addExact(value, item.amountLaari) }
    val grouped = monthExpenses.groupBy { it.category }.mapValues { (_, rows) ->
        rows.fold(0L) { value, row -> Math.addExact(value, row.amountLaari) }
    }.toList().sortedByDescending { it.second }
    PageBody {
        PageSection("Spending report · $currentMonth") {
            Text("Total expenses  MVR ${Laari.format(total)}", style = androidx.compose.material3.MaterialTheme.typography.titleLarge)
            Text("Transfers and income are excluded from expense totals.")
        }
        PageSection("By category") {
            if (grouped.isEmpty()) Text("No expenses recorded this month.")
            grouped.forEach { (category, amount) ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(category)
                    Text("MVR ${Laari.format(amount)}")
                }
                HorizontalDivider()
            }
        }
    }
}

@Composable
fun BillsScreen(database: AppDatabase) {
    val scope = rememberCoroutineScope()
    val bills by remember { database.billDao().observeBills() }.collectAsState(initial = emptyList())
    val payments by remember { database.billDao().observeAllPayments() }.collectAsState(initial = emptyList())
    var name by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Utilities") }
    var error by remember { mutableStateOf<String?>(null) }
    PageBody {
        PageSection("Add bill") {
            OutlinedTextField(name, { name = it }, label = { Text("Bill or provider") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(category, { category = it }, label = { Text("Category") }, modifier = Modifier.fillMaxWidth())
            AmountField(amount, { amount = it })
            error?.let { Text(it, color = androidx.compose.material3.MaterialTheme.colorScheme.error) }
            Button(onClick = {
                scope.launch {
                    performAction({ error = it }) {
                        require(name.isNotBlank()) { "Enter a bill name." }
                        database.billDao().save(
                            BillEntity(UUID.randomUUID().toString(), name.trim(), amountLaari(amount), System.currentTimeMillis(), "MONTHLY", false, category.trim())
                        )
                        name = ""
                        amount = ""
                    }
                }
            }, enabled = name.isNotBlank() && amount.isNotBlank()) { Text("Save bill") }
        }
        PageSection("Bills & payment history") {
            if (bills.isEmpty()) Text("No bills recorded.")
            bills.forEach { bill ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(bill.name)
                        Text("${bill.category} · MVR ${Laari.format(bill.amountLaari)} · ${if (bill.paid) "Paid" else "Due"}")
                    }
                    if (!bill.paid) {
                        TextButton(onClick = {
                            scope.launch {
                                performAction({ error = it }) {
                                    database.withTransaction {
                                        val id = UUID.randomUUID().toString()
                                        database.billDao().update(bill.copy(paid = true))
                                        database.billDao().insertPayment(
                                            BillPaymentEntity(id, bill.id, bill.amountLaari, System.currentTimeMillis(), "MANUAL", null)
                                        )
                                        repositoryForBillPayment(database, bill)
                                    }
                                }
                            }
                        }) { Text("Mark paid") }
                    }
                }
                HorizontalDivider()
            }
            Text("Payments recorded: ${payments.size}")
            payments.take(20).forEach {
                Text("MVR ${Laari.format(it.amountLaari)} · ${formatDate(it.paidAt)}")
            }
        }
    }
}

private suspend fun repositoryForBillPayment(database: AppDatabase, bill: BillEntity) {
    database.transactionDao().insert(
        TransactionEntity(
            id = "bill-${UUID.randomUUID()}",
            amountLaari = bill.amountLaari,
            description = bill.name,
            category = bill.category,
            timestamp = System.currentTimeMillis(),
            monthKey = monthKey(),
            mode = "PERSONAL",
            accountId = null,
            accountTransactionId = null,
            source = "BILL_PAYMENT",
            kind = TransactionKind.EXPENSE
        )
    )
    val key = monthKey()
    val existing = database.budgetDao().find(key, "PERSONAL")
        ?: BudgetEntity(key, "PERSONAL", null, 0, 0, 0)
    val spent = database.transactionDao().sumMonth("PERSONAL", key, TransactionKind.EXPENSE)
    database.budgetDao().upsert(existing.copy(spentLaari = spent))
}

@Composable
fun PlansScreen(database: AppDatabase) {
    val scope = rememberCoroutineScope()
    val plans by remember { database.planDao().observe() }.collectAsState(initial = emptyList())
    var name by remember { mutableStateOf("") }
    var priority by remember { mutableStateOf("Normal") }
    var error by remember { mutableStateOf<String?>(null) }
    PageBody {
        PageSection("Plan to do") {
            OutlinedTextField(name, { name = it }, label = { Text("Plan or task") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(priority, { priority = it }, label = { Text("Priority") }, modifier = Modifier.fillMaxWidth())
            error?.let { Text(it, color = androidx.compose.material3.MaterialTheme.colorScheme.error) }
            Button(onClick = {
                scope.launch {
                    performAction({ error = it }) {
                        require(name.isNotBlank()) { "Enter a plan." }
                        database.planDao().insert(
                            PlanEntity(UUID.randomUUID().toString(), name.trim(), null, priority.trim(), false, false)
                        )
                        name = ""
                    }
                }
            }, enabled = name.isNotBlank()) { Text("Add plan") }
        }
        PageSection("Upcoming list") {
            if (plans.isEmpty()) Text("No plans added.")
            plans.forEach { plan ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text(plan.name, modifier = Modifier.weight(1f))
                    Switch(checked = plan.completed, onCheckedChange = { done ->
                        scope.launch { database.planDao().update(plan.copy(completed = done)) }
                    })
                }
                HorizontalDivider()
            }
        }
    }
}

@Composable
fun SettingsScreen(database: AppDatabase) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val prefs = remember { context.getSharedPreferences("my_budget_preferences", Context.MODE_PRIVATE) }
    val backupManager = remember(database) { LocalBackupManager(database) }
    var duplicateEnabled by remember { mutableStateOf(prefs.getBoolean("duplicate_sms_enabled", false)) }
    var senderId by remember { mutableStateOf("") }
    var senderCount by remember { mutableStateOf(BankSenderAllowlist.count(context)) }
    var duplicateWindow by remember { mutableStateOf(prefs.getInt("duplicate_window_minutes", 10)) }
    var backupPassphrase by remember { mutableStateOf("") }
    var backupBusy by remember { mutableStateOf(false) }
    var pendingRestore by remember { mutableStateOf<Uri?>(null) }
    var showRestoreConfirmation by remember { mutableStateOf(false) }
    var showSmsDisclosure by remember { mutableStateOf(false) }
    var status by remember { mutableStateOf<String?>(null) }
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { results ->
        val smsGranted = results[Manifest.permission.RECEIVE_SMS] == true ||
            ContextCompat.checkSelfPermission(context, Manifest.permission.RECEIVE_SMS) == PackageManager.PERMISSION_GRANTED
        duplicateEnabled = smsGranted
        prefs.edit().putBoolean("duplicate_sms_enabled", smsGranted).apply()
        status = if (smsGranted) {
            if (Build.VERSION.SDK_INT >= 33 && results[Manifest.permission.POST_NOTIFICATIONS] == false) {
                "SMS processing is enabled locally, but Android notifications were not allowed."
            } else {
                "Smart Duplicate Payment Alert is enabled."
            }
        } else {
            "SMS access was not granted. You can still add transactions manually."
        }
    }
    val backupPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/octet-stream")
    ) { uri ->
        if (uri != null) {
            val passphrase = backupPassphrase.toCharArray()
            backupBusy = true
            scope.launch {
                try {
                    withContext(Dispatchers.IO) {
                        backupManager.export(context.contentResolver, uri, passphrase)
                    }
                    status = "Encrypted backup created."
                } catch (cancelled: CancellationException) {
                    throw cancelled
                } catch (exception: Exception) {
                    status = exception.message ?: "Backup export failed."
                } finally {
                    passphrase.fill('\u0000')
                    backupPassphrase = ""
                    backupBusy = false
                }
            }
        }
    }
    val restorePicker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            pendingRestore = uri
            showRestoreConfirmation = true
        }
    }

    PageBody {
        PageSection("Smart Duplicate Payment Alert") {
            Text("Optional. Add the bank’s sender ID below. Only messages from configured sender IDs with supported payment wording and MVR amounts are processed locally. The app does not read your SMS inbox, save message bodies or phone numbers, or upload SMS content.")
            Text("Manual transaction entry remains available if you decline.")
            OutlinedTextField(
                senderId,
                { senderId = it },
                label = { Text("Bank SMS sender ID") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Button(onClick = {
                try {
                    BankSenderAllowlist.add(context, senderId)
                    senderId = ""
                    senderCount = BankSenderAllowlist.count(context)
                    status = "Sender ID saved as a one-way hash on this device."
                } catch (exception: IllegalArgumentException) {
                    status = exception.message ?: "Enter a sender ID."
                }
            }, enabled = senderId.isNotBlank()) { Text("Add sender ID") }
            Text("Approved sender IDs stored: $senderCount")
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("Alert window")
                listOf(5, 10, 15, 30).forEach { minutes ->
                    androidx.compose.material3.FilterChip(
                        selected = duplicateWindow == minutes,
                        onClick = {
                            duplicateWindow = minutes
                            prefs.edit().putInt("duplicate_window_minutes", minutes).apply()
                        },
                        label = { Text("$minutes min") }
                    )
                }
            }
            Switch(
                checked = duplicateEnabled,
                onCheckedChange = { enabled ->
                    if (enabled && senderCount == 0) {
                        status = "Add at least one trusted bank sender ID before enabling SMS alerts."
                    } else if (enabled) showSmsDisclosure = true
                    else {
                        duplicateEnabled = false
                        prefs.edit().putBoolean("duplicate_sms_enabled", false).apply()
                        status = "SMS processing is off."
                    }
                }
            )
        }
        PageSection("Offline & privacy") {
            Text("Personal budgets, accounts, bills, lists, and receipts are stored locally. No account is required for personal use.")
            Text("Family cloud synchronization is not configured in this build.")
        }
        PageSection("Encrypted backup & restore") {
            Text("Backups include local financial and receipt history. They are encrypted with your passphrase before leaving the app. Keep the passphrase safe; it cannot be recovered.")
            OutlinedTextField(
                backupPassphrase,
                { backupPassphrase = it },
                label = { Text("Backup passphrase (12+ characters)") },
                visualTransformation = PasswordVisualTransformation(),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = { backupPicker.launch("my-budget-backup.mvb") },
                    enabled = backupPassphrase.length >= 12 && !backupBusy
                ) { Text("Create backup") }
                OutlinedButton(
                    onClick = { restorePicker.launch(arrayOf("application/octet-stream", "*/*")) },
                    enabled = backupPassphrase.length >= 12 && !backupBusy
                ) { Text("Restore backup") }
            }
            if (backupBusy) Text("Processing encrypted backup on this device…")
        }
        status?.let { Text(it) }
    }

    if (showSmsDisclosure) {
        AlertDialog(
            onDismissRequest = { showSmsDisclosure = false },
            title = { Text("Enable local SMS alerts?") },
            text = {
                Text("MY BUDGET uses RECEIVE_SMS only after you turn on this feature. It checks supported transaction messages locally for possible repeats. SMS inbox access is not requested; messages are not uploaded or saved. You can turn this off at any time.")
            },
            confirmButton = {
                TextButton(onClick = {
                    showSmsDisclosure = false
                    val permissions = mutableListOf(Manifest.permission.RECEIVE_SMS)
                    if (Build.VERSION.SDK_INT >= 33) permissions.add(Manifest.permission.POST_NOTIFICATIONS)
                    permissionLauncher.launch(permissions.toTypedArray())
                }) { Text("Continue") }
            },
            dismissButton = {
                TextButton(onClick = { showSmsDisclosure = false }) { Text("Not now") }
            }
        )
    }
    if (showRestoreConfirmation && pendingRestore != null) {
        AlertDialog(
            onDismissRequest = {
                showRestoreConfirmation = false
                pendingRestore = null
            },
            title = { Text("Replace local data?") },
            text = {
                Text("Restore replaces all MY BUDGET records on this device with the validated backup. If any row fails validation, the database transaction rolls back. Personal data is not uploaded.")
            },
            confirmButton = {
                TextButton(onClick = {
                    val uri = pendingRestore
                    showRestoreConfirmation = false
                    pendingRestore = null
                    if (uri != null) {
                        val passphrase = backupPassphrase.toCharArray()
                        backupBusy = true
                        scope.launch {
                            try {
                                withContext(Dispatchers.IO) {
                                    backupManager.restore(context.contentResolver, uri, passphrase)
                                }
                                status = "Backup restored and validated."
                            } catch (cancelled: CancellationException) {
                                throw cancelled
                            } catch (exception: Exception) {
                                status = exception.message ?: "Backup restore failed; local data was not replaced."
                            } finally {
                                passphrase.fill('\u0000')
                                backupPassphrase = ""
                                backupBusy = false
                            }
                        }
                    }
                }) { Text("Replace local data") }
            },
            dismissButton = {
                TextButton(onClick = {
                    showRestoreConfirmation = false
                    pendingRestore = null
                }) { Text("Cancel") }
            }
        )
    }
}
