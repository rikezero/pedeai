package com.rikezero.pedeai.presentation.home

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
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
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.math.BigDecimal

@RunWith(AndroidJUnit4::class)
class HomeScreenTest {

    @get:Rule
    val composeRule = createComposeRule()

    private fun themeViewModel(): ThemeViewModel {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        return ThemeViewModel(ThemePreferences(context))
    }

    @Test
    fun displaysTotalSalesAndOrderCountFromExistingOrders() {
        val repository = FakeOrderRepository(
            initialOrders = listOf(
                Order(id = 1, customerName = "Maria", items = listOf(OrderItem("Caneta", 3, BigDecimal("2.50")))),
                Order(id = 2, customerName = "Joao", items = listOf(OrderItem("Mochila", 1, BigDecimal("89.90"))))
            )
        )

        composeRule.setContent {
            PedeAiTheme {
                HomeScreen(
                    onNewSale = {},
                    onViewOrders = {},
                    viewModel = HomeViewModel(GetOrdersUseCase(repository)),
                    themeViewModel = themeViewModel()
                )
            }
        }

        composeRule.onNodeWithTag(HomeScreenTestTags.TOTAL_SALES_VALUE).assertIsDisplayed()
        composeRule.onNodeWithTag(HomeScreenTestTags.ORDER_COUNT_LABEL).assertTextEquals("2 pedidos")
    }

    @Test
    fun emptyRepository_showsZeroOrdersCount() {
        composeRule.setContent {
            PedeAiTheme {
                HomeScreen(
                    onNewSale = {},
                    onViewOrders = {},
                    viewModel = HomeViewModel(GetOrdersUseCase(FakeOrderRepository())),
                    themeViewModel = themeViewModel()
                )
            }
        }

        composeRule.onNodeWithTag(HomeScreenTestTags.ORDER_COUNT_LABEL).assertTextEquals("0 pedidos")
    }

    @Test
    fun tappingNewSaleButton_invokesCallback() {
        var newSaleClicked = false

        composeRule.setContent {
            PedeAiTheme {
                HomeScreen(
                    onNewSale = { newSaleClicked = true },
                    onViewOrders = {},
                    viewModel = HomeViewModel(GetOrdersUseCase(FakeOrderRepository())),
                    themeViewModel = themeViewModel()
                )
            }
        }

        composeRule.onNodeWithTag(HomeScreenTestTags.NEW_SALE_BUTTON).performClick()

        assertTrue(newSaleClicked)
    }

    @Test
    fun tappingViewOrdersButton_invokesCallback() {
        var viewOrdersClicked = false

        composeRule.setContent {
            PedeAiTheme {
                HomeScreen(
                    onNewSale = {},
                    onViewOrders = { viewOrdersClicked = true },
                    viewModel = HomeViewModel(GetOrdersUseCase(FakeOrderRepository())),
                    themeViewModel = themeViewModel()
                )
            }
        }

        composeRule.onNodeWithTag(HomeScreenTestTags.VIEW_ORDERS_BUTTON).performClick()

        assertTrue(viewOrdersClicked)
    }
}
