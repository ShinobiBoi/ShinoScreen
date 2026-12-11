package com.besha.shinobihub.core.domain.repository

import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.model.MediaItem
import com.besha.shinobihub.core.model.detail.Credits
import com.besha.shinobihub.core.model.detail.DetailMediaItem
import com.besha.shinobihub.core.model.detail.Review
import com.besha.shinobihub.core.model.detail.VideoItem

interface MovieRepository {
    suspend fun getPopular(page: Int): DataResult<List<MediaItem>>

    suspend fun getTopRated(page: Int): DataResult<List<MediaItem>>

    suspend fun getUpcoming(page: Int): DataResult<List<MediaItem>>

    suspend fun getTrending(page: Int): DataResult<List<MediaItem>>

    suspend fun discover(genreId: String): DataResult<List<MediaItem>>

    suspend fun search(query: String, page: Int): DataResult<List<MediaItem>>

    suspend fun getDetail(movieId: Int): DataResult<DetailMediaItem>

    suspend fun getTrailers(movieId: Int): DataResult<List<VideoItem>>

    suspend fun getCredits(movieId: Int): DataResult<Credits>

    suspend fun getSimilar(movieId: Int): DataResult<List<MediaItem>>

    suspend fun getReviews(movieId: Int): DataResult<List<Review>>
}
