package com.besha.shinobihub.feature.splash.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptionsBuilder
import androidx.navigation.compose.composable
import com.besha.shinobihub.feature.splash.presentation.SplashScreen
import kotlinx.serialization.Serializable

@Serializable
data object SplashRoute

fun NavController.navigateToSplash(navOptions: NavOptionsBuilder.() -> Unit = {}) = navigate(SplashRoute, navOptions)

fun NavGraphBuilder.splashScreen(
    hasPendingDeepLink: Boolean,
    onNavigateToMain: () -> Unit,
    onNavigateToLogin: () -> Unit,
) {
    composable<SplashRoute> {
        SplashScreen(
            hasPendingDeepLink = hasPendingDeepLink,
            onNavigateToMain = onNavigateToMain,
            onNavigateToLogin = onNavigateToLogin,
        )
    }
}
