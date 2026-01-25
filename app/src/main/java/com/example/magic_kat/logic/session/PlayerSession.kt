package com.example.magic_kat.logic.session

import android.widget.Toast
import com.example.magic_kat.logic.domain.Player
import com.example.magic_kat.logic.domain.PlayerType
import com.example.magic_kat.logic.domain.UserAccount
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID
import com.example.magic_kat.logic.session.FirestoreSession

object PlayerSession {

    private var _currentPlayer: Player? = null
    val currentPlayer: Player
        get() = requireNotNull(_currentPlayer) { "Player not logged in" }

    fun loginAsGuest() {
        this._currentPlayer = Player(
            id = Int.MAX_VALUE.toString(),
            name = "GUEST",
            balance = 100f,
            playerType = PlayerType.GUEST
        )
    }
    fun loginAsHuman(name: String, password: String, onResult: (Boolean) -> Unit) {
        FirestoreSession.loginUser(name, password) { result ->
            if (result == -1) {
                Toast.makeText(
                    com.example.magic_kat.MagicKatApp.context,
                    "Wrong username and/or password",
                    Toast.LENGTH_SHORT).show()
                onResult(false)
                return@loginUser
            }

            val user = result as com.example.magic_kat.logic.domain.UserAccount
            _currentPlayer = Player(
                id = user.uid,
                name = user.name,
                balance = user.balance,
                playerType = PlayerType.HUMAN
            )

            onResult(true)
        }
    }

    fun registerUser(username: String, phoneNumber: String, email: String, password: String, onResult: (Boolean) -> Unit){
        FirestoreSession.registerUser(
            UserAccount("", email, username, phoneNumber, 100.1f, password)) { result ->
                if (result == -1){
                    Toast.makeText(
                        com.example.magic_kat.MagicKatApp.context,
                        "Something went wrong with registration. Try again later.",
                        Toast.LENGTH_SHORT).show()
                    onResult(false)
                    return@registerUser
                }
                if(result == 1){
                    Toast.makeText(
                        com.example.magic_kat.MagicKatApp.context,
                        "Username is already used.",
                        Toast.LENGTH_SHORT).show()
                    onResult(false)
                    return@registerUser
                }
                if (result == 2){
                    Toast.makeText(
                        com.example.magic_kat.MagicKatApp.context,
                        "Email is already taken.",
                        Toast.LENGTH_SHORT).show()
                    onResult(false)
                    return@registerUser
                }
                if (result == 0){
                    Toast.makeText(
                        com.example.magic_kat.MagicKatApp.context,
                        "Registration was successful.",
                        Toast.LENGTH_SHORT).show()
                    onResult(true)
                }

            }
    }

    fun logout() {
        this._currentPlayer = null
    }

    fun isGuest(): Boolean =
        _currentPlayer?.playerType == PlayerType.GUEST
}