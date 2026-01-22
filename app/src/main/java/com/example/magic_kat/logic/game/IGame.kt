package com.example.magic_kat.logic.game

import com.example.magic_kat.logic.domain.Player
import com.example.magic_kat.logic.game.Bet
import com.example.magic_kat.logic.game.GameType

interface IGame {
    val name: GameType
    val minPlayers: Int
    val maxPlayers: Int
    val supportedBets: List<Float>
    val bets: MutableMap<Player, Bet>

    fun startGame(){}
    fun resolveBets(){}
    fun endGame(): Map<Player, Float>
    fun placeBet(player: Player, bet: Bet){}
}