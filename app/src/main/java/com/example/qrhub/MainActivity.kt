package com.example.qrhub

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.fragment.app.FragmentActivity
import androidx.navigation.compose.rememberNavController
import com.example.qrhub.navigation.NavGraph
import com.example.qrhub.ui.theme.QrHubTheme
import com.example.qrhub.utils.PermissionsUtil
import dagger.hilt.android.AndroidEntryPoint
@AndroidEntryPoint
class MainActivity : FragmentActivity() {

    private val mainViewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen().apply {
            setKeepOnScreenCondition {
                mainViewModel.isLoading.value
            }
        }
        super.onCreate(savedInstanceState)

        PermissionsUtil.requestAllPermissions(this)

        setContent {
            QrHubTheme {
                val navController = rememberNavController()
                NavGraph(
                    navController = navController,
                    mainViewModel = mainViewModel
                )
            }
        }
    }
}
