package com.example.magic_kat.ui.auth

import androidx.lifecycle.ViewModel
import com.example.magic_kat.logic.session.PlayerSession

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