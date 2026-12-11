package com.besha.shinobihub.feature.detail.domain.usecase

import com.besha.shinobihub.core.domain.repository.PersonRepository
import javax.inject.Inject

class GetPeopleCreditsUseCase
    @Inject
    constructor(private val repository: PersonRepository) {
        suspend operator fun invoke(personId: Int) = repository.getCredits(personId)
    }
