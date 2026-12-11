package com.besha.shinobihub.core.data.person

import com.besha.shinobihub.core.data.media.toDomain
import com.besha.shinobihub.core.data.media.toMediaItems
import com.besha.shinobihub.core.domain.repository.PersonRepository
import com.besha.shinobihub.core.domain.util.map
import javax.inject.Inject

internal class PersonRepositoryImpl @Inject constructor(
    private val remote: PersonRemoteDataSource,
) : PersonRepository {
    override suspend fun getTrending(page: Int) = remote.getTrending(page).map { it.toMediaItems() }

    override suspend fun search(query: String, page: Int) = remote.search(query, page).map { it.toMediaItems() }

    override suspend fun getDetail(personId: Int) = remote.getDetail(personId).map { it.toDomain() }

    override suspend fun getCredits(personId: Int) = remote.getCombinedCredits(personId).map { it.toMediaItems() }
}
