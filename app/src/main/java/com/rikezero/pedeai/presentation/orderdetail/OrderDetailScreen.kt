package com.rikezero.pedeai.presentation.orderdetail

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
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
import org.koin.core.parameter.parametersOf

object OrderDetailScreenTestTags {
    const val RECEIPT_CARD = "order_detail_receipt_card"
    const val NOT_FOUND = "order_detail_not_found"
    const val TOTAL_VALUE = "order_detail_total_value"
}

@Composable
fun OrderDetailScreen(
    orderId: Long,
    onBack: () -> Unit,
    viewModel: OrderDetailViewModel = koinViewModel { parametersOf(orderId) },
    themeViewModel: ThemeViewModel = koinViewModel()
) {
    val order by viewModel.order.collectAsState()
    val isDarkMode by themeViewModel.isDarkMode.collectAsState()

    Scaffold(
        topBar = {
            PedeAiTopBar(
                title = stringResource(R.string.screen_title_order_detail, orderId),
                onBack = onBack,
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
        val currentOrder = order
        if (currentOrder == null) {
            EmptyState(
                icon = Icons.Outlined.SearchOff,
                title = stringResource(R.string.label_order_not_found),
                subtitle = stringResource(R.string.label_order_not_found_hint),
                actionLabel = stringResource(R.string.action_navigate_back),
                onAction = onBack,
                modifier = Modifier.fillMaxSize().padding(innerPadding)
                    .testTag(OrderDetailScreenTestTags.NOT_FOUND)
            )
        } else {
            ReceiptCard(
                order = currentOrder,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(innerPadding)
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState())
            )
        }
    }
}

@Composable
private fun ReceiptCard(order: Order, modifier: Modifier = Modifier) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        modifier = modifier.testTag(OrderDetailScreenTestTags.RECEIPT_CARD)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = stringResource(R.string.label_customer),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Text(order.customerName, style = MaterialTheme.typography.headlineSmall)
                Text(
                    text = "#${order.id}",
                    style = moneyTextStyle(fontSize = 14.sp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            DashedDivider(modifier = Modifier.padding(vertical = 14.dp))

            Text(
                text = stringResource(R.string.label_receipt_items),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(8.dp))
            order.items.forEach { item ->
                Column(modifier = Modifier.padding(vertical = 5.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = item.productName,
                            style = MaterialTheme.typography.bodyLarge,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            text = item.totalPrice.formatAsDecimalInput(),
                            style = moneyTextStyle(),
                            textAlign = TextAlign.End
                        )
                    }
                    Text(
                        text = stringResource(
                            R.string.label_receipt_item_breakdown,
                            item.quantity,
                            item.unitPrice.formatAsDecimalInput()
                        ),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            DashedDivider(modifier = Modifier.padding(vertical = 14.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(
                    text = stringResource(R.string.label_total_quantity, order.totalQuantity),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Text(
                    text = stringResource(R.string.label_receipt_total),
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = order.totalPrice.formatAsCurrency(),
                    style = moneyTextStyle(fontSize = 26.sp, fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.testTag(OrderDetailScreenTestTags.TOTAL_VALUE)
                )
            }
        }
    }
}

@Composable
private fun DashedDivider(modifier: Modifier = Modifier, color: Color = MaterialTheme.colorScheme.outline) {
    Canvas(modifier = modifier.fillMaxWidth().height(1.dp)) {
        drawLine(
            color = color,
            start = Offset(0f, center.y),
            end = Offset(size.width, center.y),
            strokeWidth = size.height,
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 10f))
        )
    }
}
