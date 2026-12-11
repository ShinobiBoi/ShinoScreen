package com.besha.shinobihub.feature.splash.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.besha.shinobihub.core.designsystem.R
import com.besha.shinobihub.core.designsystem.theme.germaniaOneFamily
import kotlinx.coroutines.delay

@Composable
internal fun SplashScreen(
    hasPendingDeepLink: Boolean,
    onNavigateToMain: () -> Unit,
    onNavigateToLogin: () -> Unit,
) {
    val splashViewModel = hiltViewModel<SplashViewModel>()
    val state by splashViewModel.viewStates.collectAsState()

    LaunchedEffect(state.isLoggedIn) {
        splashViewModel.executeAction(SplashAction.CheckLogin)
        delay(2500)

        if (!state.isLoggedIn) {
            if (hasPendingDeepLink) {
                onNavigateToMain()
            } else {
                onNavigateToLogin()
            }
        } else {
            onNavigateToMain()
        }
    }

    Box(
        modifier =
            Modifier
                .fillMaxSize()
                .background(Color.Black),
    ) {
        Image(
            painter = painterResource(id = R.drawable.splash),
            contentDescription = "Splash Screen",
            modifier = Modifier.fillMaxSize(),
        )

        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "Shino Screen",
                fontFamily = germaniaOneFamily,
                color = Color.White,
                fontSize = 30.sp,
            )

            Image(
                painter = painterResource(id = R.drawable.shinobihub),
                contentDescription = "Logo",
                modifier =
                    Modifier
                        .padding(start = 8.dp)
                        .clip(RoundedCornerShape(5.dp))
                        .border(2.dp, Color.White)
                        .size(40.dp),
            )
        }
    }
}
