package com.example.magic_kat.logic.payment

import com.example.magic_kat.logic.domain.Player

class TestPaymentService: IPaymentService {
    override fun addFunds(player: Player, amount: Float) {
        player.addBalance(amount)
    }
}