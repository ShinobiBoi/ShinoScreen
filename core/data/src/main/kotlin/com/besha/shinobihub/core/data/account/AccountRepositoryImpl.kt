package com.besha.shinobihub.core.data.account

import com.besha.shinobihub.core.data.media.toMediaItems
import com.besha.shinobihub.core.data.session.SessionLocalDataSource
import com.besha.shinobihub.core.domain.repository.AccountRepository
import com.besha.shinobihub.core.domain.util.DataError
import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.domain.util.EmptyResult
import com.besha.shinobihub.core.domain.util.asEmptyResult
import com.besha.shinobihub.core.domain.util.map
import com.besha.shinobihub.core.model.MediaItem
import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.core.model.account.Account
import com.besha.shinobihub.core.model.account.AccountStates
import javax.inject.Inject
import kotlinx.coroutines.flow.first

internal class AccountRepositoryImpl @Inject constructor(
    private val remote: AccountRemoteDataSource,
    private val session: SessionLocalDataSource,
) : AccountRepository {
    override suspend fun getAccount(): DataResult<Account> =
        withSession { sessionId ->
            val result = remote.getAccount(sessionId)
            if (result is DataResult.Success) result.data.id?.let { session.saveAccountId(it) }
            result.map { it.toDomain() }
        }

    override suspend fun getFavoriteMovies(): DataResult<List<MediaItem>> =
        withAccount { accountId, sessionId -> remote.getFavoriteMovies(accountId, sessionId).map { it.toMediaItems() } }

    override suspend fun getFavoriteTv(): DataResult<List<MediaItem>> =
        withAccount { accountId, sessionId -> remote.getFavoriteTv(accountId, sessionId).map { it.toMediaItems() } }

    override suspend fun getWatchlistMovies(): DataResult<List<MediaItem>> =
        withAccount { accountId, sessionId -> remote.getWatchlistMovies(accountId, sessionId).map { it.toMediaItems() } }

    override suspend fun getWatchlistTv(): DataResult<List<MediaItem>> =
        withAccount { accountId, sessionId -> remote.getWatchlistTv(accountId, sessionId).map { it.toMediaItems() } }

    override suspend fun getMovieStates(movieId: Int): DataResult<AccountStates> =
        withSession { sessionId -> remote.getMovieStates(movieId, sessionId).map { it.toDomain() } }

    override suspend fun getTvStates(seriesId: Int): DataResult<AccountStates> =
        withSession { sessionId -> remote.getTvStates(seriesId, sessionId).map { it.toDomain() } }

    override suspend fun setFavorite(
        mediaId: Int,
        mediaType: MediaType,
        favorite: Boolean,
    ): EmptyResult =
        withAccount { accountId, sessionId ->
            val body = MarkRequest(mediaType = mediaType.value, mediaId = mediaId, favorite = favorite)
            remote.markFavorite(accountId, sessionId, body).asEmptyResult()
        }

    override suspend fun setWatchlist(
        mediaId: Int,
        mediaType: MediaType,
        inWatchlist: Boolean,
    ): EmptyResult =
        withAccount { accountId, sessionId ->
            val body = MarkRequest(mediaType = mediaType.value, mediaId = mediaId, watchlist = inWatchlist)
            remote.markWatchlist(accountId, sessionId, body).asEmptyResult()
        }

    private suspend fun <T> withSession(block: suspend (sessionId: String) -> DataResult<T>): DataResult<T> {
        val sessionId = session.sessionId.first()
        if (sessionId.isNullOrEmpty()) return DataResult.Error(DataError.Local.NOT_LOGGED_IN)
        return block(sessionId)
    }

    /** The account id is stored after the first account lookup; look it up once if it isn't yet. */
    private suspend fun <T> withAccount(block: suspend (accountId: Int, sessionId: String) -> DataResult<T>): DataResult<T> =
        withSession { sessionId ->
            val storedId = session.accountId.first()
            if (storedId != null) return@withSession block(storedId, sessionId)

            when (val account = remote.getAccount(sessionId)) {
                is DataResult.Error -> account
                is DataResult.Success -> {
                    val accountId = account.data.id ?: return@withSession DataResult.Error(DataError.Local.NOT_LOGGED_IN)
                    session.saveAccountId(accountId)
                    block(accountId, sessionId)
                }
            }
        }
}
