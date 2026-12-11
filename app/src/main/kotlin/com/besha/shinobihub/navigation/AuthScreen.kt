package com.besha.shinobihub.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.besha.shinobihub.feature.login.navigation.loginScreen
import com.besha.shinobihub.feature.login.navigation.navigateToLogin
import com.besha.shinobihub.feature.splash.navigation.SplashRoute
import com.besha.shinobihub.feature.splash.navigation.splashScreen

/** Splash → login flow. [onNavigateToMain] leaves it for the signed-in app. */
@Composable
fun AuthScreen(
    hasPendingDeepLink: Boolean,
    onNavigateToMain: () -> Unit,
) {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = SplashRoute,
        modifier = Modifier.fillMaxSize(),
    ) {
        splashScreen(
            hasPendingDeepLink = hasPendingDeepLink,
            onNavigateToMain = onNavigateToMain,
            onNavigateToLogin = {
                navController.navigateToLogin {
                    popUpTo<SplashRoute> { inclusive = true }
                    launchSingleTop = true
                }
            },
        )
        loginScreen(onNavigateToMain = onNavigateToMain)
    }
}
