package com.besha.shinobihub.core.data.genre

import com.besha.shinobihub.core.domain.repository.GenreRepository
import com.besha.shinobihub.core.domain.util.map
import javax.inject.Inject

internal class GenreRepositoryImpl @Inject constructor(
    private val remote: GenreRemoteDataSource,
) : GenreRepository {
    override suspend fun getMovieGenres() = remote.getMovieGenres().map { response -> response.genres.map { it.toDomain() } }
}
