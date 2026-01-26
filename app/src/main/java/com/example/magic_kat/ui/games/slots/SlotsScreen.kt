package com.example.magic_kat.ui.games.slots

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.magic_kat.AudioManager
import com.example.magic_kat.R
import com.example.magic_kat.ui.theme.DarkGold
import com.example.magic_kat.ui.theme.Gold
import com.example.magic_kat.ui.theme.LightGold

@Composable
fun dataDialog(
    title: String,
    content: String,
    show: Boolean,
    onDismiss: () -> Unit
){
    if(show){
        AlertDialog(
            containerColor = Color(0xFF8A244B),
            onDismissRequest = onDismiss,
            title = {
                Text(
                    title,
                    color = Color(0xFFD4AF37),
                    fontWeight = FontWeight.ExtraBold
                )
            },
            text = {
                Text(
                    content,
                    color = Color.White
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    AudioManager.playClick()
                    onDismiss()
                }){
                    Text(
                        "Okey dokey",
                        color = Color(0xFFD4AF37),
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        )
    }
}



@Composable
fun SlotsScreen(
    viewModel: SlotsViewModel,
    onCashierClick: () -> Unit,
    onReturnClick: () -> Unit
) {
    val state by viewModel.state.collectAsState()

    var showDialog by remember { mutableStateOf(false) }
    var dialogTitle by remember { mutableStateOf("") }
    var dialogContent by remember { mutableStateOf("") }

    state.message?.let {
        showDialog = true
        dialogTitle = "Slot Machine"
        dialogContent = it
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFF8A244B)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            // --- DIALOG ---
            if (showDialog) {
                dataDialog(
                    title = dialogTitle,
                    content = dialogContent,
                    show = showDialog,
                    onDismiss = {
                        showDialog = false
                    }
                )
            }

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
                        painterResource(R.drawable.return_icon),
                        contentDescription = "Return",
                        tint = Color.White
                    )
                }

                Text(
                    text = "Slot Machine",
                    fontSize = 36.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 2.sp,
                    color = Color.White
                )
            }

            Spacer(Modifier.height(24.dp))

            // --- PANEL ---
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
                Column(modifier = Modifier.padding(16.dp)) {

                    // --- REELS ---
                    Column(
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        state.reels.forEach { row ->
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                row.forEach { symbol ->
                                    Card(
                                        modifier = Modifier
                                            .weight(1f)
                                            .aspectRatio(1f),
                                        shape = RoundedCornerShape(12.dp),
                                        colors = CardDefaults.cardColors(
                                            containerColor = Color(0xFF8A244B)
                                        ),
                                        border = BorderStroke(2.dp, Color.Yellow)
                                    ) {
                                        Box(
                                            modifier = Modifier.fillMaxSize(),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(
                                                painter = painterResource(id = symbol.iconRes),
                                                contentDescription = symbol.name,
                                                tint = Color.White,
                                                modifier = Modifier.size(48.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    Spacer(Modifier.height(24.dp))

                    // --- BETS ---
                    Text(
                        text = "Select bet:",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    @OptIn(ExperimentalMaterial3Api::class)
                    run {
                        var expanded by remember { mutableStateOf(false) }
                        val availableBets = listOf(0.1f, 0.5f, 1f, 2f, 5f)

                        ExposedDropdownMenuBox(
                            expanded = expanded,
                            onExpandedChange = { expanded = !expanded }
                        ) {

                            OutlinedTextField(
                                value = state.currentBet.toString(),
                                onValueChange = {},
                                readOnly = true,
                                textStyle = TextStyle(
                                    color = Color.White,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold
                                ),
                                trailingIcon = {
                                    ExposedDropdownMenuDefaults.TrailingIcon(expanded)
                                },
                                modifier = Modifier
                                    .menuAnchor()
                                    .fillMaxWidth()
                                    .background(Color(0xFF8A244B), RoundedCornerShape(12.dp)),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedTextColor = Color.White,
                                    unfocusedTextColor = Color.White,
                                    focusedBorderColor = Color(0xFFD4AF37),
                                    unfocusedBorderColor = Color(0xFFD4AF37),
                                    focusedContainerColor = Color(0xFF8A244B),
                                    unfocusedContainerColor = Color(0xFF8A244B)
                                )
                            )

                            ExposedDropdownMenu(
                                expanded = expanded,
                                onDismissRequest = { expanded = false },
                                modifier = Modifier.background(Color(0xFF8A244B))
                            ) {
                                availableBets.forEach { bet ->
                                    DropdownMenuItem(
                                        text = {
                                            Text(
                                                text = bet.toString(),
                                                color = Color.White,
                                                fontWeight = FontWeight.Bold
                                            )
                                        },
                                        onClick = {
                                            AudioManager.playClick()
                                            viewModel.setBet(bet)
                                            expanded = false
                                        }
                                    )
                                }
                            }
                        }
                    }

                    Spacer(Modifier.height(24.dp))

                    // --- SPIN ---
                    Button(
                        onClick = {
                            AudioManager.playResult()
                            viewModel.spin()
                        },
                        enabled = state.canSpin,
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "SPIN",
                            color = Color.Black,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
            }
        }
    }
}
