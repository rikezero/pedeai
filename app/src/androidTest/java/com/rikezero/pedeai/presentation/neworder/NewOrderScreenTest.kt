package com.rikezero.pedeai.presentation.neworder

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.rikezero.pedeai.domain.usecase.SaveOrderUseCase
import com.rikezero.pedeai.presentation.FakeOrderRepository
import com.rikezero.pedeai.presentation.theme.PedeAiTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class NewOrderScreenTest {

    @get:Rule
    val composeRule = createComposeRule()

    private fun viewModel() = NewOrderViewModel(SaveOrderUseCase(FakeOrderRepository()))

    @Test
    fun addItemButton_staysDisabled_untilFormIsValid() {
        composeRule.setContent {
            PedeAiTheme {
                NewOrderScreen(onOrderSaved = {}, onCancel = {}, viewModel = viewModel())
            }
        }

        composeRule.onNodeWithTag(NewOrderScreenTestTags.ADD_ITEM_BUTTON).assertIsNotEnabled()

        composeRule.onNodeWithTag(NewOrderScreenTestTags.PRODUCT_NAME_FIELD).performTextInput("Caderno")
        composeRule.onNodeWithTag(NewOrderScreenTestTags.QUANTITY_FIELD).performTextInput("2")
        composeRule.onNodeWithTag(NewOrderScreenTestTags.UNIT_PRICE_FIELD).performTextInput("1990")

        composeRule.onNodeWithTag(NewOrderScreenTestTags.ADD_ITEM_BUTTON).assertIsEnabled()
    }

    @Test
    fun unitPriceField_masksDigitsAsCentsFirstWhileTyping() {
        composeRule.setContent {
            PedeAiTheme {
                NewOrderScreen(onOrderSaved = {}, onCancel = {}, viewModel = viewModel())
            }
        }

        // "3990" typed into the mask should render as "39,90" (cents-first mask, R$ implied by the label)
        composeRule.onNodeWithTag(NewOrderScreenTestTags.UNIT_PRICE_FIELD).performTextInput("3990")

        composeRule.onNodeWithText("39,90").assertIsDisplayed()
    }

    @Test
    fun quantityField_stripsNonDigitCharacters() {
        composeRule.setContent {
            PedeAiTheme {
                NewOrderScreen(onOrderSaved = {}, onCancel = {}, viewModel = viewModel())
            }
        }

        // letters, decimal point and minus sign must never reach the stored value — only digits survive
        composeRule.onNodeWithTag(NewOrderScreenTestTags.QUANTITY_FIELD).performTextInput("1a2.-b3")

        composeRule.onNodeWithText("123").assertIsDisplayed()
    }

    @Test
    fun quantityField_showsErrorMessage_whenZero() {
        composeRule.setContent {
            PedeAiTheme {
                NewOrderScreen(onOrderSaved = {}, onCancel = {}, viewModel = viewModel())
            }
        }

        composeRule.onNodeWithTag(NewOrderScreenTestTags.QUANTITY_FIELD).performTextInput("0")

        composeRule.onNodeWithText("A quantidade deve ser maior que zero").assertIsDisplayed()
    }

    @Test
    fun unitPriceField_showsErrorMessage_whenZero() {
        composeRule.setContent {
            PedeAiTheme {
                NewOrderScreen(onOrderSaved = {}, onCancel = {}, viewModel = viewModel())
            }
        }

        composeRule.onNodeWithTag(NewOrderScreenTestTags.UNIT_PRICE_FIELD).performTextInput("0")

        composeRule.onNodeWithText("Informe um valor maior que zero").assertIsDisplayed()
    }

    @Test
    fun addingItem_appendsToItemsListAndResetsForm() {
        composeRule.setContent {
            PedeAiTheme {
                NewOrderScreen(onOrderSaved = {}, onCancel = {}, viewModel = viewModel())
            }
        }

        composeRule.onNodeWithTag(NewOrderScreenTestTags.PRODUCT_NAME_FIELD).performTextInput("Caneta")
        composeRule.onNodeWithTag(NewOrderScreenTestTags.QUANTITY_FIELD).performTextInput("3")
        composeRule.onNodeWithTag(NewOrderScreenTestTags.UNIT_PRICE_FIELD).performTextInput("250")
        composeRule.onNodeWithTag(NewOrderScreenTestTags.ADD_ITEM_BUTTON).performClick()

        composeRule.onNodeWithTag(NewOrderScreenTestTags.ITEMS_LIST).assertIsDisplayed()
        composeRule.onNodeWithText("Caneta").assertIsDisplayed()
        // Add-item button goes back to disabled since the item form was cleared after adding
        composeRule.onNodeWithTag(NewOrderScreenTestTags.ADD_ITEM_BUTTON).assertIsNotEnabled()
    }

    @Test
    fun saveButton_staysDisabled_untilCustomerNameAndAtLeastOneItemArePresent() {
        composeRule.setContent {
            PedeAiTheme {
                NewOrderScreen(onOrderSaved = {}, onCancel = {}, viewModel = viewModel())
            }
        }

        composeRule.onNodeWithTag(NewOrderScreenTestTags.SAVE_BUTTON).assertIsNotEnabled()

        composeRule.onNodeWithTag(NewOrderScreenTestTags.CUSTOMER_NAME_FIELD).performTextInput("Maria")
        composeRule.onNodeWithTag(NewOrderScreenTestTags.PRODUCT_NAME_FIELD).performTextInput("Caneta")
        composeRule.onNodeWithTag(NewOrderScreenTestTags.QUANTITY_FIELD).performTextInput("1")
        composeRule.onNodeWithTag(NewOrderScreenTestTags.UNIT_PRICE_FIELD).performTextInput("100")
        composeRule.onNodeWithTag(NewOrderScreenTestTags.ADD_ITEM_BUTTON).performClick()

        composeRule.onNodeWithTag(NewOrderScreenTestTags.SAVE_BUTTON).assertIsEnabled()
    }

    @Test
    fun saveButton_staysDisabled_whenCustomerNameIsMissingEvenWithAnItem() {
        composeRule.setContent {
            PedeAiTheme {
                NewOrderScreen(onOrderSaved = {}, onCancel = {}, viewModel = viewModel())
            }
        }

        composeRule.onNodeWithTag(NewOrderScreenTestTags.PRODUCT_NAME_FIELD).performTextInput("Caneta")
        composeRule.onNodeWithTag(NewOrderScreenTestTags.QUANTITY_FIELD).performTextInput("1")
        composeRule.onNodeWithTag(NewOrderScreenTestTags.UNIT_PRICE_FIELD).performTextInput("100")
        composeRule.onNodeWithTag(NewOrderScreenTestTags.ADD_ITEM_BUTTON).performClick()

        composeRule.onNodeWithTag(NewOrderScreenTestTags.SAVE_BUTTON).assertIsNotEnabled()
    }
}
