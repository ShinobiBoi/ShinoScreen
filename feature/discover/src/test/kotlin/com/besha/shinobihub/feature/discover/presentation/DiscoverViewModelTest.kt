package com.besha.shinobihub.feature.discover.presentation

import app.cash.turbine.test
import com.besha.shinobihub.core.domain.usecase.GetGenreListUseCase
import com.besha.shinobihub.core.domain.util.DataError
import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.model.Genre
import com.besha.shinobihub.core.model.MediaItem
import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.core.testing.MainDispatcherRule
import com.besha.shinobihub.feature.discover.domain.usecase.GetDiscoverUseCase
import com.google.common.truth.Truth.assertThat
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class DiscoverViewModelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val getGenreListUseCase: GetGenreListUseCase = mockk()
    private val getDiscoverUseCase: GetDiscoverUseCase = mockk()

    private lateinit var viewModel: DiscoverViewModel

    @Before
    fun setUp() {
        viewModel =
            DiscoverViewModel(
                getGenreListUseCase,
                getDiscoverUseCase,
            )
    }

    // region GetGenreList Tests

    @Test
    fun `GetGenreList emits loading true, success result, then loading false`() =
        runTest {
            val genres = listOf(Genre(id = 1, name = "Action"))
            coEvery { getGenreListUseCase() } returns DataResult.Success(genres)

            viewModel.handleAction(DiscoverAction.GetGenreList).test {
                val loadingStart = awaitItem() as DiscoverResult.Loading
                assertThat(loadingStart.state).isTrue()

                val success = awaitItem() as DiscoverResult.GenreList
                assertThat(success.state.data).isEqualTo(genres)
                assertThat(success.state.isSuccess).isTrue()

                val loadingEnd = awaitItem() as DiscoverResult.Loading
                assertThat(loadingEnd.state).isFalse()

                awaitComplete()
            }
        }

    @Test
    fun `GetGenreList emits loading true, error result, then loading false`() =
        runTest {
            val exception = DataError.Network.UNKNOWN
            coEvery { getGenreListUseCase() } returns DataResult.Error(exception)

            viewModel.handleAction(DiscoverAction.GetGenreList).test {
                assertThat((awaitItem() as DiscoverResult.Loading).state).isTrue()

                val error = awaitItem() as DiscoverResult.GenreList
                assertThat(error.state.error).isEqualTo(exception)

                assertThat((awaitItem() as DiscoverResult.Loading).state).isFalse()
                awaitComplete()
            }
        }

    @Test
    fun `GetGenreList emits loading true, empty result, then loading false`() =
        runTest {
            coEvery { getGenreListUseCase() } returns DataResult.Success(emptyList())

            viewModel.handleAction(DiscoverAction.GetGenreList).test {
                assertThat((awaitItem() as DiscoverResult.Loading).state).isTrue()

                val empty = awaitItem() as DiscoverResult.GenreList
                assertThat(empty.state.isEmpty).isTrue()

                assertThat((awaitItem() as DiscoverResult.Loading).state).isFalse()
                awaitComplete()
            }
        }

    // endregion

    // region GetDiscoverMovie Tests

    @Test
    fun `GetDiscoverMovie emits loading true, success result, then loading false`() =
        runTest {
            val genreId = "28"
            val movies = listOf(MediaItem(id = 1, mediaType = MediaType.Movies))
            coEvery { getDiscoverUseCase(MediaType.Movies, genreId) } returns DataResult.Success(movies)

            viewModel.handleAction(DiscoverAction.GetDiscoverMovie(genreId)).test {
                assertThat((awaitItem() as DiscoverResult.Loading).state).isTrue()

                val result = awaitItem() as DiscoverResult.MediaLoaded
                assertThat(result.state.data).isEqualTo(movies)
                assertThat(result.state.isSuccess).isTrue()

                assertThat((awaitItem() as DiscoverResult.Loading).state).isFalse()
                awaitComplete()
            }
        }

    @Test
    fun `GetDiscoverMovie emits loading true, error result, then loading false`() =
        runTest {
            val genreId = "28"
            val exception = DataError.Network.UNKNOWN
            coEvery { getDiscoverUseCase(MediaType.Movies, genreId) } returns DataResult.Error(exception)

            viewModel.handleAction(DiscoverAction.GetDiscoverMovie(genreId)).test {
                assertThat((awaitItem() as DiscoverResult.Loading).state).isTrue()

                val result = awaitItem() as DiscoverResult.MediaLoaded
                assertThat(result.state.error).isEqualTo(exception)

                assertThat((awaitItem() as DiscoverResult.Loading).state).isFalse()
                awaitComplete()
            }
        }

    @Test
    fun `GetDiscoverMovie emits loading true, empty result, then loading false`() =
        runTest {
            val genreId = "28"
            coEvery { getDiscoverUseCase(MediaType.Movies, genreId) } returns DataResult.Success(emptyList())

            viewModel.handleAction(DiscoverAction.GetDiscoverMovie(genreId)).test {
                assertThat((awaitItem() as DiscoverResult.Loading).state).isTrue()

                val result = awaitItem() as DiscoverResult.MediaLoaded
                assertThat(result.state.isEmpty).isTrue()

                assertThat((awaitItem() as DiscoverResult.Loading).state).isFalse()
                awaitComplete()
            }
        }

    // endregion

    // region GetDiscoverTv Tests

    @Test
    fun `GetDiscoverTv emits loading true, success result, then loading false`() =
        runTest {
            val genreId = "18"
            val tvShows = listOf(MediaItem(id = 1, mediaType = MediaType.Tv))
            coEvery { getDiscoverUseCase(MediaType.Tv, genreId) } returns DataResult.Success(tvShows)

            viewModel.handleAction(DiscoverAction.GetDiscoverTv(genreId)).test {
                assertThat((awaitItem() as DiscoverResult.Loading).state).isTrue()

                val result = awaitItem() as DiscoverResult.MediaLoaded
                assertThat(result.state.data).isEqualTo(tvShows)
                assertThat(result.state.isSuccess).isTrue()

                assertThat((awaitItem() as DiscoverResult.Loading).state).isFalse()
                awaitComplete()
            }
        }

    @Test
    fun `GetDiscoverTv emits loading true, error result, then loading false`() =
        runTest {
            val genreId = "18"
            val exception = DataError.Network.UNKNOWN
            coEvery { getDiscoverUseCase(MediaType.Tv, genreId) } returns DataResult.Error(exception)

            viewModel.handleAction(DiscoverAction.GetDiscoverTv(genreId)).test {
                assertThat((awaitItem() as DiscoverResult.Loading).state).isTrue()

                val result = awaitItem() as DiscoverResult.MediaLoaded
                assertThat(result.state.error).isEqualTo(exception)

                assertThat((awaitItem() as DiscoverResult.Loading).state).isFalse()
                awaitComplete()
            }
        }

    // endregion

    @Test
    fun `ChangeMediaType emits Type result`() =
        runTest {
            val type = MediaType.Tv
            viewModel.handleAction(DiscoverAction.ChangeMediaType(type)).test {
                val result = awaitItem() as DiscoverResult.Type
                assertThat(result.state).isEqualTo(type)
                awaitComplete()
            }
        }
}
