package com.example.magic_kat.ui.menu

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.magic_kat.R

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
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        modifier = Modifier
                    ){
                        Button(
                            onClick = onLogoutClick,
                            modifier = Modifier.weight(2f)
                        ){
                            Text("Log out")
                        }
                        Spacer(modifier = Modifier.weight(3f))
                        Button(
                            onClick = onSettingsClick,
                            modifier = Modifier.weight(2f)
                        ){
                            Text("Settings")
                        }
                    }
                }
            )
        },
        bottomBar = {
            BottomAppBar(

            ) {
                Row(
                    modifier = Modifier
                ){
                    Button(
                        onClick = onShopClick,
                        modifier = Modifier.weight(2f)
                    ){
                        Text("Shop")
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    Button(
                        onClick = onAccountClick,
                        modifier = Modifier.weight(2f)
                    ){
                        Text("Account")
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    Button(
                        onClick = onCashierClick,
                        modifier = Modifier.weight(2f)
                    ){
                        Text("Cashier")
                    }
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Button(
                onClick = onBlackjackClick,
            ){
                Text("Play Blackjack")
            }
            Button(
                onClick = onRouletteClick,
            ){
                Text("Play Roulette")
            }
            Button(
                onClick = onScratchClick,
            ){
                Text("Play Scratch")
            }
            Button(
                onClick = onSlotsClick,
            ){
                Text("Play Slots")
            }
            Button(
                onClick = onRoomsClicked,
            ){
                Text("Browse Rooms")
            }
        }
    }
}