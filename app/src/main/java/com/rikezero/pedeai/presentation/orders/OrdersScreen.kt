package com.rikezero.pedeai.presentation.orders

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.rikezero.pedeai.R
import com.rikezero.pedeai.domain.model.Order
import com.rikezero.pedeai.presentation.common.formatAsCurrency
import org.koin.androidx.compose.koinViewModel

@Composable
fun OrdersScreen(
    viewModel: OrdersViewModel = koinViewModel()
) {
    val orders by viewModel.orders.collectAsState()

    Scaffold { innerPadding ->
        if (orders.isEmpty()) {
            Column(modifier = Modifier.fillMaxSize().padding(innerPadding).padding(16.dp)) {
                Text(stringResource(R.string.label_no_orders))
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(innerPadding).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(orders) { order -> OrderCard(order) }
            }
        }
    }
}

@Composable
private fun OrderCard(order: Order) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(stringResource(R.string.label_order_header, order.id, order.customerName))
            HorizontalDivider()
            order.items.forEach { item ->
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(item.productName, modifier = Modifier.weight(2f))
                    Text("x${item.quantity}", modifier = Modifier.weight(1f))
                    Text(item.unitPrice.formatAsCurrency(), modifier = Modifier.weight(1f))
                    Text(item.totalPrice.formatAsCurrency(), modifier = Modifier.weight(1f))
                }
            }
            HorizontalDivider()
            Text(stringResource(R.string.label_total_quantity, order.totalQuantity))
            Text(stringResource(R.string.label_order_total, order.totalPrice.formatAsCurrency()))
        }
    }
}
