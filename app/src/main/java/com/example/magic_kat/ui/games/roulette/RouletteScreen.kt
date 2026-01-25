package com.example.magic_kat.ui.games.roulette

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.magic_kat.logic.gametypes.roulette.Color
import com.example.magic_kat.logic.gametypes.roulette.RouletteBet

@Composable
fun RouletteScreen(
    viewModel: RouletteViewModel,
    onCashierClick: () -> Unit,
    onReturnClick: () -> Unit
) {
    val state by viewModel.state.collectAsState()

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // TOP BAR
            Row(modifier = Modifier.fillMaxWidth()) {
                Button(onClick = onReturnClick) { Text("Return") }
                Spacer(Modifier.weight(1f))
                Text("Roulette")
                Spacer(Modifier.weight(1f))
                Button(onClick = onCashierClick) { Text("Cashier") }
            }

            Spacer(Modifier.height(32.dp))

            // RESULT
            state.lastResult?.let {
                Text("Result: ${it.number} ${it.color}")
            }

            Spacer(Modifier.height(32.dp))

            Button(onClick = {
                viewModel.placeBet(RouletteBet.Color(Color.RED, 10f))
            }) { Text("Red 10") }

            Button(onClick = {
                viewModel.placeBet(RouletteBet.Number(7, 5f))
            }) { Text("7 for 5") }

            Button(onClick = {
                viewModel.placeBet(RouletteBet.Even(20f))
            }) { Text("Even 20") }

            Spacer(Modifier.height(16.dp))

            // SPIN BUTTON
            Button(
                enabled = state.canSpin,
                onClick = { viewModel.spin() }
            ) {
                Text("Spin")
            }
        }
    }
}