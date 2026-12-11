package com.besha.shinobihub.core.data.auth

import com.besha.shinobihub.core.model.auth.RequestToken

internal fun TokenResponse.toDomain() = RequestToken(token = requestToken, expiresAt = expiresAt)
