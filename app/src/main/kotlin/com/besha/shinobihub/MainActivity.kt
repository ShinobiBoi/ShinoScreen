package com.besha.shinobihub

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.besha.shinobihub.core.designsystem.theme.ComposeShinobiCimaTheme
import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.navigation.AuthRoute
import com.besha.shinobihub.navigation.AuthScreen
import com.besha.shinobihub.navigation.CustomBottomNavigationBar
import com.besha.shinobihub.navigation.MainRoute
import com.besha.shinobihub.navigation.MainScreen
import com.besha.shinobihub.navigation.TopLevelDestination
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    lateinit var rootController: NavHostController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val mediaId = intent.getIntExtra("media_id", -1)
            val mediaTypeName = intent.getStringExtra("media_type") ?: "movie"
            val mediaType = MediaType(mediaTypeName)

            ComposeShinobiCimaTheme {
                rootController = rememberNavController()

                NavHost(
                    navController = rootController,
                    startDestination = AuthRoute,
                    modifier = Modifier.fillMaxSize(),
                ) {
                    composable<AuthRoute> {
                        AuthScreen(
                            hasPendingDeepLink = mediaId != -1,
                            onNavigateToMain = { rootController.navigateToMain(mediaId, mediaType) },
                        )
                    }
                    composable<MainRoute> {
                        val args = it.toRoute<MainRoute>()
                        MainScreen(
                            mediaId = args.mediaId,
                            mediaType = args.mediaType,
                            onLoggedOut = {
                                rootController.navigate(AuthRoute) {
                                    popUpTo<MainRoute> { inclusive = true }
                                    launchSingleTop = true
                                }
                            },
                        )
                    }
                }
            }
        }
    }

    override fun onNewIntent(intent: Intent?) {
        super.onNewIntent(intent)

        intent?.let {
            val mediaId = it.getIntExtra("media_id", -1)
            val mediaTypeName = it.getStringExtra("media_type") ?: "movie"
            val mediaType = MediaType(mediaTypeName)

            // Get NavController from Compose (you need a way to access it)
            // One option is using a singleton or ViewModel to hold the controller
            rootController.navigateToMain(mediaId, mediaType)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewBottomBar() {
    ComposeShinobiCimaTheme {
        CustomBottomNavigationBar(selectedTab = TopLevelDestination.HOME) {}
    }
}

/** Leaves the auth flow for the signed-in app, optionally opening a deep-linked title. */
private fun NavHostController.navigateToMain(
    mediaId: Int,
    mediaType: MediaType,
) {
    navigate(MainRoute(mediaId, mediaType)) {
        popUpTo<AuthRoute> { inclusive = true }
        launchSingleTop = true
    }
}
