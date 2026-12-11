package com.besha.shinobihub.feature.detail.presentation

import com.besha.shinobihub.core.ui.mvi.toViewState
import com.besha.shinobihub.core.ui.mvi.toListViewState
import com.besha.shinobihub.core.domain.util.EmptyResult
import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.core.model.account.AccountStates
import com.besha.shinobihub.core.domain.repository.SessionRepository
import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.model.MediaItem
import com.besha.shinobihub.core.model.detail.Credits
import com.besha.shinobihub.core.model.detail.DetailMediaItem
import com.besha.shinobihub.core.model.detail.Review
import com.besha.shinobihub.core.model.detail.VideoItem
import com.besha.shinobihub.core.ui.mvi.CommonViewState
import com.besha.shinobihub.core.ui.mvi.MVIBaseViewModel
import com.besha.shinobihub.feature.detail.domain.usecase.GetMediaDetailUseCase
import com.besha.shinobihub.feature.detail.domain.usecase.GetAccountStatesUseCase
import com.besha.shinobihub.feature.detail.domain.usecase.GetCreditsUseCase
import com.besha.shinobihub.feature.detail.domain.usecase.GetReviewsUseCase
import com.besha.shinobihub.feature.detail.domain.usecase.GetTrailersUseCase
import com.besha.shinobihub.feature.detail.domain.usecase.GetSimilarUseCase
import com.besha.shinobihub.feature.detail.domain.usecase.GetPeopleCreditsUseCase
import com.besha.shinobihub.feature.detail.domain.usecase.ToggleFavoriteUseCase
import com.besha.shinobihub.feature.detail.domain.usecase.ToggleWatchlistUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.FlowCollector
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow

