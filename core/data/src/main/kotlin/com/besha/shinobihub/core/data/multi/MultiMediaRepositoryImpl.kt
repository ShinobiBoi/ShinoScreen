package com.besha.shinobihub.core.data.multi

import com.besha.shinobihub.core.data.media.toMediaItems
import com.besha.shinobihub.core.domain.repository.MultiMediaRepository
import com.besha.shinobihub.core.domain.util.map
import javax.inject.Inject

internal class MultiMediaRepositoryImpl @Inject constructor(
    private val remote: MultiMediaRemoteDataSource,
) : MultiMediaRepository {
    override suspend fun getTrending(page: Int) = remote.getTrending(page).map { it.toMediaItems() }

    override suspend fun search(query: String, page: Int) = remote.search(query, page).map { it.toMediaItems() }
}
