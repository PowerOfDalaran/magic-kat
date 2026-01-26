package com.example.magic_kat.ui.games.roulette

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.magic_kat.AudioManager
import com.example.magic_kat.R
import com.example.magic_kat.logic.gametypes.roulette.RouletteBet
import com.example.magic_kat.logic.gametypes.roulette.RouletteColor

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
fun PressableOutlineButton(
    textContent: String,
    textColorIdle: Color,
    textColorPressed: Color,
    borderColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()


    val textColor by animateColorAsState(
        targetValue = if (isPressed) textColorPressed else textColorIdle,
        label = "textColor"
    )


    Button(
        onClick = onClick,
        interactionSource = interactionSource,
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent
        ),
        modifier = modifier
            .border(
                width = if (isPressed) 2.dp else 1.dp,
                color = borderColor,
                shape = RoundedCornerShape(16.dp)
            )
            .padding(horizontal = 8.dp)
    ) {
        Text(
            text = textContent,
            color = textColor,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp,
            textAlign = TextAlign.Center,
            maxLines = 1,
            softWrap = false,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun RouletteScreen(
    viewModel: RouletteViewModel,
    onCashierClick: () -> Unit,
    onReturnClick: () -> Unit
) {
    val state by viewModel.state.collectAsState()

    var showDataDialog by remember { mutableStateOf(false) }
    var dialogTitle by remember { mutableStateOf("Title") }
    var dialogContent by remember { mutableStateOf("Content") }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFF8A244B)
    ){
        Column(
            modifier = Modifier
                .background(Color(0xFF8A244B))
                .padding(16.dp)
        ){
            // --- DIALOG ---
            if (showDataDialog) {
                dataDialog(
                    title = dialogTitle,
                    content = dialogContent,
                    show = showDataDialog,
                    onDismiss = { showDataDialog = false }
                )
            }

            // --- HEADER ---
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ){
                IconButton(onClick = {
                    AudioManager.playClick()
                    onReturnClick()
                }){
                    Icon(
                        painterResource(R.drawable.return_icon),
                        contentDescription = "Return",
                        tint = Color.White
                    )
                }

                Text(
                    text = "Roulette",
                    fontSize = 36.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 2.sp,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // --- PANEL ---
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp)
                    .shadow(
                        elevation = 12.dp,
                        shape = RoundedCornerShape(24.dp),
                        ambientColor = Color(0x66D4AF37),
                        spotColor = Color(0x99FFD700)
                    )
                    .border(3.dp, Color(0xFFFFD700), RoundedCornerShape(24.dp)),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF63049))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {

                    Text(
                        text = "Place your bets",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // --- BET ON NUMBER ---
                    Text("Bet on a number (1-36):", color = Color.White)
                    var numberInput by remember { mutableStateOf("") }
                    var selectedAmount by remember { mutableStateOf(1.0f) }
                    val availableAmounts = listOf(1f, 5f, 10f, 20f)

                    Column(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            // Wpisanie liczby
                            OutlinedTextField(
                                value = numberInput,
                                onValueChange = { numberInput = it },
                                textStyle = TextStyle(color = Color.White),
                                placeholder = { Text("Number", color = Color.White.copy(alpha = 0.5f)) },
                                singleLine = true,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(56.dp)
                                    .background(Color(0xFF8A244B), RoundedCornerShape(12.dp))
                            )

                            Spacer(Modifier.width(8.dp))

                            PressableOutlineButton(
                                textContent = "Place bet",
                                textColorIdle = Color.White,
                                textColorPressed = Color.White,
                                borderColor = Color.White,
                                onClick = {
                                    AudioManager.playClick()
                                    val num = numberInput.toIntOrNull()
                                    if (num != null && num in 1..36) {
                                        viewModel.placeBet(RouletteBet.Number(num, selectedAmount))
                                        numberInput = ""
                                    } else {
                                        showDataDialog = true
                                        dialogTitle = "Invalid Bet"
                                        dialogContent = "Number must be 1-36."
                                    }
                                }
                            )
                        }

                        Spacer(Modifier.height(8.dp))

                        Text("Select bet amount:", color = Color.White)
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            availableAmounts.forEach { amount ->
                                val isSelected = amount == selectedAmount
                                Button(
                                    onClick = {
                                        AudioManager.playClick()
                                        selectedAmount = amount
                                    },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = if (isSelected) Color.Yellow else Color(0xFF8A244B),
                                        contentColor = if (isSelected) Color.Black else Color.White
                                    ),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text("${amount.toInt()}")
                                }
                            }
                        }
                    }


                    Spacer(modifier = Modifier.height(16.dp))

                    Text("Bet on color:", color = Color.White)
                    Row {
                        PressableOutlineButton(
                            textContent = "Red 10",
                            textColorIdle = Color.White,
                            textColorPressed = Color.White,
                            borderColor = Color.White,
                            onClick = {
                                AudioManager.playClick()
                                viewModel.placeBet(RouletteBet.Color(RouletteColor.RED, 10f))
                            }
                        )
                        Spacer(Modifier.width(8.dp))
                        PressableOutlineButton(
                            textContent = "Black 10",
                            textColorIdle = Color.White,
                            textColorPressed = Color.White,
                            borderColor = Color.White,
                            onClick = {
                                AudioManager.playClick()
                                viewModel.placeBet(RouletteBet.Color(RouletteColor.BLACK, 10f))
                            }
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text("Bet Even/Odd:", color = Color.White)
                    Row {
                        PressableOutlineButton(
                            textContent = "Even 20",
                            textColorIdle = Color.White,
                            textColorPressed = Color.White,
                            borderColor = Color.White,
                            onClick = {
                                AudioManager.playClick()
                                viewModel.placeBet(RouletteBet.Even(20f))
                            }
                        )
                        Spacer(Modifier.width(8.dp))
                        PressableOutlineButton(
                            textContent = "Odd 20",
                            textColorIdle = Color.White,
                            textColorPressed = Color(0xFFF63049),
                            borderColor = Color.White,
                            onClick = {
                                AudioManager.playClick()
                                viewModel.placeBet(RouletteBet.Odd(20f))
                            }
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Text("Current Bets:", color = Color.White, fontWeight = FontWeight.Bold)
                    FlowRow(
                        modifier = Modifier.padding(vertical = 8.dp)
                    ) {
                        state.currentBets.forEach { bet ->
                            Card(
                                colors = CardDefaults.cardColors(containerColor = Color(0xFF8A244B)),
                                shape = RoundedCornerShape(16.dp),
                                border = BorderStroke(1.dp, Color.Yellow),
                                modifier = Modifier.padding(2.dp)
                            ) {
                                Text(
                                    text = when(bet) {
                                        is RouletteBet.Number -> "${bet.number} for ${bet.amount}"
                                        is RouletteBet.Color -> "${bet.rouletteColor} for ${bet.amount}"
                                        is RouletteBet.Even -> "Even for ${bet.amount}"
                                        is RouletteBet.Odd -> "Odd for ${bet.amount}"
                                    },
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    Button(
                        onClick = {
                            AudioManager.playResult()
                            val result = viewModel.spin()
                            result?.let {
                                showDataDialog = true
                                dialogTitle = "And the ball lands on..."
                                dialogContent = "${it.number} ${it.rouletteColor}"
                            }
                        },
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                        enabled = state.canSpin,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Spin",
                            color = Color.Black,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}
