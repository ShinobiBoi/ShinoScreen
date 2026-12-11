package com.besha.shinobihub.core.data.movie

import com.besha.shinobihub.core.data.network.safeApiCall
import javax.inject.Inject

internal class MovieRemoteDataSource @Inject constructor(
    private val api: MovieApi,
) {
    suspend fun getPopular(page: Int) = safeApiCall { api.getPopular(page) }

    suspend fun getTopRated(page: Int) = safeApiCall { api.getTopRated(page) }

    suspend fun getUpcoming(page: Int) = safeApiCall { api.getUpcoming(page) }

    suspend fun getTrending(page: Int) = safeApiCall { api.getTrending(page) }

    suspend fun discover(genreId: String) = safeApiCall { api.discover(genreId) }

    suspend fun search(query: String, page: Int) = safeApiCall { api.search(query, page) }

    suspend fun getDetail(movieId: Int) = safeApiCall { api.getDetail(movieId) }

    suspend fun getVideos(movieId: Int) = safeApiCall { api.getVideos(movieId) }

    suspend fun getCredits(movieId: Int) = safeApiCall { api.getCredits(movieId) }

    suspend fun getSimilar(movieId: Int) = safeApiCall { api.getSimilar(movieId) }

    suspend fun getReviews(movieId: Int) = safeApiCall { api.getReviews(movieId) }
}
