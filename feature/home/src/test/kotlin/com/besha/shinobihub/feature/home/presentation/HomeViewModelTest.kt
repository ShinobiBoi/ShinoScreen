package com.besha.shinobihub.feature.home.presentation

import app.cash.turbine.test
import com.besha.shinobihub.core.domain.usecase.GetAccountUseCase
import com.besha.shinobihub.core.domain.usecase.GetTrendingUseCase
import com.besha.shinobihub.core.domain.util.DataError
import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.model.MediaItem
import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.core.model.account.Account
import com.besha.shinobihub.core.testing.MainDispatcherRule
import com.besha.shinobihub.feature.home.domain.usecase.GetOnTheAirTvUseCase
import com.besha.shinobihub.feature.home.domain.usecase.GetPopularUseCase
import com.besha.shinobihub.feature.home.domain.usecase.GetTopRatedUseCase
import com.besha.shinobihub.feature.home.domain.usecase.GetUpComingMoviesUseCase
import com.google.common.truth.Truth.assertThat
import io.mockk.Runs
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val getTrendingUseCase: GetTrendingUseCase = mockk()
    private val getPopularUseCase: GetPopularUseCase = mockk()
    private val getTopRatedUseCase: GetTopRatedUseCase = mockk()
    private val getUpComingMoviesUseCase: GetUpComingMoviesUseCase = mockk()
    private val getOnTheAirTvUseCase: GetOnTheAirTvUseCase = mockk()
    private val getAccountUseCase: GetAccountUseCase = mockk()

    private lateinit var viewModel: HomeViewModel

    @Before
    fun setUp() {
        viewModel =
            HomeViewModel(
                getTrendingUseCase,
                getPopularUseCase,
                getTopRatedUseCase,
                getUpComingMoviesUseCase,
                getOnTheAirTvUseCase,
                getAccountUseCase,
            )
    }

    @Test
    fun `GetTrendingAll emits loading then success`() =
        runTest {
            val movies = listOf(MediaItem(id = 1, mediaType = MediaType.Movies))
            coEvery { getTrendingUseCase(MediaType.All, 1) } returns DataResult.Success(movies)

            viewModel.handleAction(HomeAction.GetTrendingAll).test {
                val loading = awaitItem() as HomeResult.TrendingAllLoaded
                assertThat(loading.state.isLoading).isTrue()

                val success = awaitItem() as HomeResult.TrendingAllLoaded
                assertThat(success.state.data).isEqualTo(movies)
                assertThat(success.state.isSuccess).isTrue()

                awaitComplete()
            }
            coVerify(exactly = 1) { getTrendingUseCase(MediaType.All, 1) }
        }

    @Test
    fun `GetTrendingAll emits error state when use case fails`() =
        runTest {
            val error = DataError.Network.UNKNOWN
            coEvery { getTrendingUseCase(MediaType.All, 1) } returns DataResult.Error(error)

            viewModel.handleAction(HomeAction.GetTrendingAll).test {
                awaitItem() // loading, not the focus of this test
                val result = awaitItem() as HomeResult.TrendingAllLoaded
                assertThat(result.state.error).isEqualTo(error)
                awaitComplete()
            }
        }

    @Test
    fun `GetTrendingAll emits empty state when there is no data`() =
        runTest {
            coEvery { getTrendingUseCase(MediaType.All, 1) } returns DataResult.Success(emptyList())

            viewModel.handleAction(HomeAction.GetTrendingAll).test {
                awaitItem() // loading
                val result = awaitItem() as HomeResult.TrendingAllLoaded
                assertThat(result.state.isEmpty).isTrue()
                awaitComplete()
            }
        }

    @Test
    fun `GetAccount emits success with the account`() =
        runTest {
            val account = Account(id = 42, username = "naruto")
            coEvery { getAccountUseCase() } returns DataResult.Success(account)

            viewModel.handleAction(HomeAction.GetAccount).test {
                val result = awaitItem() as HomeResult.AccountedLoaded
                assertThat(result.state.data).isEqualTo(account)
                awaitComplete()
            }
        }

    @Test
    fun `GetAccount emits error when not signed in`() =
        runTest {
            coEvery { getAccountUseCase() } returns DataResult.Error(DataError.Local.NOT_LOGGED_IN)

            viewModel.handleAction(HomeAction.GetAccount).test {
                val result = awaitItem() as HomeResult.AccountedLoaded
                assertThat(result.state.data).isEqualTo(null)
                assertThat(result.state.error).isEqualTo(DataError.Local.NOT_LOGGED_IN)
                awaitComplete()
            }
        }
}
