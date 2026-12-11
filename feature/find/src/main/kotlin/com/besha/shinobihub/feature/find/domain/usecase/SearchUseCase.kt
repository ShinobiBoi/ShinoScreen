package com.besha.shinobihub.feature.find.domain.usecase

import com.besha.shinobihub.core.domain.repository.MovieRepository
import com.besha.shinobihub.core.domain.repository.MultiMediaRepository
import com.besha.shinobihub.core.domain.repository.PersonRepository
import com.besha.shinobihub.core.domain.repository.TvRepository
import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.model.MediaItem
import com.besha.shinobihub.core.model.MediaType
import javax.inject.Inject

/** Searches one kind of media, or all of them with [MediaType.All]. */
class SearchUseCase @Inject constructor(
    private val multiMediaRepository: MultiMediaRepository,
    private val movieRepository: MovieRepository,
    private val tvRepository: TvRepository,
    private val personRepository: PersonRepository,
) {
    suspend operator fun invoke(mediaType: MediaType, query: String, page: Int = 1): DataResult<List<MediaItem>> =
        when (mediaType) {
            MediaType.All -> multiMediaRepository.search(query, page)
            MediaType.Movies -> movieRepository.search(query, page)
            MediaType.Tv -> tvRepository.search(query, page)
            MediaType.People -> personRepository.search(query, page)
        }
}
