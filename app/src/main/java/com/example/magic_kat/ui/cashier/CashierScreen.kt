package com.example.magic_kat.ui.cashier

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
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
fun ShopTile(
    tokenAmount: Float,
    priceText: String,
    onBuyClick: () -> Unit,
    modifier: Modifier = Modifier
){
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(90.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF8A244B)),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(2.dp, Color(0xFFD4AF37))
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = tokenAmount.toString(),
                        fontSize = 28.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )
                    Spacer(Modifier.width(8.dp))
                    Icon(
                        painter = painterResource(R.drawable.chip_icon),
                        contentDescription = "Token",
                        tint = Color(0xFFD4AF37),
                        modifier = Modifier.size(24.dp)
                    )
                }


                Text(
                    text = "for $priceText",
                    fontSize = 14.sp,
                    color = Color.White.copy(alpha = 0.8f)
                )
            }

            PressableOutlineButton(
                textContent = "Buy now!",
                textColorIdle = Color.White,
                textColorPressed = Color(0xFFF63049),
                borderColor = Color.White,
                onClick = {
                    AudioManager.playClick()
                    onBuyClick()
                },
                modifier = Modifier
                    .height(44.dp)
                    .width(135.dp)
            )
        }
    }
}

@Composable
fun CashierScreen(
    viewModel: CashierViewModel = CashierViewModel(),
    onReturnClick: () -> Unit
) {
    val player by viewModel.player.collectAsState(initial = null)

    Surface(
        modifier = Modifier.fillMaxSize(),
            color = Color(0xFF8A244B)
    ){
        Column(
            Modifier
                .background(Color(0xFF8A244B))
                .padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ){
                IconButton(onClick = {
                    AudioManager.playClick()
                    onReturnClick()
                }){
                    Icon(painterResource(R.drawable.return_icon), contentDescription = "Return to the menu", tint = Color.White)
                }
                Text(
                    text = "Your wallet",
                    fontSize = 36.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 2.sp,
                    color = Color.White,
                    maxLines = 2,
                    lineHeight = 44.sp
                )
            }

            Spacer(Modifier.height(24.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ){
                if (player != null){
                    Text(
                        text = player!!.balance.toString(),
                        fontSize = 48.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White,
                    )
                }
                else{
                    Text(
                        text = "-",
                        fontSize = 48.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White,
                    )
                }

                Spacer(Modifier.width(8.dp))
                Icon(painterResource(
                    R.drawable.chip_icon),
                    contentDescription = "Token icon",
                    tint = Color(0xFFD4AF37),
                    modifier = Modifier.size(36.dp)
                )
            }

            Spacer(Modifier.height(24.dp))

            CasinoPanel(
                content = {
                    ShopTile(
                        tokenAmount = 0.01f,
                        priceText = "0,01 zł (Real)",
                        onBuyClick = {viewModel.addRealFunds(0.01f)}
                    )
                    Spacer(Modifier.height(16.dp))
                    ShopTile(
                        tokenAmount = 50f,
                        priceText = "50 zł (Test)",
                        onBuyClick = {viewModel.addTestFunds(50f)}
                    )
                    Spacer(Modifier.height(16.dp))
                    ShopTile(
                        tokenAmount = 100f,
                        priceText = "100 zł (Test)",
                        onBuyClick = {viewModel.addTestFunds(100f)}
                    )
                }
            )
        }
    }
}