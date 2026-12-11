package com.besha.shinobihub.core.domain.usecase

import com.besha.shinobihub.core.domain.repository.AccountRepository
import javax.inject.Inject

class GetAccountUseCase @Inject constructor(
    private val repository: AccountRepository,
) {
    suspend operator fun invoke() = repository.getAccount()
}
