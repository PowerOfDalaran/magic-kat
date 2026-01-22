package com.example.magic_kat.ui.games.roulette

import androidx.lifecycle.ViewModel
import com.example.magic_kat.logic.domain.Player
import com.example.magic_kat.logic.gameroom.GameManager
import com.example.magic_kat.logic.gametypes.roulette.RouletteBet
import com.example.magic_kat.logic.gametypes.roulette.RouletteGame
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class RouletteViewModel(
    private val player: Player
) : ViewModel() {

    private val _state = MutableStateFlow(RouletteState())
    val state: StateFlow<RouletteState> = _state

    private val roomId: Int
    private val room get() = GameManager.getRoom(roomId)!!

    init {
        val game = RouletteGame()
        GameManager.createRoom(game, playerLimit = 1)
        roomId = GameManager.id - 1

        room.addPlayer(player)

        _state.value = RouletteState(
            roomId = roomId,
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

        val game = room.game as RouletteGame
        val result = game.run {
            startRound()
            val tile = this@run.endGame()
            game
        }

        _state.value = _state.value.copy(
            canSpin = false,
            canBet = true,
            lastResult = game.lastResult
        )
        room.endRound()
        room.endGame()
    }

    override fun onCleared() {
        GameManager.closeRoom(roomId)
    }
}