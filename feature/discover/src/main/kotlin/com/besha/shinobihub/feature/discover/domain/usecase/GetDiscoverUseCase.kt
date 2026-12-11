package com.besha.shinobihub.feature.discover.domain.usecase

import com.besha.shinobihub.core.domain.repository.MovieRepository
import com.besha.shinobihub.core.domain.repository.TvRepository
import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.domain.util.unsupportedMediaType
import com.besha.shinobihub.core.model.MediaItem
import com.besha.shinobihub.core.model.MediaType
import javax.inject.Inject

/** Movies or TV shows in a genre. */
class GetDiscoverUseCase @Inject constructor(
    private val movieRepository: MovieRepository,
    private val tvRepository: TvRepository,
) {
    suspend operator fun invoke(mediaType: MediaType, genreId: String): DataResult<List<MediaItem>> =
        when (mediaType) {
            MediaType.Movies -> movieRepository.discover(genreId)
            MediaType.Tv -> tvRepository.discover(genreId)
            MediaType.All, MediaType.People -> unsupportedMediaType()
        }
}
