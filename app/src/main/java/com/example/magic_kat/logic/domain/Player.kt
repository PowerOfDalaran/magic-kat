package com.example.magic_kat.logic.domain

import android.widget.Toast
import com.example.magic_kat.logic.session.FirestoreSession

data class Player(
    val id: String,
    val name: String,
    val email: String = "example@example.com",
    val phone: String = "123 456 789",
    var balance: Float,
    val playerType: PlayerType
){
    fun addBalance(amount: Float) {
        if (playerType == PlayerType.HUMAN) {
            val newBalance = this.balance + amount
            FirestoreSession.updateBalance(
                uid = this.id,
                newBalance = newBalance,
                onSuccess = {
                    // Handle success here
                    this.balance = newBalance
                    Toast.makeText(
                        com.example.magic_kat.MagicKatApp.context,
                        "Successfully added $amount to balance",
                        Toast.LENGTH_SHORT).show()
                },
                onError = { exception ->
                    // Handle error here
                    Toast.makeText(
                        com.example.magic_kat.MagicKatApp.context,
                        "Failed to update balance: ${exception.message}",
                        Toast.LENGTH_SHORT).show()
                }
            )
        }
        else {
            this.balance += amount
            Toast.makeText(
                com.example.magic_kat.MagicKatApp.context,
                "Successfully added $amount to balance",
                Toast.LENGTH_SHORT).show()
        }
    }

    fun subtractBalance(amount: Float) {
        require(balance >= amount) { "Insufficient balance" }
        if (playerType == PlayerType.HUMAN) {

            val newBalance = this.balance - amount
            FirestoreSession.updateBalance(
                uid = this.id,
                newBalance = newBalance,
                onSuccess = {
                    // Handle success here
                    this.balance = newBalance
                    Toast.makeText(
                        com.example.magic_kat.MagicKatApp.context,
                        "Balance successfully charged ($amount)",
                        Toast.LENGTH_SHORT
                    ).show()
                },
                onError = { exception ->
                    // Handle error here
                    Toast.makeText(
                        com.example.magic_kat.MagicKatApp.context,
                        "Failed to charge balance: ${exception.message}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            )
        }
        else{
            this.balance -= amount
            Toast.makeText(
                com.example.magic_kat.MagicKatApp.context,
                "Balance successfully charged ($amount)",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}