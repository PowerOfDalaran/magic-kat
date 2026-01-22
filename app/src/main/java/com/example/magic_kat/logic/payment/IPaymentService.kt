package com.example.magic_kat.logic.payment

import com.example.magic_kat.logic.domain.Player

interface IPaymentService {
    fun addFunds(player: Player, amount: Float)
}