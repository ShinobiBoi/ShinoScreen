package com.besha.shinobihub.feature.detail.domain.usecase

import com.besha.shinobihub.core.domain.repository.AccountRepository
import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.domain.util.unsupportedMediaType
import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.core.model.account.AccountStates
import javax.inject.Inject

/** Whether a movie or TV show is in the user's favourites and watchlist. */
class GetAccountStatesUseCase @Inject constructor(
    private val accountRepository: AccountRepository,
) {
    suspend operator fun invoke(mediaType: MediaType, id: Int): DataResult<AccountStates> =
        when (mediaType) {
            MediaType.Movies -> accountRepository.getMovieStates(id)
            MediaType.Tv -> accountRepository.getTvStates(id)
            MediaType.All, MediaType.People -> unsupportedMediaType()
        }
}
