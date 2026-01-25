package com.example.magic_kat.logic.domain

data class UserAccount(
    val uid: String,
    val email: String,
    val name: String,
    val phoneNumber: String,
    val balance: Float,
    val password: String?
)