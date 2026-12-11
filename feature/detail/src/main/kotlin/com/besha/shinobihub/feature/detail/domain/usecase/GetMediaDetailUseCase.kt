package com.besha.shinobihub.feature.detail.domain.usecase

import com.besha.shinobihub.core.domain.repository.MovieRepository
import com.besha.shinobihub.core.domain.repository.PersonRepository
import com.besha.shinobihub.core.domain.repository.TvRepository
import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.domain.util.unsupportedMediaType
import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.core.model.detail.DetailMediaItem
import javax.inject.Inject

/** The full details of a movie, TV show or person. */
class GetMediaDetailUseCase @Inject constructor(
    private val movieRepository: MovieRepository,
    private val tvRepository: TvRepository,
    private val personRepository: PersonRepository,
) {
    suspend operator fun invoke(mediaType: MediaType, id: Int): DataResult<DetailMediaItem> =
        when (mediaType) {
            MediaType.Movies -> movieRepository.getDetail(id)
            MediaType.Tv -> tvRepository.getDetail(id)
            MediaType.People -> personRepository.getDetail(id)
            MediaType.All -> unsupportedMediaType()
        }
}
