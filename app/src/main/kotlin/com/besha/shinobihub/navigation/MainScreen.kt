package com.besha.shinobihub.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavOptionsBuilder
import com.besha.shinobihub.R
import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.feature.about.navigation.aboutScreen
import com.besha.shinobihub.feature.about.navigation.navigateToAbout
import com.besha.shinobihub.feature.detail.navigation.detailScreen
import com.besha.shinobihub.feature.detail.navigation.navigateToDetail
import com.besha.shinobihub.feature.discover.navigation.discoverScreen
import com.besha.shinobihub.feature.discover.navigation.navigateToDiscover
import com.besha.shinobihub.feature.favourite.navigation.favouriteScreen
import com.besha.shinobihub.feature.favourite.navigation.navigateToFavourite
import com.besha.shinobihub.feature.find.navigation.findScreen
import com.besha.shinobihub.feature.find.navigation.navigateToFind
import com.besha.shinobihub.feature.home.navigation.HomeRoute
import com.besha.shinobihub.feature.home.navigation.homeScreen
import com.besha.shinobihub.feature.home.navigation.navigateToHome
import com.besha.shinobihub.feature.profile.navigation.navigateToProfile
import com.besha.shinobihub.feature.profile.navigation.profileScreen
import com.besha.shinobihub.feature.watchlist.navigation.navigateToWatchList
import com.besha.shinobihub.feature.watchlist.navigation.watchListScreen

@Composable
fun MainScreen(
    mediaId: Int?,
    mediaType: MediaType?,
    onLoggedOut: () -> Unit,
) {
    val networkStatusViewModel = hiltViewModel<NetworkStatusViewModel>()
    val isOffline by networkStatusViewModel.isOffline.collectAsState()

    // Being offline doesn't block the app: cached content stays visible and a snackbar
    // stays up until the connection comes back.
    val snackbarHostState = remember { SnackbarHostState() }
    val notConnectedMessage = stringResource(R.string.not_connected)
    LaunchedEffect(isOffline) {
        if (isOffline) {
            snackbarHostState.showSnackbar(
                message = notConnectedMessage,
                duration = SnackbarDuration.Indefinite,
            )
        }
    }

    val navController = rememberNavController()

    // The back stack is the single source of truth for which tab is selected,
    // so the bar stays correct however the user navigated (tab tap, button, back, deep link).
    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = currentBackStackEntry?.destination
    // The tab whose screen is showing. hierarchy also matches if a tab later becomes a nested graph.
    val selectedTab =
        TopLevelDestination.entries.firstOrNull { tab ->
            currentDestination?.hierarchy?.any { it.hasRoute(tab.route) } == true
        }
    // Bar only shows on the top-level tabs. Null destination = NavHost not built yet (first frame).
    val showBottomBar = currentDestination == null || selectedTab != null

    val lastNavigatedMediaId = rememberSaveable { mutableStateOf(-1) }

    LaunchedEffect(mediaId) {
        if (mediaId != null && mediaId != -1 && mediaType != null && lastNavigatedMediaId.value != mediaId) {
            navController.navigateToDetail(mediaId, mediaType)
            lastNavigatedMediaId.value = mediaId
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = { SnackbarHost(snackbarHostState) },
        bottomBar = {
            if (showBottomBar) {
                CustomBottomNavigationBar(selectedTab) { tab -> navController.navigateToTopLevel(tab) }
            }
        },
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = HomeRoute,
            modifier = Modifier.padding(innerPadding),
        ) {
            // Features never know about each other: every cross-feature jump is wired here.
            val openDetail: (Int, MediaType) -> Unit = { id, type -> navController.navigateToDetail(id, type) }

            homeScreen(
                onMediaClick = openDetail,
                onGenreClick = { genreId -> navController.navigateToDiscover(genreId) },
            )
            findScreen(onMediaClick = openDetail)
            profileScreen(
                onLoggedOut = onLoggedOut,
                onAboutClick = { navController.navigateToAbout() },
                onWatchListClick = { navController.navigateToWatchList() },
                onFavouritesClick = { navController.navigateToFavourite() },
            )
            detailScreen(onMediaClick = openDetail)
            discoverScreen(onMediaClick = openDetail)
            watchListScreen(onMediaClick = openDetail)
            favouriteScreen(onMediaClick = openDetail)
            aboutScreen(onBackClick = { navController.popBackStack() })
        }
    }
}

/**
 * Switches tabs: pops back to the start screen so tabs don't pile up on the back stack,
 * and saves/restores each tab's own state.
 */
private fun NavController.navigateToTopLevel(tab: TopLevelDestination) {
    val topLevelNavOptions: NavOptionsBuilder.() -> Unit = {
        popUpTo(graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
    when (tab) {
        TopLevelDestination.FIND -> navigateToFind(topLevelNavOptions)
        TopLevelDestination.HOME -> navigateToHome(topLevelNavOptions)
        TopLevelDestination.PROFILE -> navigateToProfile(topLevelNavOptions)
    }
}
