package com.besha.shinobihub.feature.watchlist.presentation

import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.core.ui.mvi.Action

sealed class WatchListAction : Action {
    object GetMovieWatchList : WatchListAction()

    object GetTvWatchList : WatchListAction()

    data class ChangeMediaType(val mediaType: MediaType) : WatchListAction()
}
