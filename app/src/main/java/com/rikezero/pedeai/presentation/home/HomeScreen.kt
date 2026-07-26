package com.rikezero.pedeai.presentation.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rikezero.pedeai.R
import com.rikezero.pedeai.presentation.common.PedeAiTopBar
import com.rikezero.pedeai.presentation.common.formatAsCurrency
import com.rikezero.pedeai.presentation.theme.PedeAiButtonShape
import com.rikezero.pedeai.presentation.theme.ThemeViewModel
import com.rikezero.pedeai.presentation.theme.moneyTextStyle
import org.koin.androidx.compose.koinViewModel

object HomeScreenTestTags {
    const val NEW_SALE_BUTTON = "home_new_sale_button"
    const val VIEW_ORDERS_BUTTON = "home_view_orders_button"
    const val TOTAL_SALES_VALUE = "home_total_sales_value"
    const val ORDER_COUNT_LABEL = "home_order_count_label"
}

@Composable
fun HomeScreen(
    onNewSale: () -> Unit,
    onViewOrders: () -> Unit,
    viewModel: HomeViewModel = koinViewModel(),
    themeViewModel: ThemeViewModel = koinViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val isDarkMode by themeViewModel.isDarkMode.collectAsState()

    Scaffold(
        topBar = {
            PedeAiTopBar(
                title = stringResource(R.string.screen_title_home),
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
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = onNewSale,
                shape = PedeAiButtonShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.tertiary,
                    contentColor = MaterialTheme.colorScheme.onTertiary
                ),
                modifier = Modifier.fillMaxWidth().testTag(HomeScreenTestTags.NEW_SALE_BUTTON)
            ) {
                Text(text = "＋ " + stringResource(R.string.action_new_sale))
            }
            OutlinedButton(
                onClick = onViewOrders,
                shape = PedeAiButtonShape,
                modifier = Modifier.fillMaxWidth().testTag(HomeScreenTestTags.VIEW_ORDERS_BUTTON)
            ) {
                Text(text = stringResource(R.string.action_view_orders))
            }

            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                modifier = Modifier.fillMaxWidth().padding(top = 4.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Text(
                            text = stringResource(R.string.label_total_sales_caption),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = stringResource(R.string.label_order_count, uiState.orderCount),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.testTag(HomeScreenTestTags.ORDER_COUNT_LABEL)
                        )
                    }
                    Text(
                        text = uiState.totalSales.formatAsCurrency(),
                        style = moneyTextStyle(fontSize = 32.sp, fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(top = 8.dp).testTag(HomeScreenTestTags.TOTAL_SALES_VALUE)
                    )
                }
            }
        }
    }
}
