package com.besha.shinobihub.feature.find.presentation

import com.besha.shinobihub.core.model.Genre
import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.core.ui.mvi.CommonViewState
import com.besha.shinobihub.core.ui.mvi.MediaViewState
import com.besha.shinobihub.core.ui.mvi.ViewState

data class FindViewState(
    val genres: CommonViewState<List<Genre>> = CommonViewState(),
    val mediaType: MediaType = MediaType.All,
    val query: CommonViewState<String> = CommonViewState(data = ""),
    val media: MediaViewState = CommonViewState(),
) : ViewState
