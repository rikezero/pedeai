package com.rikezero.pedeai.presentation.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.rikezero.pedeai.R
import com.rikezero.pedeai.presentation.common.formatAsCurrency
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeScreen(
    onNewSale: () -> Unit,
    onViewOrders: () -> Unit,
    viewModel: HomeViewModel = koinViewModel()
) {
    val totalSales by viewModel.totalSales.collectAsState()

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Button(onClick = onNewSale) {
                Text(text = stringResource(R.string.action_new_sale))
            }
            OutlinedButton(onClick = onViewOrders) {
                Text(text = stringResource(R.string.action_view_orders))
            }
            Text(text = stringResource(R.string.label_total_sales, totalSales.formatAsCurrency()))
        }
    }
}
