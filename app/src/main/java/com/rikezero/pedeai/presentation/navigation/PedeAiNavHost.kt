package com.rikezero.pedeai.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.rikezero.pedeai.presentation.home.HomeScreen
import com.rikezero.pedeai.presentation.neworder.NewOrderScreen
import com.rikezero.pedeai.presentation.orderdetail.OrderDetailScreen
import com.rikezero.pedeai.presentation.orders.OrdersScreen

private object Routes {
    const val HOME = "home"
    const val NEW_ORDER = "new_order"
    const val ORDERS = "orders"
    const val ORDER_DETAIL_ARG = "orderId"
    const val ORDER_DETAIL = "order_detail/{$ORDER_DETAIL_ARG}"

    fun orderDetail(orderId: Long) = "order_detail/$orderId"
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
            OrdersScreen(
                onBack = { navController.popBackStack() },
                onNewSale = { navController.navigate(Routes.NEW_ORDER) },
                onOrderClick = { order -> navController.navigate(Routes.orderDetail(order.id)) }
            )
        }
        composable(
            route = Routes.ORDER_DETAIL,
            arguments = listOf(navArgument(Routes.ORDER_DETAIL_ARG) { type = NavType.LongType })
        ) { backStackEntry ->
            val orderId = backStackEntry.arguments?.getLong(Routes.ORDER_DETAIL_ARG) ?: return@composable
            OrderDetailScreen(
                orderId = orderId,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
