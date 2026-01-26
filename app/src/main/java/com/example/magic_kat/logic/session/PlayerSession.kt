package com.example.magic_kat.logic.session

import android.widget.Toast
import com.example.magic_kat.logic.domain.Player
import com.example.magic_kat.logic.domain.PlayerType
import com.example.magic_kat.logic.domain.UserAccount
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID
import com.example.magic_kat.logic.session.FirestoreSession
import kotlinx.coroutines.flow.StateFlow

object PlayerSession {

    private val _currentPlayer = MutableStateFlow<Player?>(null)
    val currentPlayer: StateFlow<Player?> = _currentPlayer.asStateFlow()

    fun login(player: Player) {
        _currentPlayer.value = player
    }

    fun loginAsGuest() {
        _currentPlayer.value = Player(
            id = "GUEST",
            name = "T. T. Darby",
            email = "ttdarby@gmail.com",
            initialBalance = 100000f,
            playerType = PlayerType.GUEST
        )
    }

    fun logout() {
        _currentPlayer.value = null
    }

    fun requirePlayer(): Player =
        requireNotNull(_currentPlayer.value) { "Player not logged in" }

    fun isGuest(): Boolean =
        _currentPlayer.value?.playerType == PlayerType.GUEST
}