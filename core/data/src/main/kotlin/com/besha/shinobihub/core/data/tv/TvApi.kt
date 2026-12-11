package com.besha.shinobihub.core.data.tv

import com.besha.shinobihub.core.data.media.DetailMediaItemDto
import com.besha.shinobihub.core.data.media.MediaResponse
import com.besha.shinobihub.core.data.media.ReviewResponse
import com.besha.shinobihub.core.data.media.VideoResponse
import com.besha.shinobihub.core.data.media.CreditsResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

internal interface TvApi {
    @GET("tv/on_the_air")
    suspend fun getOnTheAir(@Query("page") page: Int): Response<MediaResponse>

    @GET("tv/popular")
    suspend fun getPopular(@Query("page") page: Int): Response<MediaResponse>

    @GET("tv/top_rated")
    suspend fun getTopRated(@Query("page") page: Int): Response<MediaResponse>

    @GET("trending/tv/week")
    suspend fun getTrending(@Query("page") page: Int): Response<MediaResponse>

    @GET("discover/tv")
    suspend fun discover(
        @Query("with_genres") genreId: String,
        @Query("page") page: Int = 1,
    ): Response<MediaResponse>

    @GET("search/tv")
    suspend fun search(
        @Query("query") query: String,
        @Query("page") page: Int,
    ): Response<MediaResponse>

    @GET("tv/{id}")
    suspend fun getDetail(@Path("id") seriesId: Int): Response<DetailMediaItemDto>

    @GET("tv/{id}/videos")
    suspend fun getVideos(@Path("id") seriesId: Int): Response<VideoResponse>

    @GET("tv/{id}/credits")
    suspend fun getCredits(@Path("id") seriesId: Int): Response<CreditsResponse>

    @GET("tv/{id}/similar")
    suspend fun getSimilar(@Path("id") seriesId: Int): Response<MediaResponse>

    @GET("tv/{id}/reviews")
    suspend fun getReviews(@Path("id") seriesId: Int): Response<ReviewResponse>
}
