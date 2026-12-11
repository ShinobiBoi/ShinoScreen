package com.besha.shinobihub.feature.detail.domain.usecase

import com.besha.shinobihub.core.domain.repository.MovieRepository
import com.besha.shinobihub.core.domain.repository.TvRepository
import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.domain.util.unsupportedMediaType
import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.core.model.detail.Review
import javax.inject.Inject

/** User reviews of a movie or TV show. */
class GetReviewsUseCase @Inject constructor(
    private val movieRepository: MovieRepository,
    private val tvRepository: TvRepository,
) {
    suspend operator fun invoke(mediaType: MediaType, id: Int): DataResult<List<Review>> =
        when (mediaType) {
            MediaType.Movies -> movieRepository.getReviews(id)
            MediaType.Tv -> tvRepository.getReviews(id)
            MediaType.All, MediaType.People -> unsupportedMediaType()
        }
}
