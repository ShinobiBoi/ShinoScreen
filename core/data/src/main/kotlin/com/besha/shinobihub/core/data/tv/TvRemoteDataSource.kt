package com.besha.shinobihub.core.data.tv

import com.besha.shinobihub.core.data.network.safeApiCall
import javax.inject.Inject

internal class TvRemoteDataSource @Inject constructor(
    private val api: TvApi,
) {
    suspend fun getOnTheAir(page: Int) = safeApiCall { api.getOnTheAir(page) }

    suspend fun getPopular(page: Int) = safeApiCall { api.getPopular(page) }

    suspend fun getTopRated(page: Int) = safeApiCall { api.getTopRated(page) }

    suspend fun getTrending(page: Int) = safeApiCall { api.getTrending(page) }

    suspend fun discover(genreId: String) = safeApiCall { api.discover(genreId) }

    suspend fun search(query: String, page: Int) = safeApiCall { api.search(query, page) }

    suspend fun getDetail(seriesId: Int) = safeApiCall { api.getDetail(seriesId) }

    suspend fun getVideos(seriesId: Int) = safeApiCall { api.getVideos(seriesId) }

    suspend fun getCredits(seriesId: Int) = safeApiCall { api.getCredits(seriesId) }

    suspend fun getSimilar(seriesId: Int) = safeApiCall { api.getSimilar(seriesId) }

    suspend fun getReviews(seriesId: Int) = safeApiCall { api.getReviews(seriesId) }
}
