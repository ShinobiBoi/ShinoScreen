package com.besha.shinobihub.core.data

import com.besha.shinobihub.core.data.account.MarkRequest
import com.besha.shinobihub.core.data.di.NetworkModule
import com.besha.shinobihub.core.data.media.DetailMediaItemDto
import com.besha.shinobihub.core.data.media.MediaResponse
import com.besha.shinobihub.core.data.media.VideoResponse
import com.besha.shinobihub.core.data.media.toDomain
import com.besha.shinobihub.core.data.media.toTrailers
import com.besha.shinobihub.core.data.network.safeApiCall
import com.besha.shinobihub.core.domain.util.DataError
import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.model.MediaType
import java.io.IOException
import kotlinx.coroutines.runBlocking
import okhttp3.MediaType.get as mediaType
import okhttp3.ResponseBody
import org.junit.Assert.assertEquals
import org.junit.Test
import retrofit2.Response

class TmdbParsingTest {
    private val json = NetworkModule.provideJson()

    @Test
    fun `person credits are read from cast like results`() {
        val response = json.decodeFromString<MediaResponse>("""{"id":1,"cast":[{"id":7,"title":"Heat","media_type":"movie"}],"crew":[]}""")
        assertEquals(listOf(7), response.mediaItems.map { it.id })
        assertEquals(MediaType.Movies, response.mediaItems.single().toDomain().mediaType)
    }

    @Test
    fun `unknown keys and nulls in a list response are tolerated`() {
        val response = json.decodeFromString<MediaResponse>("""{"page":1,"results":[{"id":3,"name":"Show","poster_path":null,"extra":{"a":1}}],"total_pages":null}""")
        val item = response.mediaItems.single().toDomain()
        assertEquals(MediaType.Tv, item.mediaType)
        assertEquals("", item.resolvedPoster)
    }

    @Test
    fun `numeric runtime and genres parse in details`() {
        val detail = json.decodeFromString<DetailMediaItemDto>("""{"id":9,"title":"Film","runtime":142,"genres":[{"id":18,"name":"Drama"}]}""").toDomain()
        assertEquals("142", detail.runtime)
        assertEquals("Drama", detail.genres?.single()?.name)
    }

    @Test
    fun `only YouTube trailers are kept`() {
        val videos =
            json.decodeFromString<VideoResponse>(
                """{"results":[{"key":"a","site":"YouTube","type":"Trailer"},{"key":"b","site":"Vimeo","type":"Trailer"},{"key":"c","site":"YouTube","type":"Teaser"}]}""",
            )
        assertEquals(listOf("a"), videos.toTrailers().map { it.key })
    }

    @Test
    fun `null optional fields are left out of request bodies`() {
        assertEquals("""{"media_type":"movie","media_id":5,"favorite":true}""", json.encodeToString(MarkRequest.serializer(), MarkRequest(mediaType = "movie", mediaId = 5, favorite = true)))
    }

    @Test
    fun `http codes and exceptions map to typed errors`() =
        runBlocking {
            fun error(code: Int) = Response.error<Unit>(code, ResponseBody.create(mediaType("application/json"), "{}"))
            assertEquals(DataResult.Error(DataError.Network.UNAUTHORIZED), safeApiCall { error(401) })
            assertEquals(DataResult.Error(DataError.Network.NOT_FOUND), safeApiCall { error(404) })
            assertEquals(DataResult.Error(DataError.Network.SERVER), safeApiCall { error(503) })
            assertEquals(DataResult.Error(DataError.Network.NO_INTERNET), safeApiCall<Unit> { throw IOException() })
        }
}
