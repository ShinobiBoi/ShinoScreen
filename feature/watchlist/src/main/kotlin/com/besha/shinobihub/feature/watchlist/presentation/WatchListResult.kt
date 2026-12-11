package com.besha.shinobihub.feature.watchlist.presentation

import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.core.ui.mvi.MediaViewState
import com.besha.shinobihub.core.ui.mvi.Result

sealed class WatchListResult : Result<WatchListViewState> {
    data class MediaLoaded(val media: MediaViewState) : WatchListResult() {
        override fun reduce(
            defaultState: WatchListViewState,
            oldState: WatchListViewState,
        ): WatchListViewState {
            return oldState.copy(
                media = media,
            )
        }
    }

    data class ChangeMediaType(val mediaType: MediaType) : WatchListResult() {
        override fun reduce(
            defaultState: WatchListViewState,
            oldState: WatchListViewState,
        ): WatchListViewState {
            return oldState.copy(
                mediaType = mediaType,
            )
        }
    }
}
