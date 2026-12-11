package com.besha.shinobihub.core.domain.usecase

import com.besha.shinobihub.core.domain.repository.GenreRepository
import javax.inject.Inject

class GetGenreListUseCase
    @Inject
    constructor(private val repository: GenreRepository) {
        suspend operator fun invoke() = repository.getMovieGenres()
    }
