package com.besha.shinobihub.feature.favourite.presentation

import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.core.ui.mvi.CommonViewState
import com.besha.shinobihub.core.ui.mvi.MediaViewState
import com.besha.shinobihub.core.ui.mvi.ViewState

data class FavouriteViewState(
    val media: MediaViewState = CommonViewState(),
    val mediaType: MediaType = MediaType.Movies,
) : ViewState
