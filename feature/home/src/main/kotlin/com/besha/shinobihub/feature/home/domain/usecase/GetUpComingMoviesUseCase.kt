package com.besha.shinobihub.feature.home.domain.usecase

import com.besha.shinobihub.core.domain.repository.MovieRepository
import javax.inject.Inject

class GetUpComingMoviesUseCase
    @Inject
    constructor(private val repository: MovieRepository) {
        suspend operator fun invoke(page: Int) = repository.getUpcoming(page)
    }
