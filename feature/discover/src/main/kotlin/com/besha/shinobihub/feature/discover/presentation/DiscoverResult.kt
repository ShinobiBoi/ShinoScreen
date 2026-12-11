package com.besha.shinobihub.feature.discover.presentation

import com.besha.shinobihub.core.model.Genre
import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.core.ui.mvi.CommonViewState
import com.besha.shinobihub.core.ui.mvi.MediaViewState
import com.besha.shinobihub.core.ui.mvi.Result

sealed class DiscoverResult : Result<DiscoverViewState> {
    data class Loading(val state: Boolean) : DiscoverResult() {
        override fun reduce(
            defaultState: DiscoverViewState,
            oldState: DiscoverViewState,
        ): DiscoverViewState {
            return oldState.copy(
                isLoading = state,
            )
        }
    }

    data class GenreList(val state: CommonViewState<List<Genre>>) : DiscoverResult() {
        override fun reduce(
            defaultState: DiscoverViewState,
            oldState: DiscoverViewState,
        ): DiscoverViewState {
            return oldState.copy(
                genres = state,
            )
        }
    }

    data class Type(val state: MediaType) : DiscoverResult() {
        override fun reduce(
            defaultState: DiscoverViewState,
            oldState: DiscoverViewState,
        ): DiscoverViewState {
            return oldState.copy(
                mediaType = state,
            )
        }
    }

    data class MediaLoaded(val state: MediaViewState) : DiscoverResult() {
        override fun reduce(
            defaultState: DiscoverViewState,
            oldState: DiscoverViewState,
        ): DiscoverViewState {
            return oldState.copy(
                media = state,
            )
        }
    }
}
