package com.besha.shinobihub.feature.login.presentation

import com.besha.shinobihub.core.ui.mvi.toViewState
import com.besha.shinobihub.core.domain.util.map
import com.besha.shinobihub.core.domain.usecase.LogoutUseCase
import com.besha.shinobihub.core.ui.mvi.CommonViewState
import com.besha.shinobihub.core.ui.mvi.MVIBaseViewModel
import com.besha.shinobihub.feature.login.domain.usecase.LoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.FlowCollector
import kotlinx.coroutines.flow.flow

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val logoutUseCase: LogoutUseCase,
) : MVIBaseViewModel<LoginActions, LoginResult, LoginViewState>() {
    override val defaultViewState: LoginViewState
        get() = LoginViewState()

    override fun handleAction(action: LoginActions): Flow<LoginResult> =
        flow {
            when (action) {
                is LoginActions.Login -> handleLogin(this, action.username, action.password)
                is LoginActions.Logout -> logoutUseCase()
            }
        }

    private suspend fun handleLogin(
        flowCollector: FlowCollector<LoginResult>,
        username: String,
        password: String,
    ) {
        flowCollector.emit(LoginResult.Login(CommonViewState(isLoading = true)))
        flowCollector.emit(LoginResult.Login(loginUseCase(username, password).map { true }.toViewState()))
    }
}
