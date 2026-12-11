package com.besha.shinobihub.core.domain.repository

import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.model.MediaItem
import com.besha.shinobihub.core.model.detail.DetailMediaItem

interface PersonRepository {
    suspend fun getTrending(page: Int): DataResult<List<MediaItem>>

    suspend fun search(query: String, page: Int): DataResult<List<MediaItem>>

    suspend fun getDetail(personId: Int): DataResult<DetailMediaItem>

    /** Movies and TV shows the person appeared in or worked on. */
    suspend fun getCredits(personId: Int): DataResult<List<MediaItem>>
}
