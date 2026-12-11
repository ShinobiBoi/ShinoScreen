package com.besha.shinobihub.feature.detail.domain.usecase

import com.besha.shinobihub.core.domain.repository.MovieRepository
import com.besha.shinobihub.core.domain.repository.TvRepository
import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.domain.util.unsupportedMediaType
import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.core.model.detail.VideoItem
import javax.inject.Inject

/** Trailers for a movie or TV show. */
class GetTrailersUseCase @Inject constructor(
    private val movieRepository: MovieRepository,
    private val tvRepository: TvRepository,
) {
    suspend operator fun invoke(mediaType: MediaType, id: Int): DataResult<List<VideoItem>> =
        when (mediaType) {
            MediaType.Movies -> movieRepository.getTrailers(id)
            MediaType.Tv -> tvRepository.getTrailers(id)
            MediaType.All, MediaType.People -> unsupportedMediaType()
        }
}
