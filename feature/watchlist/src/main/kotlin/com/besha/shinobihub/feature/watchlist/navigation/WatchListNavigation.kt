package com.besha.shinobihub.feature.watchlist.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptionsBuilder
import androidx.navigation.compose.composable
import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.feature.watchlist.presentation.WatchListScreen
import kotlinx.serialization.Serializable

@Serializable
data object WatchListRoute

fun NavController.navigateToWatchList(navOptions: NavOptionsBuilder.() -> Unit = {}) = navigate(WatchListRoute, navOptions)

fun NavGraphBuilder.watchListScreen(onMediaClick: (Int, MediaType) -> Unit) {
    composable<WatchListRoute> {
        WatchListScreen(onMediaClick)
    }
}
