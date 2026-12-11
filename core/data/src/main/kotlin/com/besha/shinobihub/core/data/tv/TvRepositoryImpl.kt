package com.besha.shinobihub.core.data.tv

import com.besha.shinobihub.core.data.media.toDomain
import com.besha.shinobihub.core.data.media.toMediaItems
import com.besha.shinobihub.core.data.media.toReviews
import com.besha.shinobihub.core.data.media.toTrailers
import com.besha.shinobihub.core.domain.repository.TvRepository
import com.besha.shinobihub.core.domain.util.map
import javax.inject.Inject

internal class TvRepositoryImpl @Inject constructor(
    private val remote: TvRemoteDataSource,
) : TvRepository {
    override suspend fun getOnTheAir(page: Int) = remote.getOnTheAir(page).map { it.toMediaItems() }

    override suspend fun getPopular(page: Int) = remote.getPopular(page).map { it.toMediaItems() }

    override suspend fun getTopRated(page: Int) = remote.getTopRated(page).map { it.toMediaItems() }

    override suspend fun getTrending(page: Int) = remote.getTrending(page).map { it.toMediaItems() }

    override suspend fun discover(genreId: String) = remote.discover(genreId).map { it.toMediaItems() }

    override suspend fun search(query: String, page: Int) = remote.search(query, page).map { it.toMediaItems() }

    override suspend fun getDetail(seriesId: Int) = remote.getDetail(seriesId).map { it.toDomain() }

    override suspend fun getTrailers(seriesId: Int) = remote.getVideos(seriesId).map { it.toTrailers() }

    override suspend fun getCredits(seriesId: Int) = remote.getCredits(seriesId).map { it.toDomain() }

    override suspend fun getSimilar(seriesId: Int) = remote.getSimilar(seriesId).map { it.toMediaItems() }

    override suspend fun getReviews(seriesId: Int) = remote.getReviews(seriesId).map { it.toReviews() }
}
