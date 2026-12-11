package com.besha.shinobihub.core.data.account

import com.besha.shinobihub.core.data.media.MediaResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

internal interface AccountApi {
    @GET("account")
    suspend fun getAccount(@Query("session_id") sessionId: String): Response<AccountResponse>

    @GET("account/{account_id}/favorite/movies")
    suspend fun getFavoriteMovies(
        @Path("account_id") accountId: Int,
        @Query("session_id") sessionId: String,
    ): Response<MediaResponse>

    @GET("account/{account_id}/favorite/tv")
    suspend fun getFavoriteTv(
        @Path("account_id") accountId: Int,
        @Query("session_id") sessionId: String,
    ): Response<MediaResponse>

    @GET("account/{account_id}/watchlist/movies")
    suspend fun getWatchlistMovies(
        @Path("account_id") accountId: Int,
        @Query("session_id") sessionId: String,
    ): Response<MediaResponse>

    @GET("account/{account_id}/watchlist/tv")
    suspend fun getWatchlistTv(
        @Path("account_id") accountId: Int,
        @Query("session_id") sessionId: String,
    ): Response<MediaResponse>

    @GET("movie/{movie_id}/account_states")
    suspend fun getMovieStates(
        @Path("movie_id") movieId: Int,
        @Query("session_id") sessionId: String,
    ): Response<AccountStatesResponse>

    @GET("tv/{series_id}/account_states")
    suspend fun getTvStates(
        @Path("series_id") seriesId: Int,
        @Query("session_id") sessionId: String,
    ): Response<AccountStatesResponse>

    @POST("account/{account_id}/favorite")
    suspend fun markFavorite(
        @Path("account_id") accountId: Int,
        @Query("session_id") sessionId: String,
        @Body body: MarkRequest,
    ): Response<MarkResponse>

    @POST("account/{account_id}/watchlist")
    suspend fun markWatchlist(
        @Path("account_id") accountId: Int,
        @Query("session_id") sessionId: String,
        @Body body: MarkRequest,
    ): Response<MarkResponse>
}
