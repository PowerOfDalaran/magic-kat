package com.example.magic_kat.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.magic_kat.R

@Composable
fun HomeScreen(
    onStartClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ){
        Image(
            painter = painterResource(id = R.drawable.placeholder1),
            contentDescription = "Application logo",
            modifier = Modifier
                .fillMaxWidth()
                .weight(9f)
        )

        Button(
            onClick = onStartClick,
            modifier = Modifier.fillMaxWidth().weight(1f)
        ){
            Text("Let's go gambling!")
        }
    }
}