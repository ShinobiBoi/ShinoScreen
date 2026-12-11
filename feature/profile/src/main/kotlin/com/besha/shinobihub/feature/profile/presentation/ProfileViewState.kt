package com.besha.shinobihub.feature.profile.presentation

import com.besha.shinobihub.core.model.account.Account
import com.besha.shinobihub.core.ui.mvi.CommonViewState
import com.besha.shinobihub.core.ui.mvi.ViewState

data class ProfileViewState(
    val account: CommonViewState<Account> = CommonViewState(),
    val loggedOut: CommonViewState<Boolean> = CommonViewState(),
    val notification: Boolean = false,
) : ViewState
