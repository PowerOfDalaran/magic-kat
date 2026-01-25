package com.example.magic_kat.ui.games.scratch

import com.example.magic_kat.logic.gametypes.scratchcard.Field


data class ScratchState(
    val fields: List<com.example.magic_kat.logic.gametypes.scratchcard.Field> = emptyList(),
    val canBet: Boolean = true,
    val canScratch: Boolean = false,
    val message: String? = null,
    val reward: Float? = null,
    val supportedBets: List<Float> = listOf(1f, 5f, 10f, 20f)
)