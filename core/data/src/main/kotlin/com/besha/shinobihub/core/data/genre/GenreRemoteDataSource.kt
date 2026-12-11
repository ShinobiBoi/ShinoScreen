package com.besha.shinobihub.core.data.genre

import com.besha.shinobihub.core.data.network.safeApiCall
import javax.inject.Inject

internal class GenreRemoteDataSource @Inject constructor(
    private val api: GenreApi,
) {
    suspend fun getMovieGenres() = safeApiCall { api.getMovieGenres() }
}
