package com.besha.shinobihub.core.data.movie

import com.besha.shinobihub.core.data.media.toDomain
import com.besha.shinobihub.core.data.media.toMediaItems
import com.besha.shinobihub.core.data.media.toReviews
import com.besha.shinobihub.core.data.media.toTrailers
import com.besha.shinobihub.core.domain.repository.MovieRepository
import com.besha.shinobihub.core.domain.util.map
import javax.inject.Inject

internal class MovieRepositoryImpl @Inject constructor(
    private val remote: MovieRemoteDataSource,
) : MovieRepository {
    override suspend fun getPopular(page: Int) = remote.getPopular(page).map { it.toMediaItems() }

    override suspend fun getTopRated(page: Int) = remote.getTopRated(page).map { it.toMediaItems() }

    override suspend fun getUpcoming(page: Int) = remote.getUpcoming(page).map { it.toMediaItems() }

    override suspend fun getTrending(page: Int) = remote.getTrending(page).map { it.toMediaItems() }

    override suspend fun discover(genreId: String) = remote.discover(genreId).map { it.toMediaItems() }

    override suspend fun search(query: String, page: Int) = remote.search(query, page).map { it.toMediaItems() }

    override suspend fun getDetail(movieId: Int) = remote.getDetail(movieId).map { it.toDomain() }

    override suspend fun getTrailers(movieId: Int) = remote.getVideos(movieId).map { it.toTrailers() }

    override suspend fun getCredits(movieId: Int) = remote.getCredits(movieId).map { it.toDomain() }

    override suspend fun getSimilar(movieId: Int) = remote.getSimilar(movieId).map { it.toMediaItems() }

    override suspend fun getReviews(movieId: Int) = remote.getReviews(movieId).map { it.toReviews() }
}
