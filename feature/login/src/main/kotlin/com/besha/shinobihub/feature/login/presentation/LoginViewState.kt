package com.besha.shinobihub.feature.login.presentation

import com.besha.shinobihub.core.ui.mvi.CommonViewState
import com.besha.shinobihub.core.ui.mvi.ViewState

data class LoginViewState(
    /** `data == true` once the session is created and stored. */
    val login: CommonViewState<Boolean> = CommonViewState(),
) : ViewState
