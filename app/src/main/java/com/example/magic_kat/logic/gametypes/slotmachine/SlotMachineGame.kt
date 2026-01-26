package com.example.magic_kat.logic.gametypes.slotmachine

import com.example.magic_kat.logic.domain.Player
import com.example.magic_kat.logic.game.Bet
import com.example.magic_kat.logic.game.GameType
import com.example.magic_kat.logic.game.IGame

class SlotMachineGame: IGame {
    override val name: GameType = GameType.SCRATCHCARD
    override val minPlayers: Int = 1
    override val maxPlayers: Int = 1
    override val supportedBets: List<Float> = listOf(0.1f, 0.2f, 0.5f, 1f, 2f, 5f, 10f)
    override val bets: MutableMap<Player, Bet> = mutableMapOf()
    var lastWin: MutableMap<Player, Float> = mutableMapOf()
    lateinit var slotMachine: SlotMachine

    override fun startGame() {
        slotMachine = SlotMachine.standard5x3HorizontalLines()
    }

    override fun endGame(): Map<Player, Float> {
        slotMachine.spin()

        val multiplier = slotMachine.calculateMultiplier()
        val (player, bet) = bets.entries.first()
        val payout = (multiplier * bet.amount).toFloat()

        bets.clear()
        lastWin = mapOf(player to payout) as MutableMap<Player, Float>
        return mapOf(player to payout)
    }

    override fun placeBet(player: Player, bet: Bet){
        player.subtractBalance(bet.amount)
        bets[player] = bet
    }

}