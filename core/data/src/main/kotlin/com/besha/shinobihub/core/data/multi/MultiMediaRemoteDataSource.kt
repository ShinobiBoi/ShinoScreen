package com.besha.shinobihub.core.data.multi

import com.besha.shinobihub.core.data.network.safeApiCall
import javax.inject.Inject

internal class MultiMediaRemoteDataSource @Inject constructor(
    private val api: MultiMediaApi,
) {
    suspend fun getTrending(page: Int) = safeApiCall { api.getTrending(page) }

    suspend fun search(query: String, page: Int) = safeApiCall { api.search(query, page) }
}
