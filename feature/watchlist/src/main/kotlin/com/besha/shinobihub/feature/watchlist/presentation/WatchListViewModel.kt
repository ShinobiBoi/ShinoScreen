package com.besha.shinobihub.feature.watchlist.presentation

import com.besha.shinobihub.core.ui.mvi.toListViewState
import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.model.MediaItem
import com.besha.shinobihub.core.ui.mvi.MVIBaseViewModel
import com.besha.shinobihub.core.ui.mvi.MediaViewState
import com.besha.shinobihub.feature.watchlist.domain.usecase.GetWatchListUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.FlowCollector
import kotlinx.coroutines.flow.flow

@HiltViewModel
class WatchListViewModel
    @Inject
    constructor(
        private val getWatchListUseCase: GetWatchListUseCase,
    ) : MVIBaseViewModel<WatchListAction, WatchListResult, WatchListViewState>() {
        override val defaultViewState: WatchListViewState
            get() = WatchListViewState()

        override fun handleAction(action: WatchListAction): Flow<WatchListResult> =
            flow {
                when (action) {
                    is WatchListAction.GetMovieWatchList -> {
                        handleGetMediaWatchList(this) { getWatchListUseCase(MediaType.Movies) }
                    }
                    is WatchListAction.GetTvWatchList -> {
                        handleGetMediaWatchList(this) { getWatchListUseCase(MediaType.Tv) }
                    }
                    is WatchListAction.ChangeMediaType -> {
                        emit(WatchListResult.ChangeMediaType(action.mediaType))
                    }
                }
            }

        private suspend fun handleGetMediaWatchList(
            flowCollector: FlowCollector<WatchListResult>,
            getWatchListMedia: suspend () -> DataResult<List<MediaItem>>,
        ) {
            flowCollector.emit(WatchListResult.MediaLoaded(MediaViewState(isLoading = true)))
            flowCollector.emit(WatchListResult.MediaLoaded(getWatchListMedia().toListViewState()))
        }
    }
