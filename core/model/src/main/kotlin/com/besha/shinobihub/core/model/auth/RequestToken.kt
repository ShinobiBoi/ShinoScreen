package com.besha.shinobihub.core.model.auth

/** A TMDB request token, used once to sign in. [expiresAt] is TMDB's `yyyy-MM-dd HH:mm:ss z` timestamp. */
data class RequestToken(
    val token: String,
    val expiresAt: String,
)
