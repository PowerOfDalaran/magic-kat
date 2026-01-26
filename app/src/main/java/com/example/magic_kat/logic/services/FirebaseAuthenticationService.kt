package com.example.magic_kat.logic.services

import com.example.magic_kat.logic.auth.AuthResult
import com.example.magic_kat.logic.domain.Player
import com.example.magic_kat.logic.domain.PlayerType
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class FirebaseAuthenticationService : IAuthenticationService {

    private val auth = FirebaseAuth.getInstance()
    private val firestore = FirebaseFirestore.getInstance()

    override suspend fun login(
        login: String,
        password: String
    ): AuthResult {
        return try {
            val result = auth
                .signInWithEmailAndPassword(login, password)
                .await()

            val uid = result.user!!.uid
            val snapshot = firestore
                .collection("users")
                .document(uid)
                .get()
                .await()

            val player = Player(
                id = uid,
                name = snapshot.getString("username") ?: "Player",
                initialBalance = snapshot.getDouble("balance")?.toFloat() ?: 0f,
                playerType = PlayerType.HUMAN
            )

            AuthResult.Success(player)

        } catch (e: Exception) {
            AuthResult.Error(e.message ?: "Login failed")
        }
    }

    override suspend fun register(
        username: String,
        email: String,
        phone: String,
        password: String
    ): AuthResult {
        return try {
            val result = auth
                .createUserWithEmailAndPassword(email, password)
                .await()

            val uid = result.user!!.uid

            val data = mapOf(
                "uid" to uid,
                "username" to username,
                "email" to email,
                "phone" to phone,
                "balance" to 100f
            )

            firestore
                .collection("users")
                .document(uid)
                .set(data)
                .await()

            AuthResult.Success(
                Player(
                    id = uid,
                    name = username,
                    initialBalance = 100f,
                    playerType = PlayerType.HUMAN
                )
            )

        } catch (e: Exception) {
            AuthResult.Error(e.message ?: "Registration failed")
        }
    }

    override suspend fun loginAsGuest(): Player =
        Player(
            id = "GUEST",
            name = "Terence Trent D'Arby",
            initialBalance = 100f,
            playerType = PlayerType.GUEST
        )

    override suspend fun logout() {
        auth.signOut()
    }
}