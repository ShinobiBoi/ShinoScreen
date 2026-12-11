package com.besha.shinobihub.core.data.multi

import com.besha.shinobihub.core.data.media.MediaResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

internal interface MultiMediaApi {
    @GET("trending/all/week")
    suspend fun getTrending(@Query("page") page: Int): Response<MediaResponse>

    @GET("search/multi")
    suspend fun search(
        @Query("query") query: String,
        @Query("page") page: Int,
    ): Response<MediaResponse>
}
