package com.example.magic_kat.ui.account

import androidx.lifecycle.ViewModel
import com.example.magic_kat.logic.session.PlayerSession

class AccountViewModel: ViewModel() {
    val player = PlayerSession.currentPlayer

}