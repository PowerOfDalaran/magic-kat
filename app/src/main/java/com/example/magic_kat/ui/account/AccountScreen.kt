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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AccountScreen(
    onReturnClick: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxSize()
                           .padding(16.dp),
    ){
        Column(
            modifier = Modifier.fillMaxWidth()
        ){
            Row(
                modifier = Modifier.fillMaxWidth().weight(1f)
            ){
                Button(
                    onClick = onReturnClick,
                    modifier = Modifier.weight(2f)
                ){
                    Text("Return")
                }
                Spacer(modifier = Modifier.weight(4f))
            }
            Row(
                modifier = Modifier.fillMaxWidth().weight(2f)
            ){
                Text(
                    text = "Profile picture",
                    modifier = Modifier.weight(3f)
                )
                Spacer(modifier = Modifier.weight(1f))
                Column(
                    modifier = Modifier.weight(5f)
                ){
                    Text("Username")
                    Text("E-mail address")
                    Text("Phone number")
                }
            }
            Box(
                modifier = Modifier.fillMaxWidth().weight(2f)
            ){

            }
            Box(
                modifier = Modifier.fillMaxWidth().weight(2f)
            ){

            }
        }
    }
}