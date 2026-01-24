package com.example.magic_kat.ui.auth
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.magic_kat.logic.auth.AuthResult
import com.example.magic_kat.logic.services.IAuthenticationService
import com.example.magic_kat.logic.services.MockAuthenticationService
import com.example.magic_kat.logic.session.PlayerSession
import kotlinx.coroutines.launch

class AuthorizationViewModel : ViewModel() {

    private val authService = MockAuthenticationService()

    fun login(login: String, password: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            when (val result = authService.login(login, password)) {
                is AuthResult.Success -> {
                    PlayerSession.login(result.player)
                    onSuccess()
                }
                is AuthResult.Error -> {
                    println(result.message)
                }
            }
        }
    }

    fun loginAsGuest(onSuccess: () -> Unit) {
        viewModelScope.launch {
            val guest = authService.loginAsGuest()
            PlayerSession.login(guest)
            onSuccess()
        }
    }
}