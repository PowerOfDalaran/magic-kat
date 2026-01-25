package com.example.magic_kat.logic.gametypes.roulette

import com.example.magic_kat.logic.domain.Player
import com.example.magic_kat.logic.game.Bet
import com.example.magic_kat.logic.game.GameType
import com.example.magic_kat.logic.game.IGame
import com.example.magic_kat.logic.game.IRoundBasedGame

class RouletteGame : IGame, IRoundBasedGame {

    override val name = GameType.ROULETTE
    override val minPlayers = 1
    override val maxPlayers = 1
    override val supportedBets = listOf(1f, 5f, 10f, 20f)
    override val bets = mutableMapOf<Player, Bet>()

    private lateinit var roulette: Roulette
    private var lastResult: Tile? = null

    override fun startGame() {
        roulette = Roulette.standardEuropean()
    }

    override fun startRound() {
        lastResult = roulette.spin()
    }

    override fun endRound() {
        // nic – rozliczamy w endGame
    }

    override fun endGame(): Map<Player, Float> {
        val result = lastResult ?: return emptyMap()
        val payouts = mutableMapOf<Player, Float>()

        val (player, bet) = bets.entries.first()

        val multiplier = when (bet) {
            is RouletteBet.Number ->
                if (bet.number == result.number) 35f else 0f

            is RouletteBet.Color ->
                if (bet.rouletteColor == result.rouletteColor) 2f else 0f

            is RouletteBet.Even ->
                if (result.number != 0 && result.number % 2 == 0) 2f else 0f

            is RouletteBet.Odd ->
                if (result.number % 2 == 1) 2f else 0f

            else -> 0f
        }

        if (multiplier > 0f) {
            payouts[player] = bet.amount * multiplier
        }

        bets.clear()
        return payouts
    }

    override fun placeBet(player: Player, bet: Bet) {
        bets[player] = bet
    }

    fun getLastResult(): Tile? = lastResult
}
