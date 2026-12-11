package com.besha.shinobihub.core.domain.repository

import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.domain.util.EmptyResult
import com.besha.shinobihub.core.model.auth.RequestToken

/** Signing in and out of TMDB. The session this creates is stored by the data layer. */
interface AuthRepository {
    suspend fun createRequestToken(): DataResult<RequestToken>

    suspend fun validateWithLogin(username: String, password: String, requestToken: String): DataResult<RequestToken>

    /** Exchanges a validated request token for a session and stores it. */
    suspend fun createSession(requestToken: String): EmptyResult

    /** Deletes the TMDB session, then forgets it on this device. Succeeds when nobody is signed in. */
    suspend fun logout(): EmptyResult
}
