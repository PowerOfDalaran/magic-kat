package com.example.magic_kat.ui.auth
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.magic_kat.logic.auth.AuthResult
import com.example.magic_kat.logic.services.FirebaseAuthenticationService
import com.example.magic_kat.logic.services.MockAuthenticationService
import com.example.magic_kat.logic.session.PlayerSession
import kotlinx.coroutines.launch

class AuthorizationViewModel(
) : ViewModel() {
    private val authService = FirebaseAuthenticationService()
    fun login(email: String, password: String, function: () -> Unit) {
        viewModelScope.launch {
            when (val result = authService.login(email, password)) {
                is AuthResult.Success -> {
                    PlayerSession.login(result.player)
                    function()

                }
                is AuthResult.Error ->
                    println(result.message)
            }
        }
    }

    fun register(username: String, email: String, phone: String, password: String, function: () -> Unit) {
        viewModelScope.launch {
            when (val result = authService.register(username, email, phone, password)) {
                is AuthResult.Success -> {
                    PlayerSession.login(result.player)
                    function()
                }
                is AuthResult.Error ->
                    println(result.message)
            }
        }

    }

    fun loginAsGuest(function: () -> Unit) {
        PlayerSession.loginAsGuest()
        function()
    }
}