package com.besha.shinobihub.feature.discover.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptionsBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.feature.discover.presentation.DiscoverScreen
import kotlinx.serialization.Serializable

@Serializable
data class DiscoverRoute(
    val genreId: Int,
)

fun NavController.navigateToDiscover(
    genreId: Int,
    navOptions: NavOptionsBuilder.() -> Unit = {},
) = navigate(DiscoverRoute(genreId), navOptions)

fun NavGraphBuilder.discoverScreen(onMediaClick: (Int, MediaType) -> Unit) {
    composable<DiscoverRoute> { backStackEntry ->
        val route = backStackEntry.toRoute<DiscoverRoute>()
        DiscoverScreen(onMediaClick, route.genreId)
    }
}
