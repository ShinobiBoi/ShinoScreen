package com.besha.shinobihub.feature.favourite.presentation

import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.core.ui.mvi.Action

sealed class FavouriteAction() : Action {
    object GetMovieFavourite : FavouriteAction()

    object GetTvFavourite : FavouriteAction()

    data class ChangeMediaType(val mediaType: MediaType) : FavouriteAction()
}
