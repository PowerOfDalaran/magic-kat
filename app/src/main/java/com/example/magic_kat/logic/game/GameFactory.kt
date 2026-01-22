package com.example.magic_kat.logic.game

import ScratchCardGame
import com.example.magic_kat.logic.game.IGame
import com.example.magic_kat.logic.gametypes.blackjack.BlackJackGame
import com.example.magic_kat.logic.gametypes.roulette.RouletteGame
import com.example.magic_kat.logic.gametypes.slotmachine.SlotMachineGame

object GameFactory {
    fun create(gameType: GameType): IGame =
        when(gameType){
            GameType.SCRATCHCARD -> ScratchCardGame()
            GameType.SLOT_MACHINE -> SlotMachineGame()
            GameType.ROULETTE -> RouletteGame()
            GameType.BLACKJACK -> BlackJackGame()
        }
    }