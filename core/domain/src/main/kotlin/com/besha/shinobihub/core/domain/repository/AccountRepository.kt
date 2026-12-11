package com.besha.shinobihub.core.domain.repository

import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.domain.util.EmptyResult
import com.besha.shinobihub.core.model.MediaItem
import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.core.model.account.Account
import com.besha.shinobihub.core.model.account.AccountStates

/**
 * The signed-in user's TMDB account. Every call uses the stored session, and returns
 * [com.besha.shinobihub.core.domain.util.DataError.Local.NOT_LOGGED_IN] as its error when nobody is signed in.
 */
interface AccountRepository {
    suspend fun getAccount(): DataResult<Account>

    suspend fun getFavoriteMovies(): DataResult<List<MediaItem>>

    suspend fun getFavoriteTv(): DataResult<List<MediaItem>>

    suspend fun getWatchlistMovies(): DataResult<List<MediaItem>>

    suspend fun getWatchlistTv(): DataResult<List<MediaItem>>

    suspend fun getMovieStates(movieId: Int): DataResult<AccountStates>

    suspend fun getTvStates(seriesId: Int): DataResult<AccountStates>

    suspend fun setFavorite(mediaId: Int, mediaType: MediaType, favorite: Boolean): EmptyResult

    suspend fun setWatchlist(mediaId: Int, mediaType: MediaType, inWatchlist: Boolean): EmptyResult
}
