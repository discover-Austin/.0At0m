package com.konvert.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.getValue
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.rememberNavController
import com.konvert.app.data.repository.ConversionRepository
import com.konvert.app.ui.navigation.KonvertNavGraph
import com.konvert.app.ui.navigation.Routes
import com.konvert.app.ui.theme.KonvertTheme
import com.konvert.app.ui.viewmodels.SettingsViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var repository: ConversionRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val onboardingComplete = runBlocking {
            repository.onboardingComplete.first()
        }

        setContent {
            val settingsViewModel: SettingsViewModel = hiltViewModel()
            val darkModeSetting by settingsViewModel.darkMode.collectAsStateWithLifecycle()

            val isDark = when (darkModeSetting) {
                "dark" -> true
                "light" -> false
                else -> isSystemInDarkTheme()
            }

            KonvertTheme(darkTheme = isDark) {
                val navController = rememberNavController()
                val startDest = if (onboardingComplete) Routes.MAIN else Routes.ONBOARDING

                KonvertNavGraph(
                    navController = navController,
                    startDestination = startDest
                )
            }
        }
    }
}
