package com.example.magic_kat.logic.gametypes.blackjack

import com.example.magic_kat.logic.cards.Card
import com.example.magic_kat.logic.cards.Deck
import com.example.magic_kat.logic.domain.Player
import com.example.magic_kat.logic.game.Bet
import com.example.magic_kat.logic.game.GameType
import com.example.magic_kat.logic.game.IGame
import com.example.magic_kat.logic.game.IRoundBasedGame

class BlackJackGame: IGame, IRoundBasedGame {
    override val name: GameType = GameType.BLACKJACK
    override val minPlayers: Int = 1
    override val maxPlayers: Int = 6
    override val supportedBets: List<Float> = listOf(1.0f, 5.0f, 10.0f, 20.0f)
    override val bets: MutableMap<Player, Bet> = mutableMapOf()

    private val deck: Deck = Deck.standard52()
    private val playerHands = mutableMapOf<Player, MutableList<Card>>()
    private val dealerHand = mutableListOf<Card>()

    override fun endGame(): Map<Player, Float> {
        TODO("Not yet implemented")
    }


}