package com.example.qrhub.navigation

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.qrhub.MainViewModel
import com.example.qrhub.ui.HistoryScreen
import com.example.qrhub.ui.screens.GeneratorScreen
import com.example.qrhub.ui.screens.ScannerScreen
import com.example.qrhub.SplashActivity

@Composable
fun NavGraph(
    navController: NavHostController,
    mainViewModel: MainViewModel
) {
    NavHost(
        navController = navController,
        startDestination = "scanner",
        // 🚫 Disable animated transitions (fixes LayoutNode crash)
        enterTransition = { EnterTransition.None },
        exitTransition = { ExitTransition.None },
        popEnterTransition = { EnterTransition.None },
        popExitTransition = { ExitTransition.None }
    ) {
        // Splash

        // Scanner
        composable("scanner") {
            ScannerScreen(
                onResult = { result ->
                    mainViewModel.addScanResult(result, "Scanned")
                    navController.navigate("history")
                }
            )
        }

        // History
        composable("history") {
            HistoryScreen()
        }

        // QR Generator
        composable("generate") {
            GeneratorScreen(
                onGenerated = { generatedText ->
                    mainViewModel.addGeneratedQR(generatedText)
                    navController.navigate("history")
                }
            )
        }
    }
}
