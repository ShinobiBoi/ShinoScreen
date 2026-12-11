package com.besha.shinobihub.feature.splash.presentation

import com.besha.shinobihub.core.ui.mvi.ViewState

data class SplashViewState(
    val isLoggedIn: Boolean = false,
) : ViewState
