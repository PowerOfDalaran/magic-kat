package com.example.magic_kat

import android.app.Application
import com.example.magic_kat.logic.game.GameFactory
import com.example.magic_kat.logic.game.GameType
import com.example.magic_kat.logic.gameroom.GameManager
import com.example.magic_kat.logic.gametypes.roulette.RouletteGame
import android.content.Context

class MagicKatApp: Application() {
    init {
        instance = this
    }

    companion object {
        private var instance: MagicKatApp? = null
        val context: Context
            get() = instance!!.applicationContext
    }

    override fun onCreate() {
        super.onCreate()
        AudioManager.init(this)
        initGameRooms()
    }

    private fun initGameRooms() {
        for (i in 0..30){
            GameManager.createRoom(GameFactory.create(GameType.SLOT_MACHINE), playerLimit = 1)
            GameManager.createRoom(GameFactory.create(GameType.ROULETTE), playerLimit = i%8)
            GameManager.createRoom(GameFactory.create(GameType.SCRATCHCARD), playerLimit = 1)
        }
    }
}