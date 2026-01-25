package com.example.magic_kat.ui.cashier

import androidx.lifecycle.ViewModel
import com.example.magic_kat.logic.services.RealPaymentService
import com.example.magic_kat.logic.services.TestPaymentService
import com.example.magic_kat.logic.session.PlayerSession

class CashierViewModel : ViewModel() {
    val player = PlayerSession.currentPlayer
    private val testPaymentService = TestPaymentService()
    private val realPaymentService = RealPaymentService()

    fun addTestFunds(amount: Float) {
        val player = PlayerSession.currentPlayer.value ?: return
        testPaymentService.addFunds(player, amount)
    }

    fun addRealFunds(amount: Float) {
        val player = PlayerSession.currentPlayer.value ?: return
        realPaymentService.addFunds(player, amount)
    }
}