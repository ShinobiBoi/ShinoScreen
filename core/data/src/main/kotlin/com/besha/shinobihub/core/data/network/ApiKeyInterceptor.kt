package com.besha.shinobihub.core.data.network

import com.besha.shinobihub.core.data.BuildConfig
import javax.inject.Inject
import okhttp3.Interceptor
import okhttp3.Response

/** Adds the TMDB `api_key` query parameter to every request. */
internal class ApiKeyInterceptor @Inject constructor() : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val url = request.url().newBuilder()
            .addQueryParameter("api_key", BuildConfig.API_KEY)
            .build()
        return chain.proceed(request.newBuilder().url(url).build())
    }
}
