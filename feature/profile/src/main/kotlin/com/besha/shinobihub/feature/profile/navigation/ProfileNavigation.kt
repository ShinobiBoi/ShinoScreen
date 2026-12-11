package com.besha.shinobihub.feature.profile.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptionsBuilder
import androidx.navigation.compose.composable
import com.besha.shinobihub.feature.profile.presentation.ProfileScreen
import kotlinx.serialization.Serializable

@Serializable
data object ProfileRoute

fun NavController.navigateToProfile(navOptions: NavOptionsBuilder.() -> Unit = {}) = navigate(ProfileRoute, navOptions)

fun NavGraphBuilder.profileScreen(
    onLoggedOut: () -> Unit,
    onAboutClick: () -> Unit,
    onWatchListClick: () -> Unit,
    onFavouritesClick: () -> Unit,
) {
    composable<ProfileRoute> {
        ProfileScreen(
            onLoggedOut = onLoggedOut,
            onAboutClick = onAboutClick,
            onWatchListClick = onWatchListClick,
            onFavouritesClick = onFavouritesClick,
        )
    }
}
