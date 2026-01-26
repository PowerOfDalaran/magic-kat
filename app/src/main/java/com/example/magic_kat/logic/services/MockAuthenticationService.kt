package com.example.magic_kat.logic.services

import com.example.magic_kat.logic.auth.AuthResult
import com.example.magic_kat.logic.domain.Player
import com.example.magic_kat.logic.domain.PlayerType
import kotlinx.coroutines.tasks.await
import kotlin.uuid.Uuid.Companion.random

class MockAuthenticationService : IAuthenticationService {

    override suspend fun login(
        login: String,
        password: String
    ): AuthResult {

        val player = Player(
            id = (1..1_000_000).random().toString(),
            name = login,
            email = "example@gmail.com",
            phone = "123 456 789",
            initialBalance = 100f,
            playerType = PlayerType.HUMAN
        )

        return AuthResult.Success(player)
    }

    override suspend fun loginAsGuest(): Player =
        Player(
            id = "-1",
            name = "GUEST",
            email = "example@gmail.com",
            phone = "123 456 789",
            initialBalance = 100f,
            playerType = PlayerType.GUEST
        )
    override suspend fun register(
        username: String,
        email: String,
        phone: String,
        password: String
    ): AuthResult {
            return AuthResult.Success(
                Player(
                    id = (1..1000000).random().toString(),
                    name = username,
                    initialBalance = 100f,
                    playerType = PlayerType.HUMAN
                )
            )

    }

    override suspend fun logout() {
    }
}