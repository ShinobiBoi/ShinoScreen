package com.besha.shinobihub.core.domain.repository

import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.model.MediaItem

/** Lists that mix movies, TV shows and people in one result. */
interface MultiMediaRepository {
    suspend fun getTrending(page: Int): DataResult<List<MediaItem>>

    suspend fun search(query: String, page: Int): DataResult<List<MediaItem>>
}
