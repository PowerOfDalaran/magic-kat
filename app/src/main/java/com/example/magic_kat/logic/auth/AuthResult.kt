package com.example.magic_kat.logic.auth

import com.example.magic_kat.logic.domain.Player

sealed class AuthResult {

    data class Success(val player: Player) : AuthResult()

    data class Error(val message: String) : AuthResult()
}