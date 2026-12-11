package com.besha.shinobihub.core.data.auth

import com.besha.shinobihub.core.data.network.safeApiCall
import javax.inject.Inject

internal class AuthRemoteDataSource @Inject constructor(
    private val api: AuthApi,
) {
    suspend fun createRequestToken() = safeApiCall { api.createRequestToken() }

    suspend fun validateWithLogin(body: LoginRequest) = safeApiCall { api.validateWithLogin(body) }

    suspend fun createSession(body: SessionRequest) = safeApiCall { api.createSession(body) }

    suspend fun deleteSession(body: DeleteSessionRequest) = safeApiCall { api.deleteSession(body) }
}
