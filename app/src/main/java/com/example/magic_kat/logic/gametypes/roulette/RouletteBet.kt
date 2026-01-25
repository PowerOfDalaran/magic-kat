package com.example.magic_kat.logic.gametypes.roulette

import com.example.magic_kat.logic.game.Bet

sealed class RouletteBet(amount: Float) : Bet(amount) {

    data class Number(val number: Int, val betAmount: Float) : RouletteBet(betAmount)
    data class Color(val rouletteColor: com.example.magic_kat.logic.gametypes.roulette.RouletteColor, val betAmount: Float) : RouletteBet(betAmount)
    data class Even(val betAmount: Float) : RouletteBet(betAmount)
    data class Odd(val betAmount: Float) : RouletteBet(betAmount)
}