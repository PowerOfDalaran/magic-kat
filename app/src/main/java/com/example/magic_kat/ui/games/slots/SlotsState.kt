package com.example.magic_kat.ui.games.slots

import com.example.magic_kat.logic.gametypes.slotmachine.Symbol

data class SlotsState(
    val reels: List<List<Symbol>> = List(3) { List(5) { Symbol.CHERRY } },
    val currentBet: Float = 0.1f,
    val canSpin: Boolean = false,
    val message: String? = null
)