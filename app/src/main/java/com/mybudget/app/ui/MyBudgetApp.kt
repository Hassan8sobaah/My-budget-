package com.mybudget.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.IconButton
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.mybudget.app.data.AppDatabase
import com.mybudget.app.data.FinancialRepository
import com.mybudget.app.data.Laari
import kotlinx.coroutines.launch

object Routes {
    const val Home = "home"
    const val Budget = "budget"
    const val Bank = "bank"
    const val Family = "family"
    const val Scan = "scan"
    const val Shopping = "shopping"
    const val Prices = "prices"
    const val Report = "report"
    const val Bills = "bills"
    const val Plans = "plans"
    const val Settings = "settings"
}

data class SmsAlertDetails(
    val amountLaari: Long,
    val merchant: String,
    val previousTimestamp: Long,
    val reason: String
)

private val allDestinations = listOf(
    Routes.Home to "Home Dashboard",
    Routes.Budget to "Budget Settings",
    Routes.Bank to "Bank & Savings",
    Routes.Family to "Family Budget",
    Routes.Scan to "Scan Receipt",
    Routes.Shopping to "Shopping List",
    Routes.Prices to "Prices",
    Routes.Report to "Report",
    Routes.Bills to "Bills & Rent",
    Routes.Plans to "Plan To Do",
    Routes.Settings to "Settings"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyBudgetApp(
    database: AppDatabase,
    repository: FinancialRepository,
    alertDetails: SmsAlertDetails? = null,
    onDismissAlert: () -> Unit = {}
) {
    val nav = rememberNavController()
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val entry by nav.currentBackStackEntryAsState()
    val currentRoute = entry?.destination?.route ?: Routes.Home
    val currentTitle = when (currentRoute) {
        Routes.Home -> "ހަރަދު"
        else -> allDestinations.firstOrNull { it.first == currentRoute }?.second ?: "ހަރަދު"
    }
    val bottomDestinations = listOf(Routes.Home, Routes.Shopping, Routes.Scan, Routes.Report, Routes.Settings)

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text(
                    text = "ހަރަދު",
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 24.dp),
                    color = Color(0xFF2F7D5B)
                )
                HorizontalDivider()
                allDestinations.forEach { (route, label) ->
                    NavigationDrawerItem(
                        label = { Text(label) },
                        selected = currentRoute == route,
                        onClick = {
                            scope.launch { drawerState.close() }
                            nav.navigate(route) {
                                popUpTo(nav.graph.findStartDestination().id) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        modifier = Modifier.padding(horizontal = 12.dp)
                    )
                }
            }
        }
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFFF1FBF6), Color(0xFFF6FAFF), Color(0xFFFDF4F8))
                    )
                )
        ) {
            Scaffold(
                containerColor = Color.Transparent,
                topBar = {
                    TopAppBar(
                        title = { Text(currentTitle) },
                        navigationIcon = {
                            IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                Text("☰", color = Color(0xFF2F7D5B))
                            }
                        }
                    )
                },
                bottomBar = {
                    NavigationBar(containerColor = Color(0xEFFFFFFF)) {
                        bottomDestinations.forEach { route ->
                            val label = allDestinations.first { it.first == route }.second
                            NavigationBarItem(
                                selected = entry?.destination?.hierarchy?.any { it.route == route } == true,
                                onClick = {
                                    nav.navigate(route) {
                                        popUpTo(nav.graph.findStartDestination().id) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                icon = { Text(label.take(1)) },
                                label = { Text(label.removeSuffix(" Dashboard")) }
                            )
                        }
                    }
                }
            ) { padding ->
                NavHost(navController = nav, startDestination = Routes.Home, modifier = Modifier.padding(padding)) {
                    composable(Routes.Home) { HomeScreen(database, repository) }
                    composable(Routes.Budget) { BudgetScreen(database) }
                    composable(Routes.Bank) { BankScreen(database, repository) }
                    composable(Routes.Family) { FamilyBudgetScreen(database, repository) }
                    composable(Routes.Scan) { ReceiptScreen(database, repository) }
                    composable(Routes.Shopping) { ShoppingScreen(database) }
                    composable(Routes.Prices) { PricesScreen(database) }
                    composable(Routes.Report) { ReportScreen(database) }
                    composable(Routes.Bills) { BillsScreen(database) }
                    composable(Routes.Plans) { PlansScreen(database) }
                    composable(Routes.Settings) { SettingsScreen(database) }
                }
            }
        }
        alertDetails?.let { alert ->
            AlertDialog(
                onDismissRequest = onDismissAlert,
                title = { Text("Possible Repeat Payment") },
                text = {
                    androidx.compose.foundation.layout.Column(verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(6.dp)) {
                        Text("MVR ${Laari.format(alert.amountLaari)} · ${alert.merchant}")
                        Text("Previous payment: ${java.text.DateFormat.getDateTimeInstance().format(java.util.Date(alert.previousTimestamp))}")
                        Text("Reason: ${alert.reason}")
                    }
                },
                confirmButton = { TextButton(onClick = onDismissAlert) { Text("Close") } }
            )
        }
    }
}

@Composable
fun SoftCard(content: @Composable () -> Unit) {
    androidx.compose.material3.Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = androidx.compose.material3.CardDefaults.cardColors(containerColor = Color(0xD9FFFFFF)),
        elevation = androidx.compose.material3.CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        androidx.compose.foundation.layout.Column(
            modifier = Modifier.padding(18.dp),
            content = { content() }
        )
    }
}
