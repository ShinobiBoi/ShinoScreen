package com.besha.shinobihub.feature.home.domain.usecase

import com.besha.shinobihub.core.domain.repository.TvRepository
import javax.inject.Inject

class GetOnTheAirTvUseCase
    @Inject
    constructor(private val repository: TvRepository) {
        suspend operator fun invoke(page: Int) = repository.getOnTheAir(page)
    }
