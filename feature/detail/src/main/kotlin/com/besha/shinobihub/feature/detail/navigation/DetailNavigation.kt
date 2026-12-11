package com.besha.shinobihub.feature.detail.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptionsBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.feature.detail.presentation.MediaDetailScreen
import kotlinx.serialization.Serializable

@Serializable
data class DetailRoute(
    val id: Int,
    val mediaType: MediaType,
)

fun NavController.navigateToDetail(
    id: Int,
    mediaType: MediaType,
    navOptions: NavOptionsBuilder.() -> Unit = {},
) = navigate(DetailRoute(id, mediaType), navOptions)

fun NavGraphBuilder.detailScreen(onMediaClick: (Int, MediaType) -> Unit) {
    composable<DetailRoute> { backStackEntry ->
        val route = backStackEntry.toRoute<DetailRoute>()
        MediaDetailScreen(route.id, route.mediaType, onMediaClick)
    }
}
