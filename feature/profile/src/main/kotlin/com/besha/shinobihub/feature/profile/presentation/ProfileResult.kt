package com.besha.shinobihub.feature.profile.presentation

import com.besha.shinobihub.core.model.account.Account
import com.besha.shinobihub.core.ui.mvi.CommonViewState
import com.besha.shinobihub.core.ui.mvi.Result

sealed class ProfileResult() : Result<ProfileViewState> {
    data class AccountLoaded(val account: CommonViewState<Account>) : ProfileResult() {
        override fun reduce(
            defaultState: ProfileViewState,
            oldState: ProfileViewState,
        ): ProfileViewState {
            return oldState.copy(
                account = account,
            )
        }
    }

    data class NotificationToggle(val notification: Boolean) : ProfileResult() {
        override fun reduce(
            defaultState: ProfileViewState,
            oldState: ProfileViewState,
        ): ProfileViewState {
            return oldState.copy(
                notification = notification,
            )
        }
    }

    data class LoggedOut(val loggedOut: CommonViewState<Boolean>) : ProfileResult() {
        override fun reduce(
            defaultState: ProfileViewState,
            oldState: ProfileViewState,
        ): ProfileViewState {
            return oldState.copy(
                loggedOut = loggedOut,
            )
        }
    }
}
