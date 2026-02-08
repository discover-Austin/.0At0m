package com.konvert.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.konvert.app.ui.screens.LicensesScreen
import com.konvert.app.ui.screens.MainScreen
import com.konvert.app.ui.screens.OnboardingScreen
import com.konvert.app.ui.screens.PrivacyPolicyScreen
import com.konvert.app.ui.screens.SettingsScreen

object Routes {
    const val ONBOARDING = "onboarding"
    const val MAIN = "main"
    const val SETTINGS = "settings"
    const val PRIVACY_POLICY = "privacy_policy"
    const val LICENSES = "licenses"
}

@Composable
fun KonvertNavGraph(
    navController: NavHostController,
    startDestination: String
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Routes.ONBOARDING) {
            OnboardingScreen(
                onGetStarted = {
                    navController.navigate(Routes.MAIN) {
                        popUpTo(Routes.ONBOARDING) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.MAIN) {
            MainScreen(
                onNavigateToSettings = {
                    navController.navigate(Routes.SETTINGS)
                }
            )
        }

        composable(Routes.SETTINGS) {
            SettingsScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToPrivacyPolicy = { navController.navigate(Routes.PRIVACY_POLICY) },
                onNavigateToLicenses = { navController.navigate(Routes.LICENSES) }
            )
        }

        composable(Routes.PRIVACY_POLICY) {
            PrivacyPolicyScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Routes.LICENSES) {
            LicensesScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
