package com.example.magic_kat

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.magic_kat.navigation.NavGraph
import com.example.magic_kat.navigation.Routes
import com.example.magic_kat.ui.auth.AuthorizationScreen
import com.example.magic_kat.ui.theme.Magic_KatTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApp()
        }
    }
}

@Composable
fun MyApp() {
    val navController = rememberNavController()

    Magic_KatTheme{
        Surface (
            modifier = Modifier.fillMaxSize()
        ) {
            NavGraph(
                navController = navController,
                startDestination = Routes.Home.name
            )
        }
    }
}