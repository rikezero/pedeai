package com.rikezero.pedeai.presentation.orders

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.rikezero.pedeai.data.local.ThemePreferences
import com.rikezero.pedeai.domain.model.Order
import com.rikezero.pedeai.domain.model.OrderItem
import com.rikezero.pedeai.domain.usecase.GetOrdersUseCase
import com.rikezero.pedeai.presentation.FakeOrderRepository
import com.rikezero.pedeai.presentation.theme.PedeAiTheme
import com.rikezero.pedeai.presentation.theme.ThemeViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.math.BigDecimal

@RunWith(AndroidJUnit4::class)
class OrdersScreenTest {

    @get:Rule
    val composeRule = createComposeRule()

    private fun themeViewModel(): ThemeViewModel {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        return ThemeViewModel(ThemePreferences(context))
    }

    @Test
    fun showsEmptyState_whenThereAreNoOrders() {
        composeRule.setContent {
            PedeAiTheme {
                OrdersScreen(
                    onBack = {},
                    onNewSale = {},
                    onOrderClick = {},
                    viewModel = OrdersViewModel(GetOrdersUseCase(FakeOrderRepository())),
                    themeViewModel = themeViewModel()
                )
            }
        }

        composeRule.onNodeWithTag(OrdersScreenTestTags.EMPTY_STATE).assertIsDisplayed()
    }

    @Test
    fun showsOrderCard_whenOrdersExist() {
        val repository = FakeOrderRepository(
            initialOrders = listOf(
                Order(
                    id = 7,
                    customerName = "Ana Maria",
                    items = listOf(OrderItem("Caderno escolar", 4, BigDecimal("39.90")))
                )
            )
        )

        composeRule.setContent {
            PedeAiTheme {
                OrdersScreen(
                    onBack = {},
                    onNewSale = {},
                    onOrderClick = {},
                    viewModel = OrdersViewModel(GetOrdersUseCase(repository)),
                    themeViewModel = themeViewModel()
                )
            }
        }

        composeRule.onNodeWithTag(OrdersScreenTestTags.orderCard(7)).assertIsDisplayed()
        composeRule.onNodeWithText("Ana Maria").assertIsDisplayed()
    }

    @Test
    fun tappingNewSaleButton_invokesCallback() {
        var newSaleClicked = false

        composeRule.setContent {
            PedeAiTheme {
                OrdersScreen(
                    onBack = {},
                    onNewSale = { newSaleClicked = true },
                    onOrderClick = {},
                    viewModel = OrdersViewModel(GetOrdersUseCase(FakeOrderRepository())),
                    themeViewModel = themeViewModel()
                )
            }
        }

        composeRule.onNodeWithTag(OrdersScreenTestTags.NEW_SALE_BUTTON).performClick()

        assertTrue(newSaleClicked)
    }

    @Test
    fun tappingOrderCard_invokesCallbackWithThatOrder() {
        val repository = FakeOrderRepository(
            initialOrders = listOf(
                Order(id = 3, customerName = "Hitallo", items = listOf(OrderItem("Lapis", 2, BigDecimal("1.50"))))
            )
        )
        var clickedOrder: Order? = null

        composeRule.setContent {
            PedeAiTheme {
                OrdersScreen(
                    onBack = {},
                    onNewSale = {},
                    onOrderClick = { clickedOrder = it },
                    viewModel = OrdersViewModel(GetOrdersUseCase(repository)),
                    themeViewModel = themeViewModel()
                )
            }
        }

        composeRule.onNodeWithTag(OrdersScreenTestTags.orderCard(3)).performClick()

        assertEquals(3L, clickedOrder?.id)
    }

    @Test
    fun tappingBackButton_invokesCallback() {
        var backClicked = false

        composeRule.setContent {
            PedeAiTheme {
                OrdersScreen(
                    onBack = { backClicked = true },
                    onNewSale = {},
                    onOrderClick = {},
                    viewModel = OrdersViewModel(GetOrdersUseCase(FakeOrderRepository())),
                    themeViewModel = themeViewModel()
                )
            }
        }

        composeRule.onNodeWithContentDescription("Voltar").performClick()

        assertTrue(backClicked)
    }
}
