package com.rikezero.pedeai.presentation.neworder

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.outlined.AddShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rikezero.pedeai.R
import com.rikezero.pedeai.domain.model.OrderItem
import com.rikezero.pedeai.presentation.common.EmptyState
import com.rikezero.pedeai.presentation.common.PedeAiTopBar
import com.rikezero.pedeai.presentation.common.formatAsCurrency
import com.rikezero.pedeai.presentation.common.formatAsDecimalInput
import com.rikezero.pedeai.presentation.theme.PedeAiButtonShape
import com.rikezero.pedeai.presentation.theme.PedeAiCompactButtonShape
import com.rikezero.pedeai.presentation.theme.ThemeViewModel
import com.rikezero.pedeai.presentation.theme.moneyTextStyle
import org.koin.androidx.compose.koinViewModel

object NewOrderScreenTestTags {
    const val CUSTOMER_NAME_FIELD = "new_order_customer_name_field"
    const val PRODUCT_NAME_FIELD = "new_order_product_name_field"
    const val QUANTITY_FIELD = "new_order_quantity_field"
    const val UNIT_PRICE_FIELD = "new_order_unit_price_field"
    const val ADD_ITEM_BUTTON = "new_order_add_item_button"
    const val CANCEL_BUTTON = "new_order_cancel_button"
    const val SAVE_BUTTON = "new_order_save_button"
    const val ITEMS_LIST = "new_order_items_list"
}

