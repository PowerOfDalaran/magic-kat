package com.example.magic_kat.ui.auth
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.magic_kat.logic.auth.AuthResult
import com.example.magic_kat.logic.services.IAuthenticationService
import com.example.magic_kat.logic.services.MockAuthenticationService
import com.example.magic_kat.logic.session.PlayerSession
import kotlinx.coroutines.launch

class AuthorizationViewModel: ViewModel() {
    fun loginAsGuest() {
        PlayerSession.loginAsGuest()
    }
    fun loginAsHuman(username: String, password: String, onResult: (Boolean) -> Unit) {
        PlayerSession.loginAsHuman(username, password, onResult)
        //PlayerSession.loginAsHuman((1..1000000).random(), "TestHuman", 100f)
    }

    fun registerUser(username: String, phoneNumber: String, email: String, password: String, onResult: (Boolean) -> Unit){
        PlayerSession.registerUser(username, phoneNumber, email, password, onResult)
    }
}