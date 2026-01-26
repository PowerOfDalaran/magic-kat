package com.example.magic_kat.ui.account

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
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
fun AccountScreen(
    viewModel: AccountViewModel = AccountViewModel(),
    onReturnClick: () -> Unit
) {
    val player by viewModel.player.collectAsState(initial = null)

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
                IconButton(onClick = {
                    AudioManager.playClick()
                    onReturnClick()
                }){
                    Icon(painterResource(R.drawable.return_icon), contentDescription = "Return to the menu", tint = Color.White)
                }
                Text(
                    text = "Your profile",
                    fontSize = 36.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 2.sp,
                    color = Color.White,
                    maxLines = 2,
                    lineHeight = 44.sp
                )
            }

            Spacer(Modifier.height(24.dp))

            CasinoPanel(
                content = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.user_icon),
                            contentDescription = "User profile picture",
                            tint = Color.White,
                            modifier = Modifier.size(80.dp)
                        )


                        Spacer(modifier = Modifier.width(20.dp))


                        Column(
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            if (player != null) {
                                Text(
                                    text = "Username: ${player!!.name}",
                                    color = Color.White,
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    letterSpacing = 1.sp
                                )

                                Text(
                                    text = "Email: ${player!!.email}",
                                    color = Color.White.copy(alpha = 0.85f),
                                    fontSize = 14.sp
                                )

                                Text(
                                    text = "Phone: ${player!!.phone}",
                                    color = Color.White.copy(alpha = 0.7f),
                                    fontSize = 13.sp
                                )

                                Text(
                                    text = "Type: ${player!!.playerType}",
                                    color = Color.White.copy(alpha = 0.7f),
                                    fontSize = 13.sp
                                )
                            }
                            else{
                                Text(
                                    text = "Not logged in",
                                    color = Color.White.copy(alpha = 0.7f),
                                    fontSize = 13.sp
                                )
                            }
                        }
                    }
                }
            )

            Spacer(Modifier.height(32.dp))

            CasinoPanel(
                content = {},
                modifier = Modifier
                    .height(250.dp)
                    .fillMaxWidth()
            )

            Spacer(Modifier.height(18.dp))

            CasinoPanel(
                content = {},
                modifier = Modifier
                    .height(250.dp)
                    .fillMaxWidth()
            )
        }
    }
}