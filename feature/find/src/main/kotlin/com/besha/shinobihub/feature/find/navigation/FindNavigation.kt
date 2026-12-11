package com.besha.shinobihub.feature.find.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptionsBuilder
import androidx.navigation.compose.composable
import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.feature.find.presentation.FindScreen
import kotlinx.serialization.Serializable

@Serializable
data object FindRoute

fun NavController.navigateToFind(navOptions: NavOptionsBuilder.() -> Unit = {}) = navigate(FindRoute, navOptions)

fun NavGraphBuilder.findScreen(onMediaClick: (Int, MediaType) -> Unit) {
    composable<FindRoute> {
        FindScreen(onMediaClick)
    }
}
