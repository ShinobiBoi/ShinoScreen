package com.besha.shinobihub.feature.splash.presentation

import com.besha.shinobihub.core.ui.mvi.Result

sealed class SplashResult : Result<SplashViewState> {
    data class LoginChecked(val isLoggedIn: Boolean) : SplashResult() {
        override fun reduce(
            defaultState: SplashViewState,
            oldState: SplashViewState,
        ): SplashViewState {
            return oldState.copy(
                isLoggedIn = isLoggedIn,
            )
        }
    }
}
