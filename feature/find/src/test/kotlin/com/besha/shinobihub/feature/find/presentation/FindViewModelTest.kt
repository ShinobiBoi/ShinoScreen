package com.besha.shinobihub.feature.find.presentation

import app.cash.turbine.test
import com.besha.shinobihub.core.domain.usecase.GetGenreListUseCase
import com.besha.shinobihub.core.domain.usecase.GetTrendingUseCase
import com.besha.shinobihub.core.domain.util.DataError
import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.model.Genre
import com.besha.shinobihub.core.model.MediaItem
import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.core.testing.MainDispatcherRule
import com.besha.shinobihub.feature.find.domain.usecase.SearchUseCase
import com.google.common.truth.Truth.assertThat
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class FindViewModelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val getTrendingUseCase: GetTrendingUseCase = mockk()
    private val searchUseCase: SearchUseCase = mockk()
    private val getGenreListUseCase: GetGenreListUseCase = mockk()

    private lateinit var viewModel: FindViewModel

    @Before
    fun setUp() {
        viewModel =
            FindViewModel(
                getTrendingUseCase,
                searchUseCase,
                getGenreListUseCase,
            )
    }

    // region Genre Tests
    @Test
    fun `GetGenreList emits loading then success`() =
        runTest {
            val genres = listOf(Genre(id = 1, name = "Action"))
            coEvery { getGenreListUseCase() } returns DataResult.Success(genres)

            viewModel.handleAction(FindAction.GetGenreList).test {
                assertThat((awaitItem() as FindResult.GenreList).state.isLoading).isTrue()
                val result = awaitItem() as FindResult.GenreList
                assertThat(result.state.data).isEqualTo(genres)
                awaitComplete()
            }
        }

    @Test
    fun `GetGenreList emits loading then error`() =
        runTest {
            val error = DataError.Network.UNKNOWN
            coEvery { getGenreListUseCase() } returns DataResult.Error(error)

            viewModel.handleAction(FindAction.GetGenreList).test {
                assertThat((awaitItem() as FindResult.GenreList).state.isLoading).isTrue()
                val result = awaitItem() as FindResult.GenreList
                assertThat(result.state.error).isEqualTo(error)
                awaitComplete()
            }
        }

    // endregion

    // region Media Loading Tests (Trending & Search)
    @Test
    fun `GetTrendingAll emits loading then success when filter is empty`() =
        runTest {
            val items = listOf(MediaItem(id = 1, mediaType = MediaType.Movies))
            coEvery { getTrendingUseCase(MediaType.All, 1) } returns DataResult.Success(items)

            viewModel.handleAction(FindAction.GetTrendingAll(emptyList())).test {
                assertThat((awaitItem() as FindResult.MediaLoaded).state.isLoading).isTrue()

                val result = awaitItem() as FindResult.MediaLoaded
                assertThat(result.state.data).isEqualTo(items)
                assertThat(result.state.isSuccess).isTrue()
                awaitComplete()
            }
        }

    @Test
    fun `GetTrendingMovies emits loading then error when use case fails`() =
        runTest {
            val error = DataError.Network.UNKNOWN
            coEvery { getTrendingUseCase(MediaType.Movies, 1) } returns DataResult.Error(error)

            viewModel.handleAction(FindAction.GetTrendingMovies(emptyList())).test {
                assertThat((awaitItem() as FindResult.MediaLoaded).state.isLoading).isTrue()
                val result = awaitItem() as FindResult.MediaLoaded
                assertThat(result.state.error).isEqualTo(error)
                awaitComplete()
            }
        }

    @Test
    fun `SearchMovie with query emits loading then success`() =
        runTest {
            val query = "Inception"
            val items = listOf(MediaItem(id = 1, mediaType = MediaType.Movies))
            coEvery { searchUseCase(MediaType.Movies, query, 1) } returns DataResult.Success(items)

            viewModel.handleAction(FindAction.SearchMovie(query, emptyList())).test {
                assertThat((awaitItem() as FindResult.MediaLoaded).state.isLoading).isTrue()
                val result = awaitItem() as FindResult.MediaLoaded
                assertThat(result.state.data).isEqualTo(items)
                awaitComplete()
            }
        }

    @Test
    fun `GetTrendingPeople emits loading then success`() =
        runTest {
            val items = listOf(MediaItem(id = 1, mediaType = MediaType.People))
            coEvery { getTrendingUseCase(MediaType.People, 1) } returns DataResult.Success(items)

            viewModel.handleAction(FindAction.GetTrendingPeople(emptyList())).test {
                assertThat((awaitItem() as FindResult.MediaLoaded).state.isLoading).isTrue()
                val result = awaitItem() as FindResult.MediaLoaded
                assertThat(result.state.data).isEqualTo(items)
                awaitComplete()
            }
        }

    @Test
    fun `SearchMulti emits loading then empty result`() =
        runTest {
            val query = "RandomQuery"
            coEvery { searchUseCase(MediaType.All, query, 1) } returns DataResult.Success(emptyList())

            viewModel.handleAction(FindAction.SearchMulti(query, emptyList())).test {
                assertThat((awaitItem() as FindResult.MediaLoaded).state.isLoading).isTrue()
                val result = awaitItem() as FindResult.MediaLoaded
                assertThat(result.state.isEmpty).isTrue()
                awaitComplete()
            }
        }
    // endregion

    @Test
    fun `ChangeMediaType emits Type result`() =
        runTest {
            val type = MediaType.Tv
            viewModel.handleAction(FindAction.ChangeMediaType(type)).test {
                val result = awaitItem() as FindResult.Type
                assertThat(result.state).isEqualTo(type)
                awaitComplete()
            }
        }

    @Test
    fun `ChangeQuery emits QueryChanged result`() =
        runTest {
            val query = "Hello"
            viewModel.handleAction(FindAction.ChangeQuery(query)).test {
                val result = awaitItem() as FindResult.QueryChanged
                assertThat(result.state.data).isEqualTo(query)
                awaitComplete()
            }
        }
}
