package com.besha.shinobihub.core.data.auth

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/** The answer to both a new token request and validating a token with a login. */
@Serializable
internal data class TokenResponse(
    val success: Boolean = false,
    @SerialName("expires_at") val expiresAt: String,
    @SerialName("request_token") val requestToken: String,
)

@Serializable
internal data class LoginRequest(
    val username: String,
    val password: String,
    @SerialName("request_token") val requestToken: String,
)

@Serializable
internal data class SessionRequest(
    @SerialName("request_token") val requestToken: String,
)

@Serializable
internal data class SessionResponse(
    val success: Boolean = false,
    @SerialName("session_id") val sessionId: String? = null,
)

@Serializable
internal data class DeleteSessionRequest(
    @SerialName("session_id") val sessionId: String,
)
