package com.example.magic_kat.ui.settings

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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SettingsScreen(
    onReturnClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
    ){
        Column(

        ){
            Row(
                modifier = Modifier.fillMaxWidth()
                    .weight(2f)
            ){
                Button(
                    onClick = onReturnClick,
                    modifier = Modifier.weight(1f)
                ){
                    Text("Return")
                }
                Box(
                    modifier = Modifier.weight(2f),
                    contentAlignment = Alignment.Center
                ){
                    Text("Settings")
                }
                Spacer(modifier = Modifier.weight(1f))
            }
            Row(
                modifier = Modifier.fillMaxWidth()
                    .weight(1f)
            ){
                Text(
                    modifier = Modifier.weight(1f),
                    text = "Setting 1"
                )
                Spacer(modifier = Modifier.weight(2f))
                Button(
                    modifier = Modifier.weight(1f),
                    onClick = {}
                ){
                    Text("Option")
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth()
                    .weight(1f)
            ){
                Text(
                    modifier = Modifier.weight(1f),
                    text = "Setting 2"
                )
                Spacer(modifier = Modifier.weight(2f))
                Button(
                    modifier = Modifier.weight(1f),
                    onClick = {}
                ){
                    Text("Option")
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth()
                    .weight(1f)
            ){
                Text(
                    modifier = Modifier.weight(1f),
                    text = "Setting 3"
                )
                Spacer(modifier = Modifier.weight(2f))
                Button(
                    modifier = Modifier.weight(1f),
                    onClick = {}
                ){
                    Text("Option")
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth()
                    .weight(1f)
            ){
                Text(
                    modifier = Modifier.weight(1f),
                    text = "Setting 4"
                )
                Spacer(modifier = Modifier.weight(2f))
                Button(
                    modifier = Modifier.weight(1f),
                    onClick = {}
                ){
                    Text("Option")
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth()
                    .weight(1f)
            ){
                Text(
                    modifier = Modifier.weight(1f),
                    text = "Setting 5"
                )
                Spacer(modifier = Modifier.weight(2f))
                Button(
                    modifier = Modifier.weight(1f),
                    onClick = {}
                ){
                    Text("Option")
                }
            }
        }
    }
}