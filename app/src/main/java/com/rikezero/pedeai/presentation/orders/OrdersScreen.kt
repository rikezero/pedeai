package com.rikezero.pedeai.presentation.orders

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.outlined.ReceiptLong
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rikezero.pedeai.R
import com.rikezero.pedeai.domain.model.Order
import com.rikezero.pedeai.presentation.common.EmptyState
import com.rikezero.pedeai.presentation.common.PedeAiTopBar
import com.rikezero.pedeai.presentation.common.formatAsCurrency
import com.rikezero.pedeai.presentation.common.formatAsDecimalInput
import com.rikezero.pedeai.presentation.theme.ThemeViewModel
import com.rikezero.pedeai.presentation.theme.moneyTextStyle
import org.koin.androidx.compose.koinViewModel

object OrdersScreenTestTags {
    const val EMPTY_STATE = "orders_empty_state"
    const val NEW_SALE_BUTTON = "orders_new_sale_button"
    const val THEME_TOGGLE_BUTTON = "orders_theme_toggle_button"
    fun orderCard(orderId: Long) = "order_card_$orderId"
}

@Composable
fun OrdersScreen(
    onBack: () -> Unit,
    onNewSale: () -> Unit,
    onOrderClick: (Order) -> Unit,
    viewModel: OrdersViewModel = koinViewModel(),
    themeViewModel: ThemeViewModel = koinViewModel()
) {
    val orders by viewModel.orders.collectAsState()
    val isDarkMode by themeViewModel.isDarkMode.collectAsState()

    Scaffold(
        topBar = {
            PedeAiTopBar(
                title = stringResource(R.string.screen_title_orders),
                onBack = onBack,
                actions = {
                    IconButton(
                        onClick = onNewSale,
                        modifier = Modifier.testTag(OrdersScreenTestTags.NEW_SALE_BUTTON)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Add,
                            contentDescription = stringResource(R.string.action_new_sale)
                        )
                    }
                    IconButton(
                        onClick = themeViewModel::toggleDarkMode,
                        modifier = Modifier.testTag(OrdersScreenTestTags.THEME_TOGGLE_BUTTON)
                    ) {
                        Icon(
                            imageVector = if (isDarkMode) Icons.Filled.LightMode else Icons.Filled.DarkMode,
                            contentDescription = stringResource(R.string.action_toggle_theme)
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        if (orders.isEmpty()) {
            EmptyState(
                icon = Icons.AutoMirrored.Outlined.ReceiptLong,
                title = stringResource(R.string.label_no_orders),
                subtitle = stringResource(R.string.label_no_orders_hint),
                actionLabel = stringResource(R.string.action_new_sale),
                onAction = onNewSale,
                modifier = Modifier.fillMaxSize().padding(innerPadding)
                    .testTag(OrdersScreenTestTags.EMPTY_STATE)
            )
        } else {
            OrderCardStack(
                orders = orders,
                onOrderClick = onOrderClick,
                modifier = Modifier.fillMaxSize().padding(innerPadding).padding(horizontal = 16.dp)
            )
        }
    }
}

private val CardChevronInset = 36.dp

@Composable
internal fun OrderCard(order: Order, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag(OrdersScreenTestTags.orderCard(order.id))
    ) {
        Box {
            Column(
                modifier = Modifier.padding(
                    PaddingValues(start = 16.dp, top = 16.dp, end = CardChevronInset, bottom = 16.dp)
                ),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(order.customerName, style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = "#${order.id}",
                        style = moneyTextStyle(fontSize = 12.sp),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                HorizontalDivider()
                OrderItemsTableHeader()
                order.items.forEach { item ->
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
                HorizontalDivider()
                Text(stringResource(R.string.label_total_quantity, order.totalQuantity))
                Text(
                    stringResource(R.string.label_order_total, order.totalPrice.formatAsCurrency()),
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.align(Alignment.CenterEnd).padding(end = 14.dp)
            )
        }
    }
}

@Composable
private fun OrderItemsTableHeader() {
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
