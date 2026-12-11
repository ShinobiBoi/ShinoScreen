package com.besha.shinobihub.core.domain.usecase

import com.besha.shinobihub.core.domain.repository.MovieRepository
import com.besha.shinobihub.core.domain.repository.MultiMediaRepository
import com.besha.shinobihub.core.domain.repository.PersonRepository
import com.besha.shinobihub.core.domain.repository.TvRepository
import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.model.MediaItem
import com.besha.shinobihub.core.model.MediaType
import javax.inject.Inject

/** This week's trending titles or people, or all of them mixed together. */
class GetTrendingUseCase @Inject constructor(
    private val multiMediaRepository: MultiMediaRepository,
    private val movieRepository: MovieRepository,
    private val tvRepository: TvRepository,
    private val personRepository: PersonRepository,
) {
    suspend operator fun invoke(mediaType: MediaType, page: Int = 1): DataResult<List<MediaItem>> =
        when (mediaType) {
            MediaType.All -> multiMediaRepository.getTrending(page)
            MediaType.Movies -> movieRepository.getTrending(page)
            MediaType.Tv -> tvRepository.getTrending(page)
            MediaType.People -> personRepository.getTrending(page)
        }
}
