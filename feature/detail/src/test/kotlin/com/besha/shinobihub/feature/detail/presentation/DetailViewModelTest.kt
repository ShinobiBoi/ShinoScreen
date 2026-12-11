package com.besha.shinobihub.feature.detail.presentation

import app.cash.turbine.test
import com.besha.shinobihub.core.domain.repository.SessionRepository
import com.besha.shinobihub.core.domain.util.DataError
import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.model.MediaItem
import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.core.model.account.AccountStates
import com.besha.shinobihub.core.model.detail.Credits
import com.besha.shinobihub.core.model.detail.DetailMediaItem
import com.besha.shinobihub.core.model.detail.Review
import com.besha.shinobihub.core.model.detail.VideoItem
import com.besha.shinobihub.core.testing.MainDispatcherRule
import com.besha.shinobihub.feature.detail.domain.usecase.GetMediaDetailUseCase
import com.besha.shinobihub.feature.detail.domain.usecase.GetAccountStatesUseCase
import com.besha.shinobihub.feature.detail.domain.usecase.GetCreditsUseCase
import com.besha.shinobihub.feature.detail.domain.usecase.GetReviewsUseCase
import com.besha.shinobihub.feature.detail.domain.usecase.GetTrailersUseCase
import com.besha.shinobihub.feature.detail.domain.usecase.GetSimilarUseCase
import com.besha.shinobihub.feature.detail.domain.usecase.GetPeopleCreditsUseCase
import com.besha.shinobihub.feature.detail.domain.usecase.ToggleFavoriteUseCase
import com.besha.shinobihub.feature.detail.domain.usecase.ToggleWatchlistUseCase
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
class DetailViewModelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val getMediaDetailUseCase: GetMediaDetailUseCase = mockk()
    private val getTrailersUseCase: GetTrailersUseCase = mockk()
    private val getCreditsUseCase: GetCreditsUseCase = mockk()
    private val getPeopleCreditsUseCase: GetPeopleCreditsUseCase = mockk()
    private val getSimilarUseCase: GetSimilarUseCase = mockk()
    private val getReviewsUseCase: GetReviewsUseCase = mockk()
    private val getAccountStatesUseCase: GetAccountStatesUseCase = mockk()
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase = mockk()
    private val toggleWatchlistUseCase: ToggleWatchlistUseCase = mockk()
    private val sessionManager: SessionRepository = mockk()

    private lateinit var viewModel: DetailViewModel

    @Before
    fun setUp() {
        viewModel =
            DetailViewModel(
                getMediaDetailUseCase,
                getTrailersUseCase,
                getCreditsUseCase,
                getPeopleCreditsUseCase,
                getSimilarUseCase,
                getReviewsUseCase,
                getAccountStatesUseCase,
                toggleFavoriteUseCase,
                toggleWatchlistUseCase,
                sessionManager,
            )
    }

    @Test
    fun `SwitchTab emits SwitchTab result`() =
        runTest {
            val tab = DetailTab.REVIEWS
            viewModel.handleAction(DetailActions.SwitchTab(tab)).test {
                val result = awaitItem() as DetailResults.SwitchTab
                assertThat(result.state.data).isEqualTo(tab)
                awaitComplete()
            }
        }

    @Test
    fun `GetDetailMovie emits loading then success`() =
        runTest {
            val movieId = 123
            val detailItem = mockk<DetailMediaItem>()
            coEvery { getMediaDetailUseCase(MediaType.Movies, movieId) } returns DataResult.Success(detailItem)

            viewModel.handleAction(DetailActions.GetDetailMovie(movieId)).test {
                assertThat((awaitItem() as DetailResults.Loading).state).isTrue()
                val result = awaitItem() as DetailResults.DetailMediaLoaded
                assertThat(result.state.data).isEqualTo(detailItem)
                assertThat((awaitItem() as DetailResults.Loading).state).isFalse()
                awaitComplete()
            }
        }

    @Test
    fun `GetMovieVideo emits loading then success`() =
        runTest {
            val movieId = 123
            val videos = listOf(VideoItem(id = "1", key = "key"))
            coEvery { getTrailersUseCase(MediaType.Movies, movieId) } returns DataResult.Success(videos)

            viewModel.handleAction(DetailActions.GetMovieVideo(movieId)).test {
                assertThat((awaitItem() as DetailResults.Loading).state).isTrue()
                val result = awaitItem() as DetailResults.VideoList
                assertThat(result.state.data).isEqualTo(videos)
                assertThat((awaitItem() as DetailResults.Loading).state).isFalse()
                awaitComplete()
            }
        }

    @Test
    fun `GetMovieCredits emits loading then success`() =
        runTest {
            val movieId = 123
            val credits = Credits(cast = emptyList(), crew = emptyList())
            coEvery { getCreditsUseCase(MediaType.Movies, movieId) } returns DataResult.Success(credits)

            viewModel.handleAction(DetailActions.GetMovieCredits(movieId)).test {
                assertThat((awaitItem() as DetailResults.Loading).state).isTrue()
                val result = awaitItem() as DetailResults.CreditsLoad
                assertThat(result.state.data).isEqualTo(credits)
                assertThat((awaitItem() as DetailResults.Loading).state).isFalse()
                awaitComplete()
            }
        }

    @Test
    fun `GetMovieSimilar emits loading then success`() =
        runTest {
            val movieId = 123
            val similar = listOf(MediaItem(id = 1, mediaType = MediaType.Movies))
            coEvery { getSimilarUseCase(MediaType.Movies, movieId) } returns DataResult.Success(similar)

            viewModel.handleAction(DetailActions.GetMovieSimilar(movieId)).test {
                assertThat((awaitItem() as DetailResults.Loading).state).isTrue()
                val result = awaitItem() as DetailResults.SimilarLoad
                assertThat(result.state.data).isEqualTo(similar)
                assertThat((awaitItem() as DetailResults.Loading).state).isFalse()
                awaitComplete()
            }
        }

    @Test
    fun `GetMovieReviews emits loading then success`() =
        runTest {
            val movieId = 123
            val reviews = listOf(Review(id = "1", author = "me"))
            coEvery { getReviewsUseCase(MediaType.Movies, movieId) } returns DataResult.Success(reviews)

            viewModel.handleAction(DetailActions.GetMovieReviews(movieId)).test {
                assertThat((awaitItem() as DetailResults.Loading).state).isTrue()
                val result = awaitItem() as DetailResults.ReviewsLoad
                assertThat(result.state.data).isEqualTo(reviews)
                assertThat((awaitItem() as DetailResults.Loading).state).isFalse()
                awaitComplete()
            }
        }

    @Test
    fun `GetMovieAccountState emits the account states`() =
        runTest {
            val movieId = 123
            val accountState = AccountStates(isFavorite = true, isInWatchlist = false)
            coEvery { getAccountStatesUseCase(MediaType.Movies, movieId) } returns DataResult.Success(accountState)

            viewModel.handleAction(DetailActions.GetMovieAccountState(movieId)).test {
                assertThat((awaitItem() as DetailResults.Loading).state).isTrue()
                val result = awaitItem() as DetailResults.AccountStateLoaded
                assertThat(result.favorite).isTrue()
                assertThat(result.watchlist).isFalse()
                assertThat((awaitItem() as DetailResults.Loading).state).isFalse()
                awaitComplete()
            }
        }

    @Test
    fun `ToggleFavorite emits ToggleFavoriteResult with code 1 for added`() =
        runTest {
            coEvery { toggleFavoriteUseCase(1, MediaType.Movies, true) } returns DataResult.Success(Unit)

            viewModel.handleAction(DetailActions.ToggleFavorite(1, MediaType.Movies, true)).test {
                assertThat((awaitItem() as DetailResults.ToggleFavoriteResult).isFavorite.isLoading).isTrue()
                val result = awaitItem() as DetailResults.ToggleFavoriteResult
                assertThat(result.isFavorite.data).isTrue()
                assertThat(result.code).isEqualTo(1)
                awaitComplete()
            }
        }

    @Test
    fun `ToggleWatchList emits ToggleWatchlistResult with code 1 for added`() =
        runTest {
            coEvery { toggleWatchlistUseCase(1, MediaType.Movies, true) } returns DataResult.Success(Unit)

            viewModel.handleAction(DetailActions.ToggleWatchList(1, MediaType.Movies, true)).test {
                assertThat((awaitItem() as DetailResults.ToggleWatchlistResult).isWatchlist.isLoading).isTrue()
                val result = awaitItem() as DetailResults.ToggleWatchlistResult
                assertThat(result.isWatchlist.data).isTrue()
                assertThat(result.code).isEqualTo(1)
                awaitComplete()
            }
        }

    @Test
    fun `GetLoginState emits whether someone is signed in`() =
        runTest {
            every { sessionManager.isLoggedIn } returns flowOf(true)

            viewModel.handleAction(DetailActions.GetLoginState).test {
                val result = awaitItem() as DetailResults.LoginStateLoaded
                assertThat(result.isLoggedIn).isTrue()
                awaitComplete()
            }
        }

    @Test
    fun `ResetToggleCode emits ToggleCodeResult with 0`() =
        runTest {
            viewModel.handleAction(DetailActions.ResetToggleCode).test {
                val result = awaitItem() as DetailResults.ToggleCodeResult
                assertThat(result.code).isEqualTo(0)
                awaitComplete()
            }
        }
}
