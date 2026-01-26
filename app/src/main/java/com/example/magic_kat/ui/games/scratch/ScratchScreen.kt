package com.example.magic_kat.ui.games.scratch

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.magic_kat.AudioManager
import com.example.magic_kat.logic.gametypes.scratchcard.Field
import com.example.magic_kat.logic.gametypes.scratchcard.Symbol

@Composable
fun ScratchScreen(
    viewModel: ScratchViewModel,
    onCashierClick: () -> Unit,
    onReturnClick: () -> Unit
) {
    val state by viewModel.state.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(onClick = {
                AudioManager.playClick()
                onReturnClick()
            }) { Text("Return") }
            Text("Scratch Card", style = MaterialTheme.typography.headlineLarge)
            Button(onClick = {
                AudioManager.playClick()
                onCashierClick()
            }) { Text("Cashier") }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 3x3 Scratch Card Grid
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(400.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                verticalArrangement = Arrangement.SpaceEvenly,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxSize().padding(16.dp)
            ) {
                val fields = state.fields
                for (row in 0..2) {
                    Row(
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        for (col in 0..2) {
                            val index = row * 3 + col
                            val field = fields.getOrNull(index) ?: Field(Symbol.UNKNOWN, false)
                            Button(
                                onClick = {
                                    AudioManager.playClick()
                                    viewModel.scratch(index)
                                },
                                enabled = !field.isScratched,
                                modifier = Modifier.size(80.dp)
                            ) {
                                if (field.isScratched) {
                                    Icon(
                                        painter = painterResource(id = field.symbol.iconRes),
                                        contentDescription = field.symbol.name,
                                        modifier = Modifier.size(40.dp),
                                        tint = Color.Unspecified
                                    )
                                } else {
                                    Text(
                                        text = "?",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = Color.White
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Bet buttons
        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier.fillMaxWidth()
        ) {
            state.supportedBets.forEach { bet ->
                Button(
                    onClick = {
                        AudioManager.playClick()
                        viewModel.placeBet(bet)
                    },
                    enabled = state.canBet
                ) {
                    Text("Bet $bet")
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                AudioManager.playResult()
                viewModel.revealAll()
            },
            enabled = state.canScratch,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Reveal / Finish")
        }

        Spacer(modifier = Modifier.height(16.dp))

        state.message?.let { msg ->
            Text("Message: $msg")
        }

        state.reward?.let { r ->
            Text("Reward: $r")
        }
    }
}
