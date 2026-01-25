package com.example.magic_kat.logic.services

import com.example.magic_kat.logic.domain.Player
import kotlinx.coroutines.flow.StateFlow

interface IPaymentService {
    fun addFunds(player: Player, amount: Float)
}