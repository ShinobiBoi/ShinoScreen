package com.besha.shinobihub.feature.detail.domain.usecase

import com.besha.shinobihub.core.domain.repository.MovieRepository
import com.besha.shinobihub.core.domain.repository.TvRepository
import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.domain.util.unsupportedMediaType
import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.core.model.detail.Credits
import javax.inject.Inject

/** Cast and crew of a movie or TV show. */
class GetCreditsUseCase @Inject constructor(
    private val movieRepository: MovieRepository,
    private val tvRepository: TvRepository,
) {
    suspend operator fun invoke(mediaType: MediaType, id: Int): DataResult<Credits> =
        when (mediaType) {
            MediaType.Movies -> movieRepository.getCredits(id)
            MediaType.Tv -> tvRepository.getCredits(id)
            MediaType.All, MediaType.People -> unsupportedMediaType()
        }
}
