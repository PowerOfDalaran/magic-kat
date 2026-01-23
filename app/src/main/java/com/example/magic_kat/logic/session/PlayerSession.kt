package com.example.magic_kat.logic.session

import com.example.magic_kat.logic.domain.Player
import com.example.magic_kat.logic.domain.PlayerType
import java.util.UUID

object PlayerSession {

    private var _currentPlayer: Player? = null
    val currentPlayer: Player
        get() = requireNotNull(_currentPlayer) { "Player not logged in" }

    fun loginAsGuest() {
        _currentPlayer = Player(
            id = Int.MAX_VALUE,
            name = "GUEST",
            balance = 100f,
            playerType = PlayerType.GUEST
        )
    }
    fun loginAsHuman(id: Int, name: String, balance: Float) {
        _currentPlayer = Player(
            id = id,
            name = name,
            balance = balance,
            playerType = PlayerType.HUMAN
        )
    }

    fun logout() {
        _currentPlayer = null
    }

    fun isGuest(): Boolean =
        _currentPlayer?.playerType == PlayerType.GUEST
}