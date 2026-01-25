package com.example.magic_kat.logic.session

import com.example.magic_kat.logic.domain.Player
import com.example.magic_kat.logic.domain.PlayerType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID

object PlayerSession {
    private val _currentPlayer = MutableStateFlow<Player?>(null)
    val currentPlayer = _currentPlayer.asStateFlow()

    fun login(player: Player) {
        _currentPlayer.value = player
    }

    fun logout() {
        _currentPlayer.value = null
    }
}