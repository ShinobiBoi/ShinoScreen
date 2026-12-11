package com.besha.shinobihub.feature.discover.presentation

import com.besha.shinobihub.core.model.Genre
import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.core.ui.mvi.CommonViewState
import com.besha.shinobihub.core.ui.mvi.MediaViewState
import com.besha.shinobihub.core.ui.mvi.ViewState

data class DiscoverViewState(
    val genres: CommonViewState<List<Genre>> = CommonViewState(),
    val media: MediaViewState = CommonViewState(),
    val mediaType: MediaType = MediaType.Movies,
    val isLoading: Boolean = false,
) : ViewState
