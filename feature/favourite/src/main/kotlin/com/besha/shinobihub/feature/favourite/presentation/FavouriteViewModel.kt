package com.besha.shinobihub.feature.favourite.presentation

import com.besha.shinobihub.core.ui.mvi.toListViewState
import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.model.MediaItem
import com.besha.shinobihub.core.ui.mvi.MVIBaseViewModel
import com.besha.shinobihub.core.ui.mvi.MediaViewState
import com.besha.shinobihub.feature.favourite.domain.usecase.GetFavouritesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.FlowCollector
import kotlinx.coroutines.flow.flow

@HiltViewModel
class FavouriteViewModel
    @Inject
    constructor(
        private val getFavouritesUseCase: GetFavouritesUseCase,
    ) : MVIBaseViewModel<FavouriteAction, FavouriteResult, FavouriteViewState>() {
        override val defaultViewState: FavouriteViewState
            get() = FavouriteViewState()

        override fun handleAction(action: FavouriteAction): Flow<FavouriteResult> =
            flow {
                when (action) {
                    is FavouriteAction.GetMovieFavourite -> {
                        handleGetMediaFavourite(this) { getFavouritesUseCase(MediaType.Movies) }
                    }

                    is FavouriteAction.GetTvFavourite -> {
                        handleGetMediaFavourite(this) { getFavouritesUseCase(MediaType.Tv) }
                    }

                    is FavouriteAction.ChangeMediaType -> {
                        emit(FavouriteResult.ChangeMediaType(action.mediaType))
                    }
                }
            }

        private suspend fun handleGetMediaFavourite(
            flowCollector: FlowCollector<FavouriteResult>,
            getFavouriteMedia: suspend () -> DataResult<List<MediaItem>>,
        ) {
            // emit loading state
            flowCollector.emit(FavouriteResult.MediaLoaded(MediaViewState(isLoading = true)))

            flowCollector.emit(FavouriteResult.MediaLoaded(getFavouriteMedia().toListViewState()))
        }
    }
