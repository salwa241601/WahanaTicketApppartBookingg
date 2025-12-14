package com.example.wahanaticketapp.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.example.wahanaticketapp.data.remote.SupabaseClient
import com.example.wahanaticketapp.ui.auth.AuthViewModel
import com.example.wahanaticketapp.ui.auth.LoginScreen
import com.example.wahanaticketapp.ui.auth.RegisterScreen
import com.example.wahanaticketapp.ui.home.HomeScreen
import com.example.wahanaticketapp.ui.wahana.DetailWahanaScreen
import com.example.wahanaticketapp.ui.wahana.Wahana
import com.example.wahanaticketapp.ui.wahana.WahanaListScreen
import com.google.gson.Gson

@Composable
fun AppNav() {
    val navController = rememberNavController()
    val authViewModel: AuthViewModel = viewModel()
    val gson = Gson()

    val startDestination = if (SupabaseClient.isLoggedIn()) "home" else "login"

    NavHost(navController, startDestination) {

        // Login Screen
        composable("login") {
            LoginScreen(
                onRegisterClick = { navController.navigate("register") },
                onLoginSuccess = { navController.navigate("home") { popUpTo("login") { inclusive = true } } }
            )
        }

        // Register Screen
        composable("register") {
            RegisterScreen(
                onLoginClick = { navController.popBackStack() },
                onRegisterSuccess = { navController.navigate("home") { popUpTo("register") { inclusive = true } } }
            )
        }

        // Home Screen
        composable("home") {
            HomeScreen(
                onOpenWahana = { navController.navigate("wahana") },
                onLogout = { authViewModel.logout { navController.navigate("login") { popUpTo(0) } } }
            )
        }

        // Wahana List Screen
        composable("wahana") {
            WahanaListScreen(
                onBack = { navController.popBackStack() },
                onClickItem = { wahana ->
                    // Convert object Wahana ke JSON
                    val wahanaJson = gson.toJson(wahana)
                    // Simpan ke savedStateHandle
                    navController.currentBackStackEntry?.savedStateHandle?.set("wahana", wahanaJson)
                    navController.navigate("detail_wahana")
                }
            )
        }

        // Detail Wahana Screen
        composable("detail_wahana") {
            // Ambil JSON dari savedStateHandle
            val wahanaJson = navController.previousBackStackEntry
                ?.savedStateHandle
                ?.get<String>("wahana")
            if (wahanaJson != null) {
                val wahana = gson.fromJson(wahanaJson, Wahana::class.java)
                DetailWahanaScreen(
                    wahana = wahana,
                    onBack = { navController.popBackStack() },
                    onPesanTiket = { jumlah, total ->
                        println("Pesanan: $jumlah tiket, total Rp $total")
                    }
                )
            }
        }
    }
}
