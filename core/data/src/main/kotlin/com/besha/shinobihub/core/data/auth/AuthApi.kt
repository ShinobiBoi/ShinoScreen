package com.besha.shinobihub.core.data.auth

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.HTTP
import retrofit2.http.POST

internal interface AuthApi {
    @GET("authentication/token/new")
    suspend fun createRequestToken(): Response<TokenResponse>

    @POST("authentication/token/validate_with_login")
    suspend fun validateWithLogin(@Body body: LoginRequest): Response<TokenResponse>

    @POST("authentication/session/new")
    suspend fun createSession(@Body body: SessionRequest): Response<SessionResponse>

    @HTTP(method = "DELETE", path = "authentication/session", hasBody = true)
    suspend fun deleteSession(@Body body: DeleteSessionRequest): Response<SessionResponse>
}
