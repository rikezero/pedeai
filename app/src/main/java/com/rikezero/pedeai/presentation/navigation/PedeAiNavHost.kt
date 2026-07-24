package com.rikezero.pedeai.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.rikezero.pedeai.presentation.home.HomeScreen
import com.rikezero.pedeai.presentation.neworder.NewOrderScreen
import com.rikezero.pedeai.presentation.orders.OrdersScreen

private object Routes {
    const val HOME = "home"
    const val NEW_ORDER = "new_order"
    const val ORDERS = "orders"
}

@Composable
fun PedeAiNavHost(navController: NavHostController = rememberNavController()) {
    NavHost(navController = navController, startDestination = Routes.HOME) {
        composable(Routes.HOME) {
            HomeScreen(
                onNewSale = { navController.navigate(Routes.NEW_ORDER) },
                onViewOrders = { navController.navigate(Routes.ORDERS) }
            )
        }
        composable(Routes.NEW_ORDER) {
            NewOrderScreen(
                onOrderSaved = { navController.popBackStack() },
                onCancel = { navController.popBackStack() }
            )
        }
        composable(Routes.ORDERS) {
            OrdersScreen()
        }
    }
}
