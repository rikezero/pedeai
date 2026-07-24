package com.rikezero.pedeai.presentation.neworder

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.rikezero.pedeai.R
import com.rikezero.pedeai.domain.model.OrderItem
import com.rikezero.pedeai.presentation.common.formatAsCurrency
import org.koin.androidx.compose.koinViewModel

@Composable
fun NewOrderScreen(
    onOrderSaved: () -> Unit,
    onCancel: () -> Unit,
    viewModel: NewOrderViewModel = koinViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState.orderSaved) {
        if (uiState.orderSaved) onOrderSaved()
    }

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = uiState.customerName,
                onValueChange = viewModel::onCustomerNameChange,
                label = { Text(stringResource(R.string.label_customer)) },
                modifier = Modifier.fillMaxWidth()
            )

            HorizontalDivider()
            Text(stringResource(R.string.label_product))

            OutlinedTextField(
                value = uiState.itemForm.productName,
                onValueChange = viewModel::onProductNameChange,
                label = { Text(stringResource(R.string.label_product_name)) },
                modifier = Modifier.fillMaxWidth()
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = uiState.itemForm.quantity,
                    onValueChange = viewModel::onQuantityChange,
                    label = { Text(stringResource(R.string.label_quantity)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f)
                )
                OutlinedTextField(
                    value = uiState.itemForm.unitPrice,
                    onValueChange = viewModel::onUnitPriceChange,
                    label = { Text(stringResource(R.string.label_unit_price)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.weight(1f)
                )
            }
            Text(stringResource(R.string.label_item_total, uiState.itemForm.itemTotalPrice.formatAsCurrency()))
            Button(
                onClick = viewModel::addItem,
                enabled = uiState.itemForm.canAddItem
            ) {
                Text(stringResource(R.string.action_add_item))
            }

            HorizontalDivider()

            if (uiState.addedItems.isEmpty()) {
                Text(stringResource(R.string.label_no_items))
            } else {
                ItemsTableHeader()
                LazyColumn(modifier = Modifier.weight(1f, fill = false)) {
                    items(uiState.addedItems) { item -> ItemRow(item) }
                }
            }

            HorizontalDivider()
            Text(stringResource(R.string.label_total_quantity, uiState.totalQuantity))
            Text(stringResource(R.string.label_order_total, uiState.totalPrice.formatAsCurrency()))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = onCancel) { Text(stringResource(R.string.action_cancel)) }
                Button(onClick = viewModel::saveOrder, enabled = uiState.canSave) {
                    Text(stringResource(R.string.action_save))
                }
            }
        }
    }
}

@Composable
private fun ItemsTableHeader() {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(stringResource(R.string.table_header_name), modifier = Modifier.weight(2f))
        Text(stringResource(R.string.table_header_quantity), modifier = Modifier.weight(1f))
        Text(stringResource(R.string.table_header_unit_price), modifier = Modifier.weight(1f))
        Text(stringResource(R.string.table_header_total), modifier = Modifier.weight(1f))
    }
}

@Composable
private fun ItemRow(item: OrderItem) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(item.productName, modifier = Modifier.weight(2f))
        Text(item.quantity.toString(), modifier = Modifier.weight(1f))
        Text(item.unitPrice.formatAsCurrency(), modifier = Modifier.weight(1f))
        Text(item.totalPrice.formatAsCurrency(), modifier = Modifier.weight(1f))
    }
}
