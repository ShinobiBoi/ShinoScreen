package com.besha.shinobihub.feature.favourite.presentation

import app.cash.turbine.test
import com.besha.shinobihub.core.domain.util.DataError
import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.model.MediaItem
import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.core.testing.MainDispatcherRule
import com.besha.shinobihub.feature.favourite.domain.usecase.GetFavouritesUseCase
import com.google.common.truth.Truth.assertThat
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class FavouriteViewModelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val getFavouritesUseCase: GetFavouritesUseCase = mockk()

    private lateinit var viewModel: FavouriteViewModel

    @Before
    fun setUp() {
        viewModel =
            FavouriteViewModel(
                getFavouritesUseCase,
            )
    }

    // region GetMovieFavourite Tests

    @Test
    fun `GetMovieFavourite emits loading then success when signed in`() =
        runTest {
            val movies = listOf(MediaItem(id = 1, mediaType = MediaType.Movies))
            coEvery { getFavouritesUseCase(MediaType.Movies) } returns DataResult.Success(movies)

            viewModel.handleAction(FavouriteAction.GetMovieFavourite).test {
                val loading = awaitItem() as FavouriteResult.MediaLoaded
                assertThat(loading.media.isLoading).isTrue()

                val success = awaitItem() as FavouriteResult.MediaLoaded
                assertThat(success.media.data).isEqualTo(movies)
                assertThat(success.media.isSuccess).isTrue()

                awaitComplete()
            }
        }

    @Test
    fun `GetMovieFavourite emits loading then error when not signed in`() =
        runTest {
            coEvery { getFavouritesUseCase(MediaType.Movies) } returns DataResult.Error(DataError.Local.NOT_LOGGED_IN)


            viewModel.handleAction(FavouriteAction.GetMovieFavourite).test {
                val loading = awaitItem() as FavouriteResult.MediaLoaded
                assertThat(loading.media.isLoading).isTrue()

                val error = awaitItem() as FavouriteResult.MediaLoaded
                assertThat(error.media.error).isEqualTo(DataError.Local.NOT_LOGGED_IN)

                awaitComplete()
            }
        }

    @Test
    fun `GetMovieFavourite emits loading then empty when use case returns empty`() =
        runTest {
            coEvery { getFavouritesUseCase(MediaType.Movies) } returns DataResult.Success(emptyList())

            viewModel.handleAction(FavouriteAction.GetMovieFavourite).test {
                awaitItem() // loading
                val empty = awaitItem() as FavouriteResult.MediaLoaded
                assertThat(empty.media.isEmpty).isTrue()
                awaitComplete()
            }
        }

    @Test
    fun `GetMovieFavourite emits loading then error when use case returns error`() =
        runTest {
            val exception = DataError.Network.UNKNOWN
            coEvery { getFavouritesUseCase(MediaType.Movies) } returns DataResult.Error(exception)

            viewModel.handleAction(FavouriteAction.GetMovieFavourite).test {
                awaitItem() // loading
                val error = awaitItem() as FavouriteResult.MediaLoaded
                assertThat(error.media.error).isEqualTo(exception)
                awaitComplete()
            }
        }

    // endregion

    // region GetTvFavourite Tests

    @Test
    fun `GetTvFavourite emits loading then success when signed in`() =
        runTest {
            val tvSeries = listOf(MediaItem(id = 2, mediaType = MediaType.Tv))
            coEvery { getFavouritesUseCase(MediaType.Tv) } returns DataResult.Success(tvSeries)

            viewModel.handleAction(FavouriteAction.GetTvFavourite).test {
                val loading = awaitItem() as FavouriteResult.MediaLoaded
                assertThat(loading.media.isLoading).isTrue()

                val success = awaitItem() as FavouriteResult.MediaLoaded
                assertThat(success.media.data).isEqualTo(tvSeries)
                assertThat(success.media.isSuccess).isTrue()

                awaitComplete()
            }
        }

    @Test
    fun `GetTvFavourite emits loading then error when not signed in`() =
        runTest {
            coEvery { getFavouritesUseCase(MediaType.Tv) } returns DataResult.Error(DataError.Local.NOT_LOGGED_IN)


            viewModel.handleAction(FavouriteAction.GetTvFavourite).test {
                awaitItem() // loading
                val error = awaitItem() as FavouriteResult.MediaLoaded
                assertThat(error.media.error).isEqualTo(DataError.Local.NOT_LOGGED_IN)
                awaitComplete()
            }
        }

    @Test
    fun `GetTvFavourite emits loading then empty when use case returns empty`() =
        runTest {
            coEvery { getFavouritesUseCase(MediaType.Tv) } returns DataResult.Success(emptyList())

            viewModel.handleAction(FavouriteAction.GetTvFavourite).test {
                awaitItem() // loading
                val empty = awaitItem() as FavouriteResult.MediaLoaded
                assertThat(empty.media.isEmpty).isTrue()
                awaitComplete()
            }
        }

    @Test
    fun `GetTvFavourite emits loading then error when use case returns error`() =
        runTest {
            val exception = DataError.Network.UNKNOWN
            coEvery { getFavouritesUseCase(MediaType.Tv) } returns DataResult.Error(exception)

            viewModel.handleAction(FavouriteAction.GetTvFavourite).test {
                awaitItem() // loading
                val error = awaitItem() as FavouriteResult.MediaLoaded
                assertThat(error.media.error).isEqualTo(exception)
                awaitComplete()
            }
        }

    // endregion

    @Test
    fun `ChangeMediaType emits ChangeMediaType result`() =
        runTest {
            val mediaType = MediaType.Tv

            viewModel.handleAction(FavouriteAction.ChangeMediaType(mediaType)).test {
                val result = awaitItem() as FavouriteResult.ChangeMediaType
                assertThat(result.mediaType).isEqualTo(mediaType)
                awaitComplete()
            }
        }
}
