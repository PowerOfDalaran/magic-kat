package com.example.magic_kat.ui.auth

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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuthorizationScreen(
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
                        }
                    }
                ){
                    when(selectedSection){
                        AuthorizationSelection.LogIn -> { Text("I don't have an account yet"); }
                        AuthorizationSelection.Register -> { Text("I already have an account"); }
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
                            onClick = onLoggedIn,
                            modifier = Modifier.fillMaxWidth()
                                .weight(1f)
                        ){
                            Text("Log in")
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
                            onClick = onLoggedIn,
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