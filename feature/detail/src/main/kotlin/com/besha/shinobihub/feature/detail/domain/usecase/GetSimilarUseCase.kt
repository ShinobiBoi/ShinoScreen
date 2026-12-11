package com.besha.shinobihub.feature.detail.domain.usecase

import com.besha.shinobihub.core.domain.repository.MovieRepository
import com.besha.shinobihub.core.domain.repository.TvRepository
import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.domain.util.unsupportedMediaType
import com.besha.shinobihub.core.model.MediaItem
import com.besha.shinobihub.core.model.MediaType
import javax.inject.Inject

/** Titles similar to a movie or TV show. */
class GetSimilarUseCase @Inject constructor(
    private val movieRepository: MovieRepository,
    private val tvRepository: TvRepository,
) {
    suspend operator fun invoke(mediaType: MediaType, id: Int): DataResult<List<MediaItem>> =
        when (mediaType) {
            MediaType.Movies -> movieRepository.getSimilar(id)
            MediaType.Tv -> tvRepository.getSimilar(id)
            MediaType.All, MediaType.People -> unsupportedMediaType()
        }
}
