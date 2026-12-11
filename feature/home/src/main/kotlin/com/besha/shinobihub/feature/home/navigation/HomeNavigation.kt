package com.besha.shinobihub.feature.home.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptionsBuilder
import androidx.navigation.compose.composable
import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.feature.home.presentation.HomeScreen
import kotlinx.serialization.Serializable

@Serializable
data object HomeRoute

fun NavController.navigateToHome(navOptions: NavOptionsBuilder.() -> Unit = {}) = navigate(HomeRoute, navOptions)

fun NavGraphBuilder.homeScreen(
    onMediaClick: (Int, MediaType) -> Unit,
    onGenreClick: (genreId: Int) -> Unit,
) {
    composable<HomeRoute> {
        HomeScreen(onMediaClick = onMediaClick, onGenreClick = onGenreClick)
    }
}
