package com.besha.shinobihub.core.data.person

import com.besha.shinobihub.core.data.media.DetailMediaItemDto
import com.besha.shinobihub.core.data.media.MediaResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

internal interface PersonApi {
    @GET("trending/person/week")
    suspend fun getTrending(@Query("page") page: Int): Response<MediaResponse>

    @GET("search/person")
    suspend fun search(
        @Query("query") query: String,
        @Query("page") page: Int,
    ): Response<MediaResponse>

    @GET("person/{id}")
    suspend fun getDetail(@Path("id") personId: Int): Response<DetailMediaItemDto>

    @GET("person/{id}/combined_credits")
    suspend fun getCombinedCredits(@Path("id") personId: Int): Response<MediaResponse>
}
