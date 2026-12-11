package com.besha.shinobihub.core.data.person

import com.besha.shinobihub.core.data.network.safeApiCall
import javax.inject.Inject

internal class PersonRemoteDataSource @Inject constructor(
    private val api: PersonApi,
) {
    suspend fun getTrending(page: Int) = safeApiCall { api.getTrending(page) }

    suspend fun search(query: String, page: Int) = safeApiCall { api.search(query, page) }

    suspend fun getDetail(personId: Int) = safeApiCall { api.getDetail(personId) }

    suspend fun getCombinedCredits(personId: Int) = safeApiCall { api.getCombinedCredits(personId) }
}
