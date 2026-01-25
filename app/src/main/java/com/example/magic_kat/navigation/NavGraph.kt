package com.example.magic_kat.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.magic_kat.logic.domain.Player
import com.example.magic_kat.logic.domain.PlayerType
import com.example.magic_kat.ui.account.AccountScreen
import com.example.magic_kat.ui.auth.AuthorizationScreen
import com.example.magic_kat.ui.cashier.CashierScreen
import com.example.magic_kat.ui.games.blackjack.BlackjackScreen
import com.example.magic_kat.ui.games.roulette.RouletteScreen
import com.example.magic_kat.ui.games.roulette.RouletteViewModel
import com.example.magic_kat.ui.games.scratch.ScratchScreen
import com.example.magic_kat.ui.games.scratch.ScratchViewModel
import com.example.magic_kat.ui.games.slots.SlotsScreen
import com.example.magic_kat.ui.games.slots.SlotsViewModel
import com.example.magic_kat.ui.home.HomeScreen
import com.example.magic_kat.ui.menu.MenuScreen
import com.example.magic_kat.ui.settings.SettingsScreen
import com.example.magic_kat.ui.shop.ShopScreen

@Composable
fun NavGraph (
    navController: NavHostController,
    startDestination: String,
    modifier: Modifier = Modifier
) {
    NavHost(
    navController = navController,
    startDestination = Routes.Home.name
    ){
        composable(Routes.Home.name){
            HomeScreen(
                onStartClick = { navController.navigate(Routes.Authorization.name) }
            )
        }
        composable(Routes.Authorization.name){
            AuthorizationScreen(
                onLoggedIn = { navController.navigate(Routes.Menu.name) }
            )
        }
        composable(Routes.Menu.name){
            MenuScreen(
                onShopClick = { navController.navigate(Routes.Shop.name) },
                onCashierClick = { navController.navigate(Routes.Cashier.name) },
                onSettingsClick = { navController.navigate(Routes.Settings.name) },
                onBlackjackClick = { navController.navigate(Routes.Blackjack.name) },
                onRouletteClick = { navController.navigate(Routes.Roulette.name) },
                onScratchClick = { navController.navigate(Routes.Scratch.name) },
                onSlotsClick = { navController.navigate(Routes.Slots.name) },
                onRoomsClicked = { navController.navigate(Routes.Rooms.name) },
                onAccountClick = { navController.navigate(Routes.Account.name)},
                onLogoutClick = { navController.navigate(Routes.Authorization.name) }
            )
        }
        composable(Routes.Shop.name){
            ShopScreen(
                onReturnClick = { navController.navigate(Routes.Menu.name) }
            )
        }
        composable(Routes.Cashier.name){
            CashierScreen(
                onReturnClick = { navController.navigate(Routes.Menu.name) }
            )
        }
        composable(Routes.Settings.name){
            SettingsScreen(
                onReturnClick = { navController.navigate(Routes.Menu.name) }
            )
        }
        composable(Routes.Blackjack.name){
            BlackjackScreen(
                onCashierClick = { navController.navigate(Routes.Cashier.name) },
                onReturnClick = { navController.navigate(Routes.Menu.name) }
            )
        }
        composable(Routes.Roulette.name){
            RouletteScreen(
                viewModel = remember { RouletteViewModel() },
                onCashierClick = { navController.navigate(Routes.Cashier.name) },
                onReturnClick = { navController.navigate(Routes.Menu.name) }
            )
        }
        composable(Routes.Scratch.name){
            ScratchScreen(
                viewModel = remember { ScratchViewModel() },
                onCashierClick = { navController.navigate(Routes.Cashier.name) },
                onReturnClick = { navController.navigate(Routes.Menu.name) }
            )
        }
        composable(Routes.Slots.name){
            SlotsScreen(
                viewModel = remember { SlotsViewModel() },
                onCashierClick = { navController.navigate(Routes.Cashier.name) },
                onReturnClick = { navController.navigate(Routes.Menu.name) }
            )
        }
        composable(Routes.Rooms.name){

        }
        composable(Routes.Account.name){
            AccountScreen (
                onReturnClick = { navController.navigate(Routes.Menu.name) }
            )
        }
    }
}