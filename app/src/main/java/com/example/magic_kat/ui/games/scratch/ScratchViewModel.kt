package com.example.magic_kat.ui.games.scratch

import ScratchCardGame
import androidx.lifecycle.ViewModel
import com.example.magic_kat.logic.domain.Player
import com.example.magic_kat.logic.game.Bet
import com.example.magic_kat.logic.gameroom.GameManager
import com.example.magic_kat.logic.gameroom.GameRoom
import com.example.magic_kat.logic.session.PlayerSession
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow


class ScratchViewModel : ViewModel() {

    private val player: Player =
        requireNotNull(PlayerSession.currentPlayer.value) {
            "Player must be logged in before entering ScratchCard"
        }

    private val _state = MutableStateFlow(ScratchState())
    val state: StateFlow<ScratchState> = _state

    private val roomId: Int
    private val room: GameRoom
    private val game: ScratchCardGame

    init {
        game = ScratchCardGame()
        GameManager.createRoom(game, playerLimit = 1)
        roomId = GameManager.id - 1
        room = GameManager.getRoom(roomId)!!

        room.addPlayer(player)
    }

    fun placeBet(amount: Float) {
        if (!_state.value.canBet) return

        room.placeBet(player, Bet(amount))
        room.startGame()

        _state.value = _state.value.copy(
            fields = game.getFields(),
            canBet = false,
            canScratch = true,
            message = "Scratch to reveal symbols",
            reward = null
        )
    }

    fun scratch(index: Int) {
        if (!_state.value.canScratch) return

        game.scratchField(index)

        val updatedFields = game.getFields()
        val allScratched = updatedFields.all { it.isScratched }

        _state.value = _state.value.copy(fields = updatedFields)

        if (allScratched) {
            finishGame()
        }
    }

    fun revealAll() {
        game.revealAllFields()
        _state.value = _state.value.copy(
            fields = game.getFields()
        )
        finishGame()
    }

    private fun finishGame() {
        if (!room.isActive) return
        room.endGame()
        val win = game.lastWin[player]

        if (win != null) {
            _state.value = _state.value.copy(
                canBet = true,
                canScratch = false,
                reward = win,
                message = if (win > 0f) "You won $win!" else "No win"
            )
        }
    }

    override fun onCleared() {
        GameManager.closeRoom(roomId)
    }
}