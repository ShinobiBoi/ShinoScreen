package com.besha.shinobihub.feature.about.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptionsBuilder
import androidx.navigation.compose.composable
import com.besha.shinobihub.feature.about.presentation.AboutScreen
import kotlinx.serialization.Serializable

@Serializable
data object AboutRoute

fun NavController.navigateToAbout(navOptions: NavOptionsBuilder.() -> Unit = {}) = navigate(AboutRoute, navOptions)

fun NavGraphBuilder.aboutScreen(onBackClick: () -> Unit) {
    composable<AboutRoute> {
        AboutScreen(onBackClick)
    }
}
