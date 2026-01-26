package com.example.magic_kat.ui.settings

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.lifecycle.viewmodel.compose.viewModel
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
fun SettingCard(
    title: String,
    subtitle: String? = null,
    content: @Composable () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF8A244B)
        ),
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(2.dp, Color(0xFFD4AF37))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = title,
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            subtitle?.let {
                Text(
                    text = it,
                    color = Color.White.copy(alpha = 0.7f),
                    fontSize = 14.sp
                )
            }

            Spacer(Modifier.height(8.dp))

            content()
        }
    }
}

@Composable
fun SliderSettingRow(
    title: String,
    value: Float,
    onValueChange: (Float) -> Unit
) {
    SettingCard(
        title = title,
        subtitle = "Current value: ${value.toInt()}"
    ) {
        Slider(
            value = value,
            onValueChange = onValueChange,
            valueRange = 0f..100f,
            colors = SliderDefaults.colors(
                thumbColor = Color(0xFFD4AF37),
                activeTrackColor = Color(0xFFD4AF37),
                inactiveTrackColor = Color.White.copy(alpha = 0.3f)
            )
        )
    }
}

@Composable
fun TextSettingRow(
    title: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String = ""
) {
    SettingCard(
        title = title
    ) {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = {
                Text(placeholder, color = Color.White.copy(alpha = 0.5f))
            },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFFD4AF37),
                unfocusedBorderColor = Color.White.copy(alpha = 0.3f),
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                cursorColor = Color(0xFFD4AF37)
            )
        )
    }
}

@Composable
fun CheckboxSettingRow(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    SettingCard(
        title = title
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = if (checked) "Enabled" else "Disabled",
                color = Color.White.copy(alpha = 0.8f)
            )

            Checkbox(
                checked = checked,
                onCheckedChange = onCheckedChange,
                colors = CheckboxDefaults.colors(
                    checkedColor = Color(0xFFD4AF37),
                    uncheckedColor = Color.White,
                    checkmarkColor = Color(0xFF8A244B)
                )
            )
        }
    }
}

@Composable
fun SettingsScreen(
    onReturnClick: () -> Unit,
    viewModel: SettingsViewModel = viewModel()
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFF8A244B)
    ) {
        Column(
            modifier = Modifier
                .background(Color(0xFF8A244B))
                .padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                IconButton(onClick = {
                    AudioManager.playClick()
                    onReturnClick()
                }) {
                    Icon(
                        painterResource(R.drawable.return_icon),
                        contentDescription = "Return to the menu",
                        tint = Color.White
                    )
                }

                Text(
                    text = "Settings",
                    fontSize = 36.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 2.sp,
                    color = Color.White
                )
            }

            Spacer(Modifier.height(24.dp))

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {

                item {
                    SliderSettingRow(
                        title = "Master volume",
                        value = viewModel.masterVolume * 100,
                        onValueChange = viewModel::onMasterVolumeChange
                    )
                }

                item {
                    SliderSettingRow(
                        title = "Music volume",
                        value = viewModel.musicVolume * 100,
                        onValueChange = viewModel::onMusicVolumeChange
                    )
                }

                item {
                    SliderSettingRow(
                        title = "Sound effects volume",
                        value = viewModel.sfxVolume * 100,
                        onValueChange = {
                            viewModel.onSfxVolumeChange(it)
                            AudioManager.playClick() // feedback
                        }
                    )
                }
            }
        }
    }
}
