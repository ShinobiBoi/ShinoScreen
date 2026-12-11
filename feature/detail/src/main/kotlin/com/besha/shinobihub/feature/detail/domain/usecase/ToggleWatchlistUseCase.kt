package com.besha.shinobihub.feature.detail.domain.usecase

import com.besha.shinobihub.core.domain.repository.AccountRepository
import com.besha.shinobihub.core.model.MediaType
import javax.inject.Inject

class ToggleWatchlistUseCase @Inject constructor(
    private val repository: AccountRepository,
) {
    suspend operator fun invoke(mediaId: Int, mediaType: MediaType, inWatchlist: Boolean) = repository.setWatchlist(mediaId, mediaType, inWatchlist)
}
