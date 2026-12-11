package com.besha.shinobihub.core.domain.repository

import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.model.Genre

interface GenreRepository {
    suspend fun getMovieGenres(): DataResult<List<Genre>>
}
