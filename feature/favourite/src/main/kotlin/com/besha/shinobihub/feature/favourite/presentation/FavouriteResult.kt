package com.besha.shinobihub.feature.favourite.presentation

import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.core.ui.mvi.MediaViewState
import com.besha.shinobihub.core.ui.mvi.Result

sealed class FavouriteResult() : Result<FavouriteViewState> {
    data class MediaLoaded(val media: MediaViewState) : FavouriteResult() {
        override fun reduce(
            defaultState: FavouriteViewState,
            oldState: FavouriteViewState,
        ): FavouriteViewState {
            return oldState.copy(
                media = media,
            )
        }
    }

    data class ChangeMediaType(val mediaType: MediaType) : FavouriteResult() {
        override fun reduce(
            defaultState: FavouriteViewState,
            oldState: FavouriteViewState,
        ): FavouriteViewState {
            return oldState.copy(
                mediaType = mediaType,
            )
        }
    }
}