@Composable
fun NewOrderScreen(
    onOrderSaved: () -> Unit,
    onCancel: () -> Unit,
    viewModel: NewOrderViewModel = koinViewModel(),
    themeViewModel: ThemeViewModel = koinViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val isDarkMode by themeViewModel.isDarkMode.collectAsState()

    LaunchedEffect(uiState.orderSaved) {
        if (uiState.orderSaved) onOrderSaved()
    }

    Scaffold(
        topBar = {
            PedeAiTopBar(
                title = stringResource(R.string.screen_title_new_order),
                onBack = onCancel,
                actions = {
                    IconButton(onClick = themeViewModel::toggleDarkMode) {
                        Icon(
                            imageVector = if (isDarkMode) Icons.Filled.LightMode else Icons.Filled.DarkMode,
                            contentDescription = stringResource(R.string.action_toggle_theme)
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = uiState.customerName,
                onValueChange = viewModel::onCustomerNameChange,
                label = { Text(stringResource(R.string.label_customer)) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                modifier = Modifier.fillMaxWidth().testTag(NewOrderScreenTestTags.CUSTOMER_NAME_FIELD)
            )

            HorizontalDivider()
            Text(stringResource(R.string.label_product))

            OutlinedTextField(
                value = uiState.itemForm.productName,
                onValueChange = viewModel::onProductNameChange,
                label = { Text(stringResource(R.string.label_product_name)) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                modifier = Modifier.fillMaxWidth().testTag(NewOrderScreenTestTags.PRODUCT_NAME_FIELD)
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = uiState.itemForm.quantity,
                    onValueChange = viewModel::onQuantityChange,
                    label = { Text(stringResource(R.string.label_quantity)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    isError = uiState.itemForm.quantityIsInvalid,
                    supportingText = {
                        if (uiState.itemForm.quantityIsInvalid) {
                            Text(stringResource(R.string.error_quantity_invalid))
                        }
                    },
                    modifier = Modifier.weight(1f).testTag(NewOrderScreenTestTags.QUANTITY_FIELD)
                )
                val unitPriceDisplay = uiState.itemForm.unitPriceAmount.formatAsDecimalInput()
                OutlinedTextField(
                    value = TextFieldValue(text = unitPriceDisplay, selection = TextRange(unitPriceDisplay.length)),
                    onValueChange = { viewModel.onUnitPriceChange(it.text) },
                    label = { Text(stringResource(R.string.label_unit_price)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    isError = uiState.itemForm.unitPriceIsInvalid,
                    supportingText = {
                        if (uiState.itemForm.unitPriceIsInvalid) {
                            Text(stringResource(R.string.error_unit_price_invalid))
                        }
                    },
                    modifier = Modifier.weight(1f).testTag(NewOrderScreenTestTags.UNIT_PRICE_FIELD)
                )
            }
            Text(
                text = stringResource(R.string.label_item_total, uiState.itemForm.itemTotalPrice.formatAsCurrency()),
                style = moneyTextStyle(fontSize = MaterialTheme.typography.bodyMedium.fontSize)
            )
            Button(
                onClick = viewModel::addItem,
                enabled = uiState.itemForm.canAddItem,
                shape = PedeAiCompactButtonShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.tertiary,
                    contentColor = MaterialTheme.colorScheme.onTertiary
                ),
                modifier = Modifier.testTag(NewOrderScreenTestTags.ADD_ITEM_BUTTON)
            ) {
                Text(stringResource(R.string.action_add_item))
            }

            HorizontalDivider()

            if (uiState.addedItems.isEmpty()) {
                EmptyState(
                    icon = Icons.Outlined.AddShoppingCart,
                    title = stringResource(R.string.label_no_items),
                    subtitle = stringResource(R.string.label_no_items_hint),
                    compact = true,
                    modifier = Modifier.fillMaxWidth()
                )
            } else {
                ItemsTableHeader()
                Column(
                    modifier = Modifier.testTag(NewOrderScreenTestTags.ITEMS_LIST),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    uiState.addedItems.forEach { item -> ItemRow(item) }
                }
            }

            HorizontalDivider()
            Text(
                text = stringResource(R.string.label_total_quantity, uiState.totalQuantity),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = stringResource(R.string.label_order_total, uiState.totalPrice.formatAsCurrency()),
                style = moneyTextStyle(fontSize = 20.sp, fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(
                    onClick = onCancel,
                    shape = PedeAiButtonShape,
                    modifier = Modifier.weight(1f).testTag(NewOrderScreenTestTags.CANCEL_BUTTON)
                ) { Text(stringResource(R.string.action_cancel)) }
                Button(
                    onClick = viewModel::saveOrder,
                    enabled = uiState.canSave,
                    shape = PedeAiButtonShape,
                    modifier = Modifier.weight(1f).testTag(NewOrderScreenTestTags.SAVE_BUTTON)
                ) {
                    Text(stringResource(R.string.action_save))
                }
            }
        }
    }
}

@Composable
private fun ItemsTableHeader() {
    val labelStyle = MaterialTheme.typography.labelSmall
    val labelColor = MaterialTheme.colorScheme.onSurfaceVariant
    Row(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = stringResource(R.string.table_header_name),
            style = labelStyle,
            color = labelColor,
            modifier = Modifier.weight(2f)
        )
        Text(
            text = stringResource(R.string.table_header_quantity),
            style = labelStyle,
            color = labelColor,
            textAlign = TextAlign.End,
            modifier = Modifier.weight(0.6f)
        )
        Text(
            text = stringResource(R.string.table_header_unit_price),
            style = labelStyle,
            color = labelColor,
            textAlign = TextAlign.End,
            modifier = Modifier.weight(0.9f)
        )
        Text(
            text = stringResource(R.string.table_header_total),
            style = labelStyle,
            color = labelColor,
            textAlign = TextAlign.End,
            modifier = Modifier.weight(0.9f)
        )
    }
}

@Composable
private fun ItemRow(item: OrderItem) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text(
            text = item.productName,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(2f)
        )
        Text(
            text = "×${item.quantity}",
            textAlign = TextAlign.End,
            modifier = Modifier.weight(0.6f)
        )
        Text(
            text = item.unitPrice.formatAsDecimalInput(),
            style = moneyTextStyle(),
            textAlign = TextAlign.End,
            modifier = Modifier.weight(0.9f)
        )
        Text(
            text = item.totalPrice.formatAsDecimalInput(),
            style = moneyTextStyle(),
            textAlign = TextAlign.End,
            modifier = Modifier.weight(0.9f)
        )
    }
}
