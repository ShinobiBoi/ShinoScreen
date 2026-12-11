package com.besha.shinobihub.feature.login.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptionsBuilder
import androidx.navigation.compose.composable
import com.besha.shinobihub.feature.login.presentation.LoginScreen
import kotlinx.serialization.Serializable

@Serializable
data object LoginRoute

fun NavController.navigateToLogin(navOptions: NavOptionsBuilder.() -> Unit = {}) = navigate(LoginRoute, navOptions)

fun NavGraphBuilder.loginScreen(onNavigateToMain: () -> Unit) {
    composable<LoginRoute> {
        LoginScreen(onNavigateToMain)
    }
}
