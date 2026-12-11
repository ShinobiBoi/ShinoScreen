package com.besha.shinobihub.feature.detail.domain.usecase

import com.besha.shinobihub.core.domain.repository.AccountRepository
import com.besha.shinobihub.core.model.MediaType
import javax.inject.Inject

class ToggleFavoriteUseCase @Inject constructor(
    private val repository: AccountRepository,
) {
    suspend operator fun invoke(mediaId: Int, mediaType: MediaType, favorite: Boolean) = repository.setFavorite(mediaId, mediaType, favorite)
}
