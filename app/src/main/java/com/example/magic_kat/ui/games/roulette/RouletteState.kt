package com.example.magic_kat.ui.games.roulette

import com.example.magic_kat.logic.gametypes.roulette.RouletteBet
import com.example.magic_kat.logic.gametypes.roulette.Tile

data class RouletteState(
    val canBet: Boolean = true,
    val canSpin: Boolean = false,
    val lastResult: Tile? = null,
    val message: String? = null,
    val currentBets: List<RouletteBet> = emptyList()
)