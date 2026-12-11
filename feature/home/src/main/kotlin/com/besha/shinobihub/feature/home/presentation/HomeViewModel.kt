package com.besha.shinobihub.feature.home.presentation

import com.besha.shinobihub.core.ui.mvi.toViewState
import com.besha.shinobihub.core.ui.mvi.toListViewState
import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.core.domain.usecase.*
import com.besha.shinobihub.core.ui.mvi.CommonViewState
import com.besha.shinobihub.core.ui.mvi.MVIBaseViewModel
import com.besha.shinobihub.core.ui.mvi.MediaViewState
import com.besha.shinobihub.feature.home.domain.usecase.*
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.FlowCollector
import kotlinx.coroutines.flow.flow

@HiltViewModel
class HomeViewModel
    @Inject
    constructor(
        private val getTrendingUseCase: GetTrendingUseCase,
        private val getPopularUseCase: GetPopularUseCase,
        private val getTopRatedUseCase: GetTopRatedUseCase,
        private val getUpComingMoviesUseCase: GetUpComingMoviesUseCase,
        private val getOnTheAirTvUseCase: GetOnTheAirTvUseCase,
        private val getAccountUseCase: GetAccountUseCase,
    ) : MVIBaseViewModel<HomeAction, HomeResult, HomeViewState>() {
        override val defaultViewState: HomeViewState
            get() = HomeViewState()

        override fun handleAction(action: HomeAction): Flow<HomeResult> =
            flow {
                when (action) {
                    is HomeAction.ChangeMediaType -> {
                        emit(HomeResult.Type(CommonViewState(data = action.type)))
                    }

                    is HomeAction.GetTrendingAll -> {
                        handleGetTrendingAll(this)
                    }

                    is HomeAction.GetTrendingMovies -> {
                        handleGetTrendingMovies(this)
                    }

                    is HomeAction.GetTrendingTv -> {
                        handleGetTrendingTv(this)
                    }

                    is HomeAction.GetTrendingPeople -> {
                        handleGetTrendingPeople(this)
                    }

                    is HomeAction.GetPopularMovies -> {
                        handleGetPopularMovies(this)
                    }

                    is HomeAction.GetTopRatedMovies -> {
                        handleGetTopRatedMovies(this)
                    }

                    is HomeAction.GetUpComingMovies -> {
                        handleGetUpComingMovies(this)
                    }

                    is HomeAction.GetOnTheAirTv -> {
                        handleGetOnTheAirTv(this)
                    }

                    is HomeAction.GetPopularTv -> {
                        handleGetPopularTv(this)
                    }

                    is HomeAction.GetTopRatedTv -> {
                        handleGetTopRatedTv(this)
                    }

                    is HomeAction.GetAccount -> {
                        handleGetAccount(this)
                    }
                }
            }

        private suspend fun handleGetAccount(flowCollector: FlowCollector<HomeResult>) {
            flowCollector.emit(HomeResult.AccountedLoaded(getAccountUseCase().toViewState()))
        }

        // ---------------------
        // Trending Handlers
        // ---------------------

        private suspend fun handleGetTrendingAll(flowCollector: FlowCollector<HomeResult>) {
            flowCollector.emit(HomeResult.TrendingAllLoaded(MediaViewState(isLoading = true)))
            flowCollector.emit(HomeResult.TrendingAllLoaded(getTrendingUseCase(MediaType.All, 1).toListViewState()))
        }

        private suspend fun handleGetTrendingMovies(flowCollector: FlowCollector<HomeResult>) {
            flowCollector.emit(HomeResult.TrendingMoviesLoaded(MediaViewState(isLoading = true)))
            flowCollector.emit(HomeResult.TrendingMoviesLoaded(getTrendingUseCase(MediaType.Movies, 1).toListViewState()))
        }

        private suspend fun handleGetTrendingTv(flowCollector: FlowCollector<HomeResult>) {
            flowCollector.emit(HomeResult.TrendingTvLoaded(MediaViewState(isLoading = true)))
            flowCollector.emit(HomeResult.TrendingTvLoaded(getTrendingUseCase(MediaType.Tv, 1).toListViewState()))
        }

        private suspend fun handleGetTrendingPeople(flowCollector: FlowCollector<HomeResult>) {
            flowCollector.emit(HomeResult.TrendingPeopleLoaded(MediaViewState(isLoading = true)))
            flowCollector.emit(HomeResult.TrendingPeopleLoaded(getTrendingUseCase(MediaType.People, 1).toListViewState()))
        }

        // ---------------------
        // Movies Handlers
        // ---------------------

        private suspend fun handleGetPopularMovies(flowCollector: FlowCollector<HomeResult>) {
            flowCollector.emit(HomeResult.PopularMoviesLoaded(MediaViewState(isLoading = true)))
            flowCollector.emit(HomeResult.PopularMoviesLoaded(getPopularUseCase(MediaType.Movies, 1).toListViewState()))
        }

        private suspend fun handleGetTopRatedMovies(flowCollector: FlowCollector<HomeResult>) {
            flowCollector.emit(HomeResult.TopRatedMoviesLoaded(MediaViewState(isLoading = true)))
            flowCollector.emit(HomeResult.TopRatedMoviesLoaded(getTopRatedUseCase(MediaType.Movies, 1).toListViewState()))
        }

        private suspend fun handleGetUpComingMovies(flowCollector: FlowCollector<HomeResult>) {
            flowCollector.emit(HomeResult.UpComingMoviesLoaded(MediaViewState(isLoading = true)))
            flowCollector.emit(HomeResult.UpComingMoviesLoaded(getUpComingMoviesUseCase(1).toListViewState()))
        }

        // ---------------------
        // TV Handlers
        // ---------------------

        private suspend fun handleGetOnTheAirTv(flowCollector: FlowCollector<HomeResult>) {
            flowCollector.emit(HomeResult.OnTheAirTvLoaded(MediaViewState(isLoading = true)))
            flowCollector.emit(HomeResult.OnTheAirTvLoaded(getOnTheAirTvUseCase(1).toListViewState()))
        }

        private suspend fun handleGetPopularTv(flowCollector: FlowCollector<HomeResult>) {
            flowCollector.emit(HomeResult.PopularTvLoaded(MediaViewState(isLoading = true)))
            flowCollector.emit(HomeResult.PopularTvLoaded(getPopularUseCase(MediaType.Tv, 1).toListViewState()))
        }

        private suspend fun handleGetTopRatedTv(flowCollector: FlowCollector<HomeResult>) {
            flowCollector.emit(HomeResult.TopRatedTvLoaded(MediaViewState(isLoading = true)))
            flowCollector.emit(HomeResult.TopRatedTvLoaded(getTopRatedUseCase(MediaType.Tv, 1).toListViewState()))
        }
    }
