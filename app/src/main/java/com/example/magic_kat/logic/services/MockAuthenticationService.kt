package com.example.magic_kat.logic.services

import com.example.magic_kat.logic.auth.AuthResult
import com.example.magic_kat.logic.domain.Player
import com.example.magic_kat.logic.domain.PlayerType

class MockAuthenticationService : IAuthenticationService {

    override suspend fun login(
        login: String,
        password: String
    ): AuthResult {

        val player = Player(
            id = (1..1_000_000).random(),
            name = login,
            balance = 100f,
            playerType = PlayerType.HUMAN
        )

        return AuthResult.Success(player)
    }

    override suspend fun loginAsGuest(): Player =
        Player(
            id = -1,
            name = "GUEST",
            balance = 100f,
            playerType = PlayerType.GUEST
        )

    override suspend fun logout() {
    }
}