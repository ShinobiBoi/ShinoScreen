package com.besha.shinobihub.feature.login.presentation

import com.besha.shinobihub.core.ui.mvi.CommonViewState
import com.besha.shinobihub.core.ui.mvi.Result

sealed class LoginResult : Result<LoginViewState> {
    data class Login(val state: CommonViewState<Boolean>) : LoginResult() {
        override fun reduce(
            defaultState: LoginViewState,
            oldState: LoginViewState,
        ): LoginViewState = oldState.copy(login = state)
    }
}
