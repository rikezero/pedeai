package com.rikezero.pedeai.presentation.orderdetail

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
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
import com.rikezero.pedeai.domain.usecase.GetOrderByIdUseCase
import com.rikezero.pedeai.presentation.FakeOrderRepository
import com.rikezero.pedeai.presentation.common.formatAsCurrency
import com.rikezero.pedeai.presentation.theme.PedeAiTheme
import com.rikezero.pedeai.presentation.theme.ThemeViewModel
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.math.BigDecimal

@RunWith(AndroidJUnit4::class)
class OrderDetailScreenTest {

    @get:Rule
    val composeRule = createComposeRule()

    private fun themeViewModel(): ThemeViewModel {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        return ThemeViewModel(ThemePreferences(context))
    }

    private val sampleOrder = Order(
        id = 5,
        customerName = "Ana Maria",
        items = listOf(
            OrderItem("Caderno escolar", 4, BigDecimal("39.90")),
            OrderItem("Borracha", 3, BigDecimal("4.99"))
        )
    )

    @Test
    fun showsReceipt_withCustomerItemsAndTotal() {
        val repository = FakeOrderRepository(initialOrders = listOf(sampleOrder))

        composeRule.setContent {
            PedeAiTheme {
                OrderDetailScreen(
                    orderId = 5,
                    onBack = {},
                    viewModel = OrderDetailViewModel(GetOrderByIdUseCase(repository), orderId = 5),
                    themeViewModel = themeViewModel()
                )
            }
        }

        composeRule.onNodeWithTag(OrderDetailScreenTestTags.RECEIPT_CARD).assertIsDisplayed()
        composeRule.onNodeWithText("Ana Maria").assertIsDisplayed()
        composeRule.onNodeWithText("Caderno escolar").assertIsDisplayed()
        // 4 × 39,90 + 3 × 4,99 = 159,60 + 14,97 = 174,57 — formatted via the app's own
        // formatter because pt-BR currency output uses a non-breaking space after "R$"
        composeRule.onNodeWithTag(OrderDetailScreenTestTags.TOTAL_VALUE)
            .assertTextEquals(BigDecimal("174.57").formatAsCurrency())
    }

    @Test
    fun showsNotFoundState_whenOrderDoesNotExist() {
        composeRule.setContent {
            PedeAiTheme {
                OrderDetailScreen(
                    orderId = 99,
                    onBack = {},
                    viewModel = OrderDetailViewModel(GetOrderByIdUseCase(FakeOrderRepository()), orderId = 99),
                    themeViewModel = themeViewModel()
                )
            }
        }

        composeRule.onNodeWithTag(OrderDetailScreenTestTags.NOT_FOUND).assertIsDisplayed()
    }

    @Test
    fun tappingBackButton_invokesCallback() {
        var backClicked = false
        val repository = FakeOrderRepository(initialOrders = listOf(sampleOrder))

        composeRule.setContent {
            PedeAiTheme {
                OrderDetailScreen(
                    orderId = 5,
                    onBack = { backClicked = true },
                    viewModel = OrderDetailViewModel(GetOrderByIdUseCase(repository), orderId = 5),
                    themeViewModel = themeViewModel()
                )
            }
        }

        composeRule.onNodeWithContentDescription("Voltar").performClick()

        assertTrue(backClicked)
    }
}
