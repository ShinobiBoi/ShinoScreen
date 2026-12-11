package com.besha.shinobihub.core.data.account

import com.besha.shinobihub.core.data.network.safeApiCall
import javax.inject.Inject

internal class AccountRemoteDataSource @Inject constructor(
    private val api: AccountApi,
) {
    suspend fun getAccount(sessionId: String) = safeApiCall { api.getAccount(sessionId) }

    suspend fun getFavoriteMovies(accountId: Int, sessionId: String) =
        safeApiCall { api.getFavoriteMovies(accountId, sessionId) }

    suspend fun getFavoriteTv(accountId: Int, sessionId: String) =
        safeApiCall { api.getFavoriteTv(accountId, sessionId) }

    suspend fun getWatchlistMovies(accountId: Int, sessionId: String) =
        safeApiCall { api.getWatchlistMovies(accountId, sessionId) }

    suspend fun getWatchlistTv(accountId: Int, sessionId: String) =
        safeApiCall { api.getWatchlistTv(accountId, sessionId) }

    suspend fun getMovieStates(movieId: Int, sessionId: String) =
        safeApiCall { api.getMovieStates(movieId, sessionId) }

    suspend fun getTvStates(seriesId: Int, sessionId: String) =
        safeApiCall { api.getTvStates(seriesId, sessionId) }

    suspend fun markFavorite(accountId: Int, sessionId: String, body: MarkRequest) =
        safeApiCall { api.markFavorite(accountId, sessionId, body) }

    suspend fun markWatchlist(accountId: Int, sessionId: String, body: MarkRequest) =
        safeApiCall { api.markWatchlist(accountId, sessionId, body) }
}
