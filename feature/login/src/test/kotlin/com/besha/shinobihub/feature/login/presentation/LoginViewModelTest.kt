package com.besha.shinobihub.feature.login.presentation

import app.cash.turbine.test
import com.besha.shinobihub.core.domain.usecase.LogoutUseCase
import com.besha.shinobihub.core.domain.util.DataError
import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.testing.MainDispatcherRule
import com.besha.shinobihub.feature.login.domain.usecase.LoginUseCase
import com.google.common.truth.Truth.assertThat
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class LoginViewModelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val loginUseCase: LoginUseCase = mockk()
    private val logoutUseCase: LogoutUseCase = mockk()

    private lateinit var viewModel: LoginViewModel

    @Before
    fun setUp() {
        viewModel = LoginViewModel(loginUseCase, logoutUseCase)
    }

    @Test
    fun `Login emits loading then success`() =
        runTest {
            coEvery { loginUseCase("user", "pass") } returns DataResult.Success(Unit)

            viewModel.handleAction(LoginActions.Login("user", "pass")).test {
                assertThat((awaitItem() as LoginResult.Login).state.isLoading).isTrue()
                val success = awaitItem() as LoginResult.Login
                assertThat(success.state.data).isEqualTo(true)
                awaitComplete()
            }
        }

    @Test
    fun `Login emits loading then error`() =
        runTest {
            val error = DataError.Network.UNKNOWN
            coEvery { loginUseCase("user", "pass") } returns DataResult.Error(error)

            viewModel.handleAction(LoginActions.Login("user", "pass")).test {
                awaitItem() // loading
                val result = awaitItem() as LoginResult.Login
                assertThat(result.state.error).isEqualTo(error)
                assertThat(result.state.data).isNull()
                awaitComplete()
            }
        }

    @Test
    fun `Logout calls the logout use case`() =
        runTest {
            coEvery { logoutUseCase() } returns DataResult.Success(Unit)

            viewModel.handleAction(LoginActions.Logout).test {
                awaitComplete()
            }
            coVerify { logoutUseCase() }
        }
}
