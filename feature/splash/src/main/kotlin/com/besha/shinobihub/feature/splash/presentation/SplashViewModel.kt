package com.besha.shinobihub.feature.splash.presentation

import com.besha.shinobihub.core.domain.repository.SessionRepository
import com.besha.shinobihub.core.ui.mvi.MVIBaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow

@HiltViewModel
class SplashViewModel
    @Inject
    constructor(
        val sessionManager: SessionRepository,
    ) : MVIBaseViewModel<SplashAction, SplashResult, SplashViewState>() {
        override val defaultViewState: SplashViewState
            get() = SplashViewState()

        override fun handleAction(action: SplashAction): Flow<SplashResult> =
            flow {
                when (action) {
                    is SplashAction.CheckLogin -> {
                        emit(SplashResult.LoginChecked(sessionManager.isLoggedIn.first()))
                    }
                }
            }
    }
