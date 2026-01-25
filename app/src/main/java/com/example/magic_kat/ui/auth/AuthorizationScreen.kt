package com.example.magic_kat.ui.auth

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuthorizationScreen(
    viewModel: AuthorizationViewModel = viewModel(),
    onLoggedIn: () -> Unit
) {
    var selectedSection by rememberSaveable {
        mutableStateOf(AuthorizationSelection.LogIn)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    when(selectedSection){
                        AuthorizationSelection.LogIn -> { Text("Log into your account"); }
                        AuthorizationSelection.Register -> { Text("Register new account"); }
                        AuthorizationSelection.GuestLogIn -> { Text("Log in as guest"); }
                    }
                }
            )
        },
        bottomBar = {
            BottomAppBar(

            ) {
                Button(
                    onClick = {
                        selectedSection = when(selectedSection){
                            AuthorizationSelection.LogIn -> AuthorizationSelection.Register
                            AuthorizationSelection.Register -> AuthorizationSelection.LogIn
                            AuthorizationSelection.GuestLogIn -> AuthorizationSelection.GuestLogIn
                        }
                    }
                ){
                    when (selectedSection) {
                        AuthorizationSelection.LogIn -> {
                            Button(onClick = {
                                selectedSection = AuthorizationSelection.Register
                            }) {
                                Text("Create account")
                            }
                            Spacer(Modifier.weight(1f))
                            Button(onClick = {
                                selectedSection = AuthorizationSelection.GuestLogIn
                            }) {
                                Text("Play as Guest")
                            }
                        }

                        AuthorizationSelection.Register -> {
                            Button(onClick = {
                                selectedSection = AuthorizationSelection.LogIn
                            }) {
                                Text("Back to login")
                            }
                        }

                        AuthorizationSelection.GuestLogIn -> {
                            Button(onClick = {
                                selectedSection = AuthorizationSelection.LogIn
                            }) {
                                Text("Back to login")
                            }
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ){
            var username by remember { mutableStateOf("") }
            var telNumber by remember { mutableStateOf("") }
            var email by remember { mutableStateOf("") }
            var password by remember { mutableStateOf("") }
            var confirmPassword by remember { mutableStateOf("") }

            when(selectedSection){
                AuthorizationSelection.LogIn -> {
                    Column(
                        modifier = Modifier.padding(16.dp).fillMaxSize()
                    ){
                        TextField(
                            value = username,
                            onValueChange = { username = it },
                            label = { Text("Username") },
                            modifier = Modifier.fillMaxWidth()
                                                .weight(1f)
                        )
                        TextField(
                            value = password,
                            onValueChange = { password = it },
                            label = { Text("Password") },
                            modifier = Modifier.fillMaxWidth()
                                .weight(1f)
                        )
                        Spacer(modifier = Modifier.fillMaxWidth()
                                                  .weight(1f))
                        Button(
                            onClick = {
                                viewModel.loginAsHuman(username, password) { success ->
                                    if (success) {
                                        onLoggedIn()
                                    }
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                                .weight(1f)
                        ){
                            Text("Log in")
                        }
                    }
                }
                AuthorizationSelection.GuestLogIn -> {
                    Column(
                        modifier = Modifier.padding(16.dp).fillMaxSize()
                    ){
                        Button(
                            onClick = {
                                viewModel.loginAsGuest()
                                onLoggedIn()
                            }
                        ) {
                            Text("Play as Guest")
                        }
                    }
                }
                AuthorizationSelection.Register -> {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ){
                        TextField(
                            value = username,
                            onValueChange = { username = it },
                            label = { Text("Username") },
                            modifier = Modifier.fillMaxWidth()
                                .weight(1f)
                        )
                        TextField(
                            value = telNumber,
                            onValueChange = { telNumber = it },
                            label = { Text("Phone Number") },
                            modifier = Modifier.fillMaxWidth()
                                .weight(1f)
                        )
                        TextField(
                            value = email,
                            onValueChange = { email = it },
                            label = { Text("E-mail Address") },
                            modifier = Modifier.fillMaxWidth()
                                .weight(1f)
                        )
                        TextField(
                            value = password,
                            onValueChange = { password = it },
                            label = { Text("Password") },
                            modifier = Modifier.fillMaxWidth()
                                .weight(1f)
                        )
                        TextField(
                            value = confirmPassword,
                            onValueChange = { confirmPassword = it },
                            label = { Text("Confirm password") },
                            modifier = Modifier.fillMaxWidth()
                                .weight(1f)
                        )
                        Spacer(modifier = Modifier.fillMaxWidth()
                            .weight(1f))
                        Button(
                            onClick = {
                                if(password.equals(confirmPassword)){
                                    viewModel.registerUser(username, telNumber, email, password){ success ->
                                        if (success){
                                            onLoggedIn()
                                        }
                                    }
                                }
                                else{
                                    Toast.makeText(
                                        com.example.magic_kat.MagicKatApp.context,
                                        "Passwords aren't equal",
                                        Toast.LENGTH_SHORT).show()
                                }

                            },
                            modifier = Modifier.fillMaxWidth()
                                .weight(1f)
                        ){
                            Text("Log in")
                        }
                    }
                }
            }
        }
    }
}