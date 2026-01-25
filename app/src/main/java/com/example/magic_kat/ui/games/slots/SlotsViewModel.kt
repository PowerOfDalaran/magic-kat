package com.example.magic_kat.ui.games.slots

import androidx.lifecycle.ViewModel
import com.example.magic_kat.logic.domain.Player
import com.example.magic_kat.logic.game.Bet
import com.example.magic_kat.logic.gameroom.GameManager
import com.example.magic_kat.logic.gameroom.GameRoom
import com.example.magic_kat.logic.gametypes.slotmachine.SlotMachineGame
import com.example.magic_kat.logic.gametypes.slotmachine.Symbol
import com.example.magic_kat.logic.session.PlayerSession
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlin.random.Random

class SlotsViewModel : ViewModel() {
    private val player: Player =
        requireNotNull(PlayerSession.currentPlayer.value)

    private val _state = MutableStateFlow(SlotsState())
    val state: StateFlow<SlotsState> = _state

    private val room: GameRoom
    private val supportedBets = listOf(0.1f, 0.2f, 0.5f, 1f, 2f, 5f)

    init {
        val game = SlotMachineGame()
        GameManager.createRoom(game, 1)
        val roomId = GameManager.id - 1
        room = GameManager.getRoom(roomId)!!
        room.addPlayer(player)
    }

    fun setBet(amount: Float) {
        if (amount in supportedBets) {
            _state.value = _state.value.copy(
                currentBet = amount,
                canSpin = true,
                message = "Bet set to $amount"
            )
        }
    }

    fun spin() {
        if (_state.value.canSpin.not()) return

        room.placeBet(player, Bet(_state.value.currentBet))
        room.startGame()
        room.endGame()

        val game = room.game as SlotMachineGame

        // Simulate reels
        val newReels = List(3) { // 3 rows
            List(5) { // 5 columns
                Symbol.entries[Random.nextInt(Symbol.entries.size)]
            }
        }

        _state.value = _state.value.copy(
            reels = newReels,
            canSpin = true,
            message = "You won!"
        )
    }
}