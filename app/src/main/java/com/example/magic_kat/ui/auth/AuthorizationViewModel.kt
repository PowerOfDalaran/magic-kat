package com.example.magic_kat.ui.auth

import androidx.lifecycle.ViewModel
import com.example.magic_kat.logic.session.PlayerSession

class AuthorizationViewModel: ViewModel() {
    fun loginAsGuest() {
        PlayerSession.loginAsGuest()
    }
    fun loginAsHuman() {
        PlayerSession.loginAsHuman((1..1000000).random(), "TestHuman", 100f)
    }
}