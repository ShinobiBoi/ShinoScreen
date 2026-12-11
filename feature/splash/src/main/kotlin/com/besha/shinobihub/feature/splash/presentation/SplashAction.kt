package com.besha.shinobihub.feature.splash.presentation

import com.besha.shinobihub.core.ui.mvi.Action

sealed class SplashAction : Action {
    object CheckLogin : SplashAction()
}
