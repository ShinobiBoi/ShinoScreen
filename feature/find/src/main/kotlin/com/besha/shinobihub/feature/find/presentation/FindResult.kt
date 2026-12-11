package com.besha.shinobihub.feature.find.presentation

import com.besha.shinobihub.core.model.Genre
import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.core.ui.mvi.CommonViewState
import com.besha.shinobihub.core.ui.mvi.MediaViewState
import com.besha.shinobihub.core.ui.mvi.Result

sealed class FindResult : Result<FindViewState> {
    data class GenreList(val state: CommonViewState<List<Genre>>) : FindResult() {
        override fun reduce(
            defaultState: FindViewState,
            oldState: FindViewState,
        ): FindViewState {
            return oldState.copy(
                genres = state,
            )
        }
    }

    data class Type(val state: MediaType) : FindResult() {
        override fun reduce(
            defaultState: FindViewState,
            oldState: FindViewState,
        ): FindViewState {
            return oldState.copy(
                mediaType = state,
            )
        }
    }

    data class QueryChanged(val state: CommonViewState<String>) : FindResult() {
        override fun reduce(
            defaultState: FindViewState,
            oldState: FindViewState,
        ): FindViewState {
            return oldState.copy(
                query = state,
            )
        }
    }

    data class MediaLoaded(val state: MediaViewState) : FindResult() {
        override fun reduce(
            defaultState: FindViewState,
            oldState: FindViewState,
        ): FindViewState {
            return oldState.copy(
                media = state,
            )
        }
    }
}
