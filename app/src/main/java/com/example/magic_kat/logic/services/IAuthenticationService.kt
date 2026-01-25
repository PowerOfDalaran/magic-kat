package com.example.magic_kat.logic.services

import com.example.magic_kat.logic.auth.AuthResult
import com.example.magic_kat.logic.domain.Player

interface IAuthenticationService {

    suspend fun login(
        login: String,
        password: String
    ): AuthResult

    suspend fun loginAsGuest(): Player

    suspend fun logout()

    suspend fun register(username: String,email: String,phone: String,password: String): AuthResult
}