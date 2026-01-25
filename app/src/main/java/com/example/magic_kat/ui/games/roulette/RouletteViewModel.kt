package com.example.magic_kat.ui.games.roulette

import androidx.lifecycle.ViewModel
import com.example.magic_kat.logic.domain.Player
import com.example.magic_kat.logic.gameroom.GameManager
import com.example.magic_kat.logic.gameroom.GameRoom
import com.example.magic_kat.logic.gametypes.roulette.RouletteBet
import com.example.magic_kat.logic.gametypes.roulette.RouletteGame
import com.example.magic_kat.logic.session.PlayerSession
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class RouletteViewModel(
) : ViewModel() {
    private val player: Player =
        requireNotNull(PlayerSession.currentPlayer.value) {
            "Player must be logged in before entering Roulette"
        }
    private val _state = MutableStateFlow(RouletteState())
    val state: StateFlow<RouletteState> = _state

    private val roomId: Int
    private val room: GameRoom

    init {
        val game = RouletteGame()
        GameManager.createRoom(game, playerLimit = 1)
        roomId = GameManager.id - 1
        room = GameManager.getRoom(roomId)!!

        room.addPlayer(player)

        _state.value = RouletteState(
            canBet = true,
            canSpin = false
        )
    }

    fun placeBet(bet: RouletteBet) {
        room.placeBet(player, bet)

        _state.value = _state.value.copy(
            canBet = false,
            canSpin = true,
            message = "Bet placed"
        )
    }

    fun spin() {
        room.startGame()
        room.startRound()
        room.endRound()
        room.endGame()

        val game = room.game as RouletteGame

        _state.value = _state.value.copy(
            lastResult = game.getLastResult(),
            canBet = true,
            canSpin = false
        )
    }

    override fun onCleared() {
        GameManager.closeRoom(roomId)
    }
}
