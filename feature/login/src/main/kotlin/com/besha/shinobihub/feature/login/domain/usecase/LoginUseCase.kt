package com.besha.shinobihub.feature.login.domain.usecase

import com.besha.shinobihub.core.domain.repository.AuthRepository
import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.domain.util.EmptyResult
import javax.inject.Inject

/**
 * Signs in to TMDB: requests a fresh token, validates it with the user's credentials,
 * then creates the session (which the data layer stores). A fresh token per attempt means
 * it can never have expired.
 */
class LoginUseCase @Inject constructor(
    private val authRepository: AuthRepository,
) {
    suspend operator fun invoke(
        username: String,
        password: String,
    ): EmptyResult {
        val token =
            when (val result = authRepository.createRequestToken()) {
                is DataResult.Error -> return result
                is DataResult.Success -> result.data
            }

        val validated =
            when (val result = authRepository.validateWithLogin(username, password, token.token)) {
                is DataResult.Error -> return result
                is DataResult.Success -> result.data
            }

        return authRepository.createSession(validated.token)
    }
}
