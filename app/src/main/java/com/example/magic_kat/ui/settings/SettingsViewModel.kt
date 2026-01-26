package com.example.magic_kat.ui.settings

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.magic_kat.AudioManager

class SettingsViewModel : ViewModel() {

    var masterVolume by mutableStateOf(AudioManager.getMasterVolume())
        private set

    var musicVolume by mutableStateOf(AudioManager.getMusicVolume())
        private set

    var sfxVolume by mutableStateOf(AudioManager.getSfxVolume())
        private set

    fun onMasterVolumeChange(v: Float) {
        masterVolume = v / 100f
        AudioManager.setMasterVolume(masterVolume)
    }

    fun onMusicVolumeChange(v: Float) {
        musicVolume = v / 100f
        AudioManager.setMusicVolume(musicVolume)
    }

    fun onSfxVolumeChange(v: Float) {
        sfxVolume = v / 100f
        AudioManager.setSfxVolume(sfxVolume)
    }
}


