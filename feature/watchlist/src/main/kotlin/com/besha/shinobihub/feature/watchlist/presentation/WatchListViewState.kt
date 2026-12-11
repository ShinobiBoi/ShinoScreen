package com.besha.shinobihub.feature.watchlist.presentation

import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.core.ui.mvi.CommonViewState
import com.besha.shinobihub.core.ui.mvi.MediaViewState
import com.besha.shinobihub.core.ui.mvi.ViewState

data class WatchListViewState(
    val media: MediaViewState = CommonViewState(),
    val mediaType: MediaType = MediaType.Movies,
) : ViewState
