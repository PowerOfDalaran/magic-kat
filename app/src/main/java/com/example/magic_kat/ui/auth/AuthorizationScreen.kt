package com.example.magic_kat.ui.auth

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.unit.sp
import com.example.magic_kat.ui.home.PressableOutlineButton

@Composable
fun PressableOutlineButton(
    textContent: String,
    textColorIdle: Color,
    textColorPressed: Color,
    borderColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()


    val textColor by animateColorAsState(
        targetValue = if (isPressed) textColorPressed else textColorIdle,
        label = "textColor"
    )


    Button(
        onClick = onClick,
        interactionSource = interactionSource,
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent
        ),
        modifier = modifier
            .border(
                width = if (isPressed) 2.dp else 1.dp,
                color = borderColor,
                shape = RoundedCornerShape(16.dp)
            )
            .padding(horizontal = 8.dp)
    ) {
        Text(
            text = textContent,
            color = textColor,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun CasinoPanel(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    val gold = Color(0xFFD4AF37)


    Box(
        modifier = modifier
            .padding(16.dp)
            .border(
                width = 2.dp,
                color = gold,
                shape = RoundedCornerShape(20.dp)
            )
            .background(
                color = Color(0xFF8A244B),
                shape = RoundedCornerShape(20.dp)
            )
            .padding(24.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            content = content
        )
    }
}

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
        containerColor = Color(0xFF8A244B),
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(Color(0xFF8A244B)),
                modifier = Modifier.height(120.dp),
                title = {
                    Text(
                        text = if (selectedSection == AuthorizationSelection.LogIn) {
                            "Log into your account"
                        } else if (selectedSection == AuthorizationSelection.Register){
                            "Register new account"
                        } else{
                            "Log in as guest"
                        },
                        fontSize = 36.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 2.sp,
                        color = Color.White,
                        maxLines = 2,
                        lineHeight = 44.sp
                    )
                }
            )
        },
        bottomBar = {
            BottomAppBar(
                containerColor = Color(0xFF8A244B)
                ) {
                Button(
                    onClick = {
                        selectedSection = when(selectedSection) {
                            AuthorizationSelection.LogIn -> AuthorizationSelection.Register
                            AuthorizationSelection.Register -> AuthorizationSelection.LogIn
                            AuthorizationSelection.GuestLogIn -> AuthorizationSelection.GuestLogIn
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent
                    ),
                    elevation = ButtonDefaults.buttonElevation(0.dp),
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text(
                        text = if (selectedSection == AuthorizationSelection.LogIn)
                            "I don't have an account yet"
                        else
                            "I already have an account",
                        color = Color.White.copy(alpha = 0.7f),
                        fontWeight = FontWeight.Medium,
                        fontSize = 16.sp
                    )
                }

                Spacer(Modifier.width(24.dp))

                Button(
                    onClick = {
                        selectedSection = AuthorizationSelection.GuestLogIn
                        viewModel.loginAsGuest {
                            onLoggedIn()
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent
                    ),
                    elevation = ButtonDefaults.buttonElevation(0.dp),
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text(
                        text = "Play as Guest",
                        color = Color.White.copy(alpha = 0.7f),
                        fontWeight = FontWeight.Medium,
                        fontSize = 16.sp
                    )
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
                    CasinoPanel(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 24.dp)
                    ){

                        OutlinedTextField(
                            value = username,
                            onValueChange = { username = it },
                            label = { Text("Username", color = Color.White.copy(alpha = 0.7f)) },
                            textStyle = TextStyle(color = Color.White, fontSize = 18.sp),
                            placeholder = { Text("Enter username", color = Color.White.copy(alpha = 0.5f)) },
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(60.dp)
                                .background(Color(0xFF8A244B), RoundedCornerShape(12.dp))
                        )


                        Spacer(Modifier.height(16.dp))


                        OutlinedTextField(
                            value = password,
                            onValueChange = { password = it },
                            label = { Text("Password", color = Color.White.copy(alpha = 0.7f)) },
                            textStyle = TextStyle(color = Color.White, fontSize = 18.sp),
                            placeholder = { Text("Enter password", color = Color.White.copy(alpha = 0.5f)) },
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(60.dp)
                                .background(Color(0xFF8A244B), RoundedCornerShape(12.dp))
                        )

                        Spacer(Modifier.height(32.dp))

                        PressableOutlineButton(
                            textContent = "Log in",
                            textColorIdle = Color.White,
                            textColorPressed = Color(0xFFF63049),
                            borderColor = Color.White,
                            onClick = {
                                    viewModel.login(username, password){
                                        onLoggedIn()
                                    }
                                },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(70.dp)
                        )
                    }
                }
                AuthorizationSelection.GuestLogIn -> {
                    Column(
                        modifier = Modifier.padding(16.dp).fillMaxSize()
                    ){
                        Button(
                            onClick = {
                                viewModel.loginAsGuest {
                                    onLoggedIn()
                                }
                            }
                        ) {
                            Text("Play as Guest")
                        }
                    }
                }
                AuthorizationSelection.Register -> {
                    CasinoPanel(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 24.dp)
                    ){
                        OutlinedTextField(
                            value = username,
                            onValueChange = { username = it },
                            label = { Text("Username", color = Color.White.copy(alpha = 0.7f)) },
                            textStyle = TextStyle(color = Color.White, fontSize = 18.sp),
                            placeholder = { Text("Enter username", color = Color.White.copy(alpha = 0.5f)) },
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(60.dp)
                                .background(Color(0xFF8A244B), RoundedCornerShape(12.dp))
                        )

                        Spacer(Modifier.height(16.dp))

                        OutlinedTextField(
                            value = telNumber,
                            onValueChange = { telNumber = it },
                            label = { Text("Phone Number", color = Color.White.copy(alpha = 0.7f)) },
                            textStyle = TextStyle(color = Color.White, fontSize = 18.sp),
                            placeholder = { Text("Enter phone number", color = Color.White.copy(alpha = 0.5f)) },
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(60.dp)
                                .background(Color(0xFF8A244B), RoundedCornerShape(12.dp))
                        )

                        Spacer(Modifier.height(16.dp))

                        OutlinedTextField(
                            value = email,
                            onValueChange = { email = it },
                            label = { Text("E-mail Address", color = Color.White.copy(alpha = 0.7f)) },
                            textStyle = TextStyle(color = Color.White, fontSize = 18.sp),
                            placeholder = { Text("Enter e-mail address", color = Color.White.copy(alpha = 0.5f)) },
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(60.dp)
                                .background(Color(0xFF8A244B), RoundedCornerShape(12.dp))
                        )

                        Spacer(Modifier.height(16.dp))

                        OutlinedTextField(
                            value = password,
                            onValueChange = { password = it },
                            label = { Text("Password", color = Color.White.copy(alpha = 0.7f)) },
                            textStyle = TextStyle(color = Color.White, fontSize = 18.sp),
                            placeholder = { Text("Enter password", color = Color.White.copy(alpha = 0.5f)) },
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(60.dp)
                                .background(Color(0xFF8A244B), RoundedCornerShape(12.dp))
                        )

                        Spacer(Modifier.height(16.dp))

                        OutlinedTextField(
                            value = confirmPassword,
                            onValueChange = { confirmPassword = it },
                            label = { Text("Confirm password", color = Color.White.copy(alpha = 0.7f)) },
                            textStyle = TextStyle(color = Color.White, fontSize = 18.sp),
                            placeholder = { Text("Enter confirm password", color = Color.White.copy(alpha = 0.5f)) },
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(60.dp)
                                .background(Color(0xFF8A244B), RoundedCornerShape(12.dp))
                        )

                        Spacer(Modifier.height(32.dp))

                        PressableOutlineButton(
                            textContent = "Register",
                            textColorIdle = Color.White,
                            textColorPressed = Color(0xFFF63049),
                            borderColor = Color.White,
                            onClick = onLoggedIn,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(70.dp)
                        )
                    }
                }
            }
        }
    }
}