package com.example.magic_kat.ui.games.roulette

import androidx.lifecycle.ViewModel
import com.example.magic_kat.logic.domain.Player
import com.example.magic_kat.logic.gameroom.GameManager
import com.example.magic_kat.logic.gameroom.GameRoom
import com.example.magic_kat.logic.gametypes.roulette.RouletteBet
import com.example.magic_kat.logic.gametypes.roulette.RouletteGame
import com.example.magic_kat.logic.gametypes.roulette.Tile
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
            currentBets = _state.value.currentBets + bet,
            canBet = true,
            canSpin = true,
            message = "Bet placed: $bet"
        )
    }

    fun spin(): Tile? {
        room.startGame()
        room.startRound()
        room.endRound()
        room.endGame()

        val game = room.game as RouletteGame
        val result = game.getLastResult()

        _state.value = _state.value.copy(
            lastResult = game.getLastResult(),
            currentBets = emptyList(),
            canBet = true,
            canSpin = false,
            message = "Round finished"
        )

        return result
    }

    override fun onCleared() {
        GameManager.closeRoom(roomId)
    }
}
