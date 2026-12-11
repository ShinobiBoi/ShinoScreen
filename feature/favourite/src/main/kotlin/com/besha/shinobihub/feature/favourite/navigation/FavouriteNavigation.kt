package com.besha.shinobihub.feature.favourite.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptionsBuilder
import androidx.navigation.compose.composable
import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.feature.favourite.presentation.FavouriteScreen
import kotlinx.serialization.Serializable

@Serializable
data object FavouriteRoute

fun NavController.navigateToFavourite(navOptions: NavOptionsBuilder.() -> Unit = {}) = navigate(FavouriteRoute, navOptions)

fun NavGraphBuilder.favouriteScreen(onMediaClick: (Int, MediaType) -> Unit) {
    composable<FavouriteRoute> {
        FavouriteScreen(onMediaClick)
    }
}
