package com.example.magic_kat.ui.games.roulette

import com.example.magic_kat.logic.gametypes.roulette.Tile

data class RouletteState(
    val roomId: Int? = null,
    val lastResult: Tile? = null,
    val canBet: Boolean = true,
    val canSpin: Boolean = false,
    val message: String? = null
)