@HiltViewModel
class DetailViewModel
    @Inject
    constructor(
        private val getMediaDetailUseCase: GetMediaDetailUseCase,
        private val getTrailersUseCase: GetTrailersUseCase,
        private val getCreditsUseCase: GetCreditsUseCase,
        private val getPeopleCreditsUseCase: GetPeopleCreditsUseCase,
        private val getSimilarUseCase: GetSimilarUseCase,
        private val getReviewsUseCase: GetReviewsUseCase,
        private val getAccountStatesUseCase: GetAccountStatesUseCase,
        private val toggleFavoriteUseCase: ToggleFavoriteUseCase,
        private val toggleWatchlistUseCase: ToggleWatchlistUseCase,
        private val sessionManager: SessionRepository,
    ) : MVIBaseViewModel<DetailActions, DetailResults, DetailViewState>() {
        override val defaultViewState: DetailViewState
            get() = DetailViewState()

        override fun handleAction(action: DetailActions): Flow<DetailResults> =
            flow {
                when (action) {
                    is DetailActions.SwitchTab -> {
                        emit(DetailResults.SwitchTab(CommonViewState(data = action.tab)))
                    }

                    is DetailActions.GetDetailMovie -> {
                        handleGetDetailMovie(this) {
                            getMediaDetailUseCase(MediaType.Movies, action.movieId)
                        }
                    }
                    is DetailActions.GetDetailTv -> {
                        handleGetDetailMovie(this) {
                            getMediaDetailUseCase(MediaType.Tv, action.seriesId)
                        }
                    }
                    is DetailActions.GetDetailPerson -> {
                        handleGetDetailMovie(this) {
                            getMediaDetailUseCase(MediaType.People, action.personId)
                        }
                    }

                    is DetailActions.GetMovieVideo -> {
                        handleGetVideo(this) {
                            getTrailersUseCase(MediaType.Movies, action.movieId)
                        }
                    }

                    is DetailActions.GetTvVideo -> {
                        handleGetVideo(this) {
                            getTrailersUseCase(MediaType.Tv, action.seriesId)
                        }
                    }

                    is DetailActions.GetMovieCredits -> {
                        handleGetCredits(this) {
                            getCreditsUseCase(MediaType.Movies, action.movieId)
                        }
                    }

                    is DetailActions.GetTvCredits -> {
                        handleGetCredits(this) {
                            getCreditsUseCase(MediaType.Tv, action.seriesId)
                        }
                    }
                    is DetailActions.GetPeopleCredits -> {
                        handleGetPeopleCredits(this) {
                            getPeopleCreditsUseCase(action.personId)
                        }
                    }

                    is DetailActions.GetMovieSimilar -> {
                        handleGetSimilar(this) {
                            getSimilarUseCase(MediaType.Movies, action.movieId)
                        }
                    }

                    is DetailActions.GetTvSimilar -> {
                        handleGetSimilar(this) {
                            getSimilarUseCase(MediaType.Tv, action.seriesId)
                        }
                    }
                    is DetailActions.GetMovieReviews -> {
                        handleGetReviews(this) {
                            getReviewsUseCase(MediaType.Movies, action.movieId)
                        }
                    }

                    is DetailActions.GetTvReviews -> {
                        handleGetReviews(this) {
                            getReviewsUseCase(MediaType.Tv, action.seriesId)
                        }
                    }

                    is DetailActions.GetLoginState -> {
                        emit(DetailResults.LoginStateLoaded(sessionManager.isLoggedIn.first()))
                    }

                    is DetailActions.GetMovieAccountState -> {
                        handleGetAccountState(this) { getAccountStatesUseCase(MediaType.Movies, action.movieId) }
                    }

                    is DetailActions.GetTvAccountState -> {
                        handleGetAccountState(this) { getAccountStatesUseCase(MediaType.Tv, action.tvId) }
                    }

                    is DetailActions.ToggleFavorite -> {
                        handleToggleFavorite(this, action.favorite) {
                            toggleFavoriteUseCase(action.mediaId, action.mediaType, action.favorite)
                        }
                    }

                    is DetailActions.ToggleWatchList -> {
                        handleToggleWatchlist(this, action.inWatchlist) {
                            toggleWatchlistUseCase(action.mediaId, action.mediaType, action.inWatchlist)
                        }
                    }

                    DetailActions.ResetToggleCode -> {
                        emit(DetailResults.ToggleCodeResult(0))
                    }
                }
            }

        private suspend fun handleGetAccountState(
            flowCollector: FlowCollector<DetailResults>,
            getState: suspend () -> DataResult<AccountStates>,
        ) = withLoading(flowCollector) {
            // Not signed in, or the lookup failed: show both as off.
            val states = (getState() as? DataResult.Success)?.data
            flowCollector.emit(
                DetailResults.AccountStateLoaded(
                    favorite = states?.isFavorite == true,
                    watchlist = states?.isInWatchlist == true,
                ),
            )
        }

        private suspend fun handleToggleFavorite(
            flowCollector: FlowCollector<DetailResults>,
            favorite: Boolean,
            toggle: suspend () -> EmptyResult,
        ) {
            flowCollector.emit(DetailResults.ToggleFavoriteResult(CommonViewState(isLoading = true), 0))
            when (toggle()) {
                is DataResult.Success ->
                    flowCollector.emit(DetailResults.ToggleFavoriteResult(CommonViewState(data = favorite), favorite.toToggleCode()))
                is DataResult.Error -> flowCollector.emit(DetailResults.ToggleCodeResult(TOGGLE_FAILED))
            }
        }

        private suspend fun handleToggleWatchlist(
            flowCollector: FlowCollector<DetailResults>,
            inWatchlist: Boolean,
            toggle: suspend () -> EmptyResult,
        ) {
            flowCollector.emit(DetailResults.ToggleWatchlistResult(CommonViewState(isLoading = true), 0))
            when (toggle()) {
                is DataResult.Success ->
                    flowCollector.emit(DetailResults.ToggleWatchlistResult(CommonViewState(data = inWatchlist), inWatchlist.toToggleCode()))
                is DataResult.Error -> flowCollector.emit(DetailResults.ToggleCodeResult(TOGGLE_FAILED))
            }
        }

        private suspend fun handleGetPeopleCredits(
            flowCollector: FlowCollector<DetailResults>,
            getPeopleCredits: suspend () -> DataResult<List<MediaItem>>,
        ) = withLoading(flowCollector) {
            flowCollector.emit(DetailResults.PeopleCreditsLoad(getPeopleCredits().toListViewState()))
        }

        private suspend fun handleGetReviews(
            flowCollector: FlowCollector<DetailResults>,
            getReviews: suspend () -> DataResult<List<Review>>,
        ) = withLoading(flowCollector) {
            flowCollector.emit(DetailResults.ReviewsLoad(getReviews().toListViewState()))
        }

        private suspend fun handleGetSimilar(
            flowCollector: FlowCollector<DetailResults>,
            getSimilar: suspend () -> DataResult<List<MediaItem>>,
        ) = withLoading(flowCollector) {
            flowCollector.emit(DetailResults.SimilarLoad(getSimilar().toListViewState()))
        }

        private suspend fun handleGetCredits(
            flowCollector: FlowCollector<DetailResults>,
            getCredits: suspend () -> DataResult<Credits>,
        ) = withLoading(flowCollector) {
            flowCollector.emit(DetailResults.CreditsLoad(getCredits().toViewState()))
        }

        private suspend fun handleGetVideo(
            flowCollector: FlowCollector<DetailResults>,
            getVideo: suspend () -> DataResult<List<VideoItem>>,
        ) = withLoading(flowCollector) {
            flowCollector.emit(DetailResults.VideoList(getVideo().toListViewState()))
        }

        private suspend fun handleGetDetailMovie(
            flowCollector: FlowCollector<DetailResults>,
            getMediaItem: suspend () -> DataResult<DetailMediaItem>,
        ) = withLoading(flowCollector) {
            flowCollector.emit(DetailResults.DetailMediaLoaded(getMediaItem().toViewState()))
        }

        /** Shows the screen's loading indicator while [block] runs. */
        private suspend fun withLoading(
            flowCollector: FlowCollector<DetailResults>,
            block: suspend () -> Unit,
        ) {
            flowCollector.emit(DetailResults.Loading(true))
            block()
            flowCollector.emit(DetailResults.Loading(false))
        }
    }

// Codes the screen turns into a toast: the item was added to, or removed from, the list.
private const val TOGGLE_ADDED = 1
private const val TOGGLE_REMOVED = 13
private const val TOGGLE_FAILED = -1

private fun Boolean.toToggleCode() = if (this) TOGGLE_ADDED else TOGGLE_REMOVED
