package com.besha.shinobihub.feature.home.domain.usecase

import com.besha.shinobihub.core.domain.repository.MovieRepository
import com.besha.shinobihub.core.domain.repository.TvRepository
import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.domain.util.unsupportedMediaType
import com.besha.shinobihub.core.model.MediaItem
import com.besha.shinobihub.core.model.MediaType
import javax.inject.Inject

/** Popular movies or TV shows. */
class GetPopularUseCase @Inject constructor(
    private val movieRepository: MovieRepository,
    private val tvRepository: TvRepository,
) {
    suspend operator fun invoke(mediaType: MediaType, page: Int = 1): DataResult<List<MediaItem>> =
        when (mediaType) {
            MediaType.Movies -> movieRepository.getPopular(page)
            MediaType.Tv -> tvRepository.getPopular(page)
            MediaType.All, MediaType.People -> unsupportedMediaType()
        }
}
