package com.example.magic_kat.ui.account

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
@Composable
fun AccountScreen(
    viewModel: AccountViewModel = AccountViewModel(),
    onReturnClick: () -> Unit
) {
    val player by viewModel.player.collectAsState(initial = null)

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {

            // TOP BAR
            Row(
                modifier = Modifier.fillMaxWidth().weight(1f),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = onReturnClick,
                    modifier = Modifier.weight(2f)
                ) {
                    Text("Return")
                }
                Spacer(modifier = Modifier.weight(4f))
            }

            // PROFILE SECTION
            Row(
                modifier = Modifier.fillMaxWidth().weight(2f),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "👤",
                    modifier = Modifier.weight(3f)
                )

                Spacer(modifier = Modifier.weight(1f))

                Column(modifier = Modifier.weight(5f)) {
                    if (player != null) {
                        Text("Username: ${player!!.name}")
                        Text("Balance: ${player!!.balance}")
                        Text("Type: ${player!!.playerType}")
                    } else {
                        Text("Not logged in")
                    }
                }
            }

            Spacer(modifier = Modifier.weight(4f))
        }
    }
}