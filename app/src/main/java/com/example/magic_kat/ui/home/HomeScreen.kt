package com.example.magic_kat.ui.home

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.magic_kat.AudioManager
import com.example.magic_kat.ui.theme.Gold
import com.example.magic_kat.ui.theme.DarkGold
import com.example.magic_kat.ui.theme.LightGold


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
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun HomeScreen(
    onStartClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF8A244B))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {


        Spacer(modifier = Modifier.weight(1f))


        Card(
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFF63049)
            ),
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier
                .fillMaxWidth()
                .weight(3f)
                .shadow(
                    elevation = 12.dp,
                    shape = RoundedCornerShape(24.dp),
                    ambientColor = Color(0x66D4AF37),
                    spotColor = Color(0x99FFD700)
                )
                .border(
                    3.dp,
                    Color(0xFFFFD700),
                    RoundedCornerShape(24.dp)
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Welcome to the",
                    fontSize = 22.sp,
                    color = Color.White
                )


                Text(
                    text = "MAGIC KAT",
                    fontSize = 48.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 2.sp,
                    color = Color.White,
                    style = TextStyle(
                        brush = Brush.linearGradient(
                            colors = listOf(
                                LightGold,
                                Gold,
                                DarkGold
                            )
                        ),
                        shadow = Shadow(
                            color = DarkGold.copy(alpha=0.6f),
                            offset = Offset(0f, 4f),
                            blurRadius = 8f
                        )
                    )
                )
            }
        }


        Spacer(modifier = Modifier.weight(1f))


        Card(
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFF63049)
            ),
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier
                .fillMaxWidth()
                .weight(2f)
                .shadow(
                    elevation = 12.dp,
                    shape = RoundedCornerShape(24.dp),
                    ambientColor = Color(0x66D4AF37),
                    spotColor = Color(0x99FFD700)
                )
                .border(
                    3.dp,
                    Color(0xFFFFD700),
                    RoundedCornerShape(24.dp)
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceEvenly
            ) {
                Text(
                    text = "Are you ready?",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.White
                )


                PressableOutlineButton(
                    textContent = "Let's go gambling!",
                    textColorIdle = Color.White,
                    textColorPressed = Color(0xFFF63049),
                    borderColor = Color.White,
                    onClick = {
                        AudioManager.playClick()
                        onStartClick()
                    },
                    modifier = Modifier
                        .fillMaxWidth(0.8f)
                        .height(70.dp)
                )
            }
        }


        Spacer(modifier = Modifier.weight(1f))
    }
}