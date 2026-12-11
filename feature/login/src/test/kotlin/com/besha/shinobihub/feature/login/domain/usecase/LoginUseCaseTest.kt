package com.besha.shinobihub.feature.login.domain.usecase

import com.besha.shinobihub.core.domain.repository.AuthRepository
import com.besha.shinobihub.core.domain.util.DataError
import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.model.auth.RequestToken
import com.google.common.truth.Truth.assertThat
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Test

class LoginUseCaseTest {
    private val authRepository: AuthRepository = mockk()
    private val loginUseCase = LoginUseCase(authRepository)

    private val newToken = RequestToken(token = "new", expiresAt = "2026-12-09 12:00:00 UTC")
    private val validatedToken = RequestToken(token = "validated", expiresAt = "2026-12-09 12:00:00 UTC")

    @Test
    fun `creates the session from the validated token`() =
        runTest {
            coEvery { authRepository.createRequestToken() } returns DataResult.Success(newToken)
            coEvery { authRepository.validateWithLogin("user", "pass", "new") } returns DataResult.Success(validatedToken)
            coEvery { authRepository.createSession("validated") } returns DataResult.Success(Unit)

            assertThat(loginUseCase("user", "pass")).isEqualTo(DataResult.Success(Unit))
            coVerify { authRepository.createSession("validated") }
        }

    @Test
    fun `stops when the token request fails`() =
        runTest {
            val error = DataError.Network.UNKNOWN
            coEvery { authRepository.createRequestToken() } returns DataResult.Error(error)

            val result = loginUseCase("user", "pass")

            assertThat((result as DataResult.Error).error).isEqualTo(error)
            coVerify(exactly = 0) { authRepository.validateWithLogin(any(), any(), any()) }
            coVerify(exactly = 0) { authRepository.createSession(any()) }
        }

    @Test
    fun `does not create a session when the credentials are rejected`() =
        runTest {
            val error = DataError.Network.UNKNOWN
            coEvery { authRepository.createRequestToken() } returns DataResult.Success(newToken)
            coEvery { authRepository.validateWithLogin("user", "wrong", "new") } returns DataResult.Error(error)

            val result = loginUseCase("user", "wrong")

            assertThat((result as DataResult.Error).error).isEqualTo(error)
            coVerify(exactly = 0) { authRepository.createSession(any()) }
        }
}
