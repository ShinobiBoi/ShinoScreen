package com.besha.shinobihub.core.data.auth

import com.besha.shinobihub.core.data.session.SessionLocalDataSource
import com.besha.shinobihub.core.domain.repository.AuthRepository
import com.besha.shinobihub.core.domain.util.DataError
import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.domain.util.EmptyResult
import com.besha.shinobihub.core.domain.util.asEmptyResult
import com.besha.shinobihub.core.domain.util.map
import com.besha.shinobihub.core.domain.util.onSuccess
import com.besha.shinobihub.core.model.auth.RequestToken
import javax.inject.Inject
import kotlinx.coroutines.flow.first

internal class AuthRepositoryImpl @Inject constructor(
    private val remote: AuthRemoteDataSource,
    private val session: SessionLocalDataSource,
) : AuthRepository {
    override suspend fun createRequestToken(): DataResult<RequestToken> =
        remote.createRequestToken().map { it.toDomain() }

    override suspend fun validateWithLogin(
        username: String,
        password: String,
        requestToken: String,
    ): DataResult<RequestToken> =
        remote.validateWithLogin(LoginRequest(username, password, requestToken)).map { it.toDomain() }

    override suspend fun createSession(requestToken: String): EmptyResult =
        when (val result = remote.createSession(SessionRequest(requestToken))) {
            is DataResult.Error -> result
            is DataResult.Success -> {
                val sessionId = result.data.sessionId
                if (sessionId.isNullOrEmpty()) {
                    DataResult.Error(DataError.Network.UNKNOWN)
                } else {
                    session.saveSessionId(sessionId)
                    DataResult.Success(Unit)
                }
            }
        }

    override suspend fun logout(): EmptyResult {
        val sessionId = session.sessionId.first()
        if (sessionId.isNullOrEmpty()) {
            session.clearSession()
            return DataResult.Success(Unit)
        }
        return remote.deleteSession(DeleteSessionRequest(sessionId))
            .onSuccess { session.clearSession() }
            .asEmptyResult()
    }
}
