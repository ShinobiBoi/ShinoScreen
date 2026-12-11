package com.besha.shinobihub.feature.favourite.domain.usecase

import com.besha.shinobihub.core.domain.repository.AccountRepository
import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.domain.util.unsupportedMediaType
import com.besha.shinobihub.core.model.MediaItem
import com.besha.shinobihub.core.model.MediaType
import javax.inject.Inject

/** The signed-in user's favourite movies or TV shows. */
class GetFavouritesUseCase @Inject constructor(
    private val accountRepository: AccountRepository,
) {
    suspend operator fun invoke(mediaType: MediaType): DataResult<List<MediaItem>> =
        when (mediaType) {
            MediaType.Movies -> accountRepository.getFavoriteMovies()
            MediaType.Tv -> accountRepository.getFavoriteTv()
            MediaType.All, MediaType.People -> unsupportedMediaType()
        }
}
