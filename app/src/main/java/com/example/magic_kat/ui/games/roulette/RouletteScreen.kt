package com.example.magic_kat.ui.games.roulette

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.magic_kat.R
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
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFF8A244B)
    ){
        Column(
            modifier = Modifier
                .background(Color(0xFF8A244B))
                .padding(16.dp)
        ){
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ){
                IconButton(onClick = onReturnClick){
                    Icon(painterResource(R.drawable.return_icon), contentDescription = "Return to the menu", tint = Color.White)
                }
                Text(
                    text = "Roulette",
                    fontSize = 36.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 2.sp,
                    color = Color.White,
                    maxLines = 2,
                    lineHeight = 44.sp
                )
            }

            Spacer(modifier = Modifier.height(36.dp))

            Card(
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFF63049)
                    ),
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(550.dp)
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
            ){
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
}