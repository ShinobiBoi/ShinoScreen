package com.besha.shinobihub.feature.discover.presentation

import com.besha.shinobihub.core.ui.mvi.toListViewState
import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.core.domain.usecase.GetGenreListUseCase
import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.model.MediaItem
import com.besha.shinobihub.core.ui.mvi.CommonViewState
import com.besha.shinobihub.core.ui.mvi.MVIBaseViewModel
import com.besha.shinobihub.feature.discover.domain.usecase.GetDiscoverUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.FlowCollector
import kotlinx.coroutines.flow.flow

@HiltViewModel
class DiscoverViewModel
    @Inject
    constructor(
        val getGenreListUseCase: GetGenreListUseCase,
        val getDiscoverUseCase: GetDiscoverUseCase,
    ) : MVIBaseViewModel<DiscoverAction, DiscoverResult, DiscoverViewState>() {
        override val defaultViewState: DiscoverViewState
            get() = DiscoverViewState()

        override fun handleAction(action: DiscoverAction): Flow<DiscoverResult> =
            flow {
                when (action) {
                    is DiscoverAction.GetDiscoverMovie -> {
                        handleNewMedia(this, action.genreId) {
                            getDiscoverUseCase(MediaType.Movies, it)
                        }
                    }

                    is DiscoverAction.GetDiscoverTv -> {
                        handleNewMedia(this, action.genreId) {
                            getDiscoverUseCase(MediaType.Tv, it)
                        }
                    }

                    is DiscoverAction.ChangeMediaType -> {
                        emit(DiscoverResult.Type(state = action.type))
                    }

                    is DiscoverAction.GetGenreList -> {
                        handleGetGenreList(this)
                    }

                    is DiscoverAction.ToggleGenre -> {
                        handleToggleGenre(this, action.genreId)
                    }
                    is DiscoverAction.ClearFilters -> {
                        clearFilters(this)
                    }
                }
            }

        private suspend fun handleNewMedia(
            flowCollector: FlowCollector<DiscoverResult>,
            genreId: String,
            getMedia: suspend (string: String) -> DataResult<List<MediaItem>>,
        ) {
            flowCollector.emit(DiscoverResult.Loading(true))
            flowCollector.emit(DiscoverResult.MediaLoaded(getMedia(genreId).toListViewState()))
            flowCollector.emit(DiscoverResult.Loading(false))
        }

        private suspend fun handleToggleGenre(
            flowCollector: FlowCollector<DiscoverResult>,
            genreId: Int,
        ) {
            val updatedGenres =
                viewStates.value.genres.data?.map {
                    if (it.id == genreId) it.copy(selected = !it.selected) else it
                }

            flowCollector.emit(DiscoverResult.GenreList(CommonViewState(data = updatedGenres)))
        }

        private suspend fun clearFilters(flowCollector: FlowCollector<DiscoverResult>) {
            val updatedGenres =
                viewStates.value.genres.data?.map {
                    it.copy(selected = false)
                }

            flowCollector.emit(DiscoverResult.GenreList(CommonViewState(data = updatedGenres)))
        }

        private suspend fun handleGetGenreList(flowCollector: FlowCollector<DiscoverResult>) {
            flowCollector.emit(DiscoverResult.Loading(true))

            flowCollector.emit(DiscoverResult.GenreList(getGenreListUseCase().toListViewState()))
            flowCollector.emit(DiscoverResult.Loading(false))
        }
    }
