package com.besha.shinobihub.core.data.movie

import com.besha.shinobihub.core.data.media.DetailMediaItemDto
import com.besha.shinobihub.core.data.media.MediaResponse
import com.besha.shinobihub.core.data.media.ReviewResponse
import com.besha.shinobihub.core.data.media.VideoResponse
import com.besha.shinobihub.core.data.media.CreditsResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

internal interface MovieApi {
    @GET("movie/popular")
    suspend fun getPopular(@Query("page") page: Int): Response<MediaResponse>

    @GET("movie/top_rated")
    suspend fun getTopRated(@Query("page") page: Int): Response<MediaResponse>

    @GET("movie/upcoming")
    suspend fun getUpcoming(@Query("page") page: Int): Response<MediaResponse>

    @GET("trending/movie/week")
    suspend fun getTrending(@Query("page") page: Int): Response<MediaResponse>

    @GET("discover/movie")
    suspend fun discover(
        @Query("with_genres") genreId: String,
        @Query("page") page: Int = 1,
    ): Response<MediaResponse>

    @GET("search/movie")
    suspend fun search(
        @Query("query") query: String,
        @Query("page") page: Int,
    ): Response<MediaResponse>

    @GET("movie/{id}")
    suspend fun getDetail(@Path("id") movieId: Int): Response<DetailMediaItemDto>

    @GET("movie/{id}/videos")
    suspend fun getVideos(@Path("id") movieId: Int): Response<VideoResponse>

    @GET("movie/{id}/credits")
    suspend fun getCredits(@Path("id") movieId: Int): Response<CreditsResponse>

    @GET("movie/{id}/similar")
    suspend fun getSimilar(@Path("id") movieId: Int): Response<MediaResponse>

    @GET("movie/{id}/reviews")
    suspend fun getReviews(@Path("id") movieId: Int): Response<ReviewResponse>
}
