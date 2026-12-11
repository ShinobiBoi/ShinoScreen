package com.besha.shinobihub.feature.login.presentation

import com.besha.shinobihub.core.ui.mvi.Action

sealed class LoginActions : Action {
    data class Login(
        val username: String,
        val password: String,
    ) : LoginActions()

    object Logout : LoginActions()
}
