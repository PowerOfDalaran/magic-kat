package com.example.magic_kat.ui.menu

import android.R.attr.contentDescription
import androidx.annotation.DrawableRes
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.magic_kat.AudioManager
import com.example.magic_kat.R

@Composable
fun CasinoPanel(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    val gold = Color(0xFFD4AF37)


    Box(
        modifier = modifier
            .padding(16.dp)
            .border(
                width = 2.dp,
                color = gold,
                shape = RoundedCornerShape(20.dp)
            )
            .background(
                color = Color(0xFF8A244B),
                shape = RoundedCornerShape(20.dp)
            )
            .padding(24.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            content = content,
            verticalArrangement = Arrangement.spacedBy(15.dp)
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
fun GameCard(
    @DrawableRes iconRes: Int,
    gameName: String,
    onPlayClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(100.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF8A244B)),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(2.dp, Color(0xFFD4AF37))
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Icon(
                painter = painterResource(id = iconRes),
                contentDescription = gameName,
                tint = Color.White,
                modifier = Modifier.size(64.dp)
            )


            Text(
                text = gameName,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.weight(1f).padding(start = 16.dp)
            )


            PressableOutlineButton(
                textContent = "Play",
                textColorIdle = Color.White,
                textColorPressed = Color(0xFFF63049),
                borderColor = Color.White,
                onClick = onPlayClick,
                modifier = Modifier
                    .width(100.dp)
                    .height(50.dp)
            )
        }
    }
}

@Composable
fun NotImplementedDialog(
    show: Boolean,
    onDismiss: () -> Unit
){
    if(show){
        AlertDialog(
            containerColor = Color(0xFF8A244B),
            onDismissRequest = onDismiss,
            title = {
                Text(
                    "Coming soon",
                    color = Color(0xFFD4AF37),
                    fontWeight = FontWeight.ExtraBold
                )
            },
            text = {
                Text(
                    "This page is not implemented yet.",
                    color = Color.White
                )
            },
            confirmButton = {
                TextButton(onClick = onDismiss){
                    Text(
                        "Can't wait!",
                        color = Color(0xFFD4AF37),
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuScreen(
    onShopClick: () -> Unit,
    onCashierClick: () -> Unit,
    onSettingsClick: () -> Unit,
    onBlackjackClick: () -> Unit,
    onRouletteClick: () -> Unit,
    onScratchClick: () -> Unit,
    onSlotsClick: () -> Unit,
    onRoomsClicked: () -> Unit,
    onAccountClick: () -> Unit,
    onLogoutClick: () -> Unit
) {
    var showNotImplementedDialog by remember { mutableStateOf(false) }

    NotImplementedDialog(
        show = showNotImplementedDialog,
        onDismiss = { showNotImplementedDialog = false}
    )

    Scaffold(
        containerColor = Color(0xFF8A244B),
        topBar = {
            Box {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(Color(0xFF8A244B)),
                    modifier = Modifier.height(120.dp),
                    title = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ){
                            IconButton(onClick = {
                                AudioManager.playClick()
                                onLogoutClick()
                            }) {
                                Icon(painterResource(R.drawable.return_icon), contentDescription = "Log out", tint = Color.White)
                            }


                            Text(
                                text = "MAGIC KAT",
                                fontSize = 36.sp,
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 2.sp,
                                color = Color.White,
                                modifier = Modifier.weight(1f),
                                textAlign = TextAlign.Center
                            )


                            IconButton(onClick = {
                                AudioManager.playClick()
                                onSettingsClick()
                            }) {
                                Icon(painterResource(R.drawable.settings_icon), contentDescription = "Settings", tint = Color.White)
                            }
                        }
                    }
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp)
                        .align(Alignment.BottomCenter)
                        .background(Color(0xFFD4AF37))
                )
            }
        },
        bottomBar = {
            Box {
                BottomAppBar(
                    containerColor = Color(0xFF8A244B),
                    modifier = Modifier.height(120.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ){
                        IconButton(onClick = {
                            AudioManager.playClick()
                            showNotImplementedDialog = true
                        }) {
                            Icon(painterResource(R.drawable.shop_icon), contentDescription = "Shop", tint = Color.White)
                        }
                        IconButton(onClick = {
                            AudioManager.playClick()
                            onAccountClick()
                        }) {
                            Icon(painterResource(R.drawable.user_icon), contentDescription = "Account", tint = Color.White)
                        }
                        IconButton(onClick = {
                            AudioManager.playClick()
                            onCashierClick()
                        }) {
                            Icon(painterResource(R.drawable.wallet_icon), contentDescription = "Cashier", tint = Color.White)
                        }
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp)
                        .align(Alignment.TopCenter)
                        .background(Color(0xFFD4AF37))
                )
            }
        }
    ) { innerPadding ->
        CasinoPanel(
            modifier = Modifier
                .fillMaxWidth()
                .padding(innerPadding)
        ){
            GameCard(
                R.drawable.cards_icon,
                gameName = "Blackjack",
                onPlayClick = {
                    AudioManager.playClick()
                    showNotImplementedDialog = true
                    //onBlackjackClick()
                }
            )

            GameCard(
                R.drawable.roulette_icon,
                gameName = "Roulette",
                onPlayClick = {
                    AudioManager.playClick()
                    onRouletteClick()
                }
            )

            GameCard(
                R.drawable.square_icon,
                gameName = "Scratch cards",
                onPlayClick = {
                    AudioManager.playClick()
                    showNotImplementedDialog = true
                    //onScratchClick()
                }
            )

            GameCard(
                R.drawable.slots_icon,
                gameName = "Slot machine",
                onPlayClick = {
                    AudioManager.playClick()
                    onSlotsClick()
                }
            )
        }
    }
}