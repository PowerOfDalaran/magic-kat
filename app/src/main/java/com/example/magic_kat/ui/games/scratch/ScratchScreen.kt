package com.example.magic_kat.ui.games.scratch

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.magic_kat.AudioManager
import com.example.magic_kat.logic.gametypes.scratchcard.Field
import com.example.magic_kat.logic.gametypes.scratchcard.Symbol
import com.example.magic_kat.R


@Composable
fun ScratchScreen(
    viewModel: ScratchViewModel,
    onCashierClick: () -> Unit,
    onReturnClick: () -> Unit
) {
    val state by viewModel.state.collectAsState()
    var showDialog by remember { mutableStateOf(false) }
    var dialogTitle by remember { mutableStateOf("") }
    var dialogContent by remember { mutableStateOf("") }

    state.message?.let {
        showDialog = true
        dialogTitle = "Scratch Card"
        dialogContent = it
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFF8A244B)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {


            // --- HEADER ---
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                IconButton(onClick = {
                    AudioManager.playClick()
                    onReturnClick()
                }) {
                    Icon(
                        painterResource(id = R.drawable.return_icon),
                        contentDescription = "Return",
                        tint = Color.White
                    )
                }

                Text(
                    text = "Scratch Card",
                    fontSize = 36.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 2.sp,
                    color = Color.White
                )

                IconButton(onClick = {
                    AudioManager.playClick()
                    onCashierClick()
                }) {
                    Icon(
                        painterResource(id = R.drawable.wallet_icon),
                        contentDescription = "Cashier",
                        tint = Color.White
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            // --- SCRATCH CARD PANEL ---
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(
                        elevation = 12.dp,
                        shape = RoundedCornerShape(24.dp),
                        ambientColor = Color(0x66FFD700),
                        spotColor = Color(0x99FFD700)
                    )
                    .border(3.dp, Color(0xFFFFD700), RoundedCornerShape(24.dp)),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF63049))
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(16.dp)
                ) {
                    val fields = state.fields
                    for (row in 0..2) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            for (col in 0..2) {
                                val index = row * 3 + col
                                val field = fields.getOrNull(index) ?: Field(Symbol.UNKNOWN, false)
                                Card(
                                    modifier = Modifier
                                        .weight(1f)
                                        .aspectRatio(1f),
                                    shape = RoundedCornerShape(12.dp),
                                    border = BorderStroke(2.dp, Color.Yellow),
                                    colors = CardDefaults.cardColors(containerColor = Color(0xFF8A244B))
                                ) {
                                    Box(
                                        modifier = Modifier.fillMaxSize(),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Button(
                                            onClick = {
                                                AudioManager.playClick()
                                                viewModel.scratch(index)
                                            },
                                            enabled = !field.isScratched,
                                            modifier = Modifier.fillMaxSize(),
                                            colors = ButtonDefaults.buttonColors(
                                                containerColor = if(field.isScratched) Color(0xFF8A244B) else Color(0xFFD4AF37)
                                            ),
                                            shape = RoundedCornerShape(12.dp)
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
                                                    color = Color.White,
                                                    style = MaterialTheme.typography.titleMedium
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(24.dp))

            // --- BET SELECTION ---
            Text(
                text = "Select bet:",
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(16.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                state.supportedBets.forEach { bet ->
                    Button(
                        onClick = {
                            AudioManager.playClick()
                            viewModel.placeBet(bet)
                        },
                        enabled = state.canBet,
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White)
                    ) {
                        Text(
                            text = bet.toString(),
                            color = Color.Black,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(Modifier.height(24.dp))

            // --- REVEAL BUTTON ---
            Button(
                onClick = {
                    AudioManager.playResult()
                    viewModel.revealAll()
                },
                enabled = state.canScratch,
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Reveal / Finish",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.Black
                )
            }

            Spacer(Modifier.height(16.dp))

            // --- MESSAGE & REWARD ---
            state.message?.let { msg ->
                Text(
                    text = msg,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
            }

            state.reward?.let { r ->
                Text(
                    text = "Reward: $r",
                    color = Color.Yellow,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
            }
        }
    }
}
