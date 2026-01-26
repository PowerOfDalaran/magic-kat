package com.example.magic_kat

import android.content.Context
import android.media.MediaPlayer
import android.media.SoundPool

object AudioManager {

    private var musicPlayer: MediaPlayer? = null
    private lateinit var soundPool: SoundPool

    // --- VOLUMES ---
    private var masterVolume = 1f
    private var musicVolume = 0.5f
    private var sfxVolume = 0.7f

    fun getMasterVolume(): Float = masterVolume
    fun getMusicVolume(): Float = musicVolume
    fun getSfxVolume(): Float = sfxVolume


    fun init(context: Context) {
        soundPool = SoundPool.Builder()
            .setMaxStreams(5)
            .build()

        soundPool.load(context, R.raw.button_click_sound, 1)
        soundPool.load(context, R.raw.game_result_sound, 1)
    }

    // ---------- MASTER ----------
    fun setMasterVolume(volume: Float) {
        masterVolume = volume
        applyMusicVolume()
    }

    // ---------- MUSIC ----------
    fun playMusic(context: Context, resId: Int) {
        if (musicPlayer == null) {
            musicPlayer = MediaPlayer.create(context, resId).apply {
                isLooping = true
                applyMusicVolume()
                start()
            }
        }
    }

    fun stopMusic() {
        musicPlayer?.release()
        musicPlayer = null
    }

    fun setMusicVolume(volume: Float) {
        musicVolume = volume
        applyMusicVolume()
    }

    private fun applyMusicVolume() {
        val v = masterVolume * musicVolume
        musicPlayer?.setVolume(v, v)
    }

    // ---------- SFX ----------
    fun playClick() {
        val v = masterVolume * sfxVolume
        soundPool.play(R.raw.button_click_sound, v, v, 1, 0, 1f)
    }

    fun playResult() {
        val v = masterVolume * sfxVolume
        soundPool.play(R.raw.game_result_sound, v, v, 1, 0, 1f)
    }

    fun setSfxVolume(volume: Float) {
        sfxVolume = volume
    }
}

