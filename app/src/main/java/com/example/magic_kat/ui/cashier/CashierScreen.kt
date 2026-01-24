package com.example.magic_kat.ui.cashier

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CashierScreen(
    viewModel: CashierViewModel = CashierViewModel(),
    onReturnClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Column {

            // TOP BAR
            Row(modifier = Modifier.weight(2f)) {
                Button(
                    onClick = onReturnClick,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Return")
                }
                Box(
                    modifier = Modifier.weight(2f),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Cashier")
                }
                Spacer(modifier = Modifier.weight(1f))
            }

            Box(
                modifier = Modifier.fillMaxWidth().weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Button(onClick = { viewModel.addRealFunds(0.01f) }) {
                    Text("Add 0.01 zł (Real Payment)")
                }
            }

            Box(
                modifier = Modifier.fillMaxWidth().weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Button(onClick = { viewModel.addTestFunds(10f) }) {
                    Text("Add 10 zł (Test Payment)")
                }
            }
            Box(
                modifier = Modifier.fillMaxWidth().weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Button(onClick = { viewModel.addTestFunds(20f) }) {
                    Text("Add 20 zł (Test Payment)")
                }
            }
            Box(
                modifier = Modifier.fillMaxWidth().weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Button(onClick = { viewModel.addTestFunds(50f) }) {
                    Text("Add 50 zł (Test Payment)")
                }
            }
        }
    }
}