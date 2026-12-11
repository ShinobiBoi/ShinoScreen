package com.besha.shinobihub.core.domain.repository

import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.model.MediaItem
import com.besha.shinobihub.core.model.detail.Credits
import com.besha.shinobihub.core.model.detail.DetailMediaItem
import com.besha.shinobihub.core.model.detail.Review
import com.besha.shinobihub.core.model.detail.VideoItem

interface TvRepository {
    suspend fun getOnTheAir(page: Int): DataResult<List<MediaItem>>

    suspend fun getPopular(page: Int): DataResult<List<MediaItem>>

    suspend fun getTopRated(page: Int): DataResult<List<MediaItem>>

    suspend fun getTrending(page: Int): DataResult<List<MediaItem>>

    suspend fun discover(genreId: String): DataResult<List<MediaItem>>

    suspend fun search(query: String, page: Int): DataResult<List<MediaItem>>

    suspend fun getDetail(seriesId: Int): DataResult<DetailMediaItem>

    suspend fun getTrailers(seriesId: Int): DataResult<List<VideoItem>>

    suspend fun getCredits(seriesId: Int): DataResult<Credits>

    suspend fun getSimilar(seriesId: Int): DataResult<List<MediaItem>>

    suspend fun getReviews(seriesId: Int): DataResult<List<Review>>
}
