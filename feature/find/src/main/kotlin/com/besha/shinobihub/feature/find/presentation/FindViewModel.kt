package com.besha.shinobihub.feature.find.presentation

import com.besha.shinobihub.core.domain.usecase.GetGenreListUseCase
import com.besha.shinobihub.core.domain.usecase.GetTrendingUseCase
import com.besha.shinobihub.core.domain.util.DataResult
import com.besha.shinobihub.core.model.Genre
import com.besha.shinobihub.core.model.MediaItem
import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.core.ui.mvi.CommonViewState
import com.besha.shinobihub.core.ui.mvi.MVIBaseViewModel
import com.besha.shinobihub.core.ui.mvi.MediaViewState
import com.besha.shinobihub.core.ui.mvi.toListViewState
import com.besha.shinobihub.feature.find.domain.usecase.SearchUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.FlowCollector
import kotlinx.coroutines.flow.flow

@HiltViewModel
class FindViewModel
    @Inject
    constructor(
        val getTrendingUseCase: GetTrendingUseCase,
        val searchUseCase: SearchUseCase,
        val getGenreListUseCase: GetGenreListUseCase,
    ) : MVIBaseViewModel<FindAction, FindResult, FindViewState>() {
        override val defaultViewState: FindViewState
            get() = FindViewState()

        override fun handleAction(action: FindAction): Flow<FindResult> =
            flow {
                when (action) {
                    is FindAction.GetGenreList -> {
                        handleGetGenreList(this)
                    }

                    is FindAction.ToggleGenre -> {
                        handleToggleGenre(this, action.genre)
                    }

                    is FindAction.ChangeMediaType -> {
                        emit(FindResult.Type(action.type))
                    }

                    is FindAction.ChangeQuery -> {
                        emit(FindResult.QueryChanged(CommonViewState(data = action.query)))
                    }

                    // -------- Trending --------
                    is FindAction.GetTrendingAll -> {
                        handleNewMedia(this, action.filterList) {
                            getTrendingUseCase(MediaType.All, it)
                        }
                    }

                    is FindAction.GetTrendingMovies -> {
                        handleNewMedia(this, action.filterList) {
                            getTrendingUseCase(MediaType.Movies, it)
                        }
                    }

                    is FindAction.GetTrendingTv -> {
                        handleNewMedia(this, action.filterList) {
                            getTrendingUseCase(MediaType.Tv, it)
                        }
                    }

                    is FindAction.GetTrendingPeople -> {
                        handleNewMedia(this, action.filterList) {
                            getTrendingUseCase(MediaType.People, it)
                        }
                    }

                    // -------- Search --------
                    is FindAction.SearchMulti -> {
                        handleNewMedia(this, action.filterList) {
                            searchUseCase(MediaType.All, action.query, it)
                        }
                    }

                    is FindAction.SearchMovie -> {
                        handleNewMedia(this, action.filterList) {
                            searchUseCase(MediaType.Movies, action.query, it)
                        }
                    }

                    is FindAction.SearchTv -> {
                        handleNewMedia(this, action.filterList) {
                            searchUseCase(MediaType.Tv, action.query, it)
                        }
                    }

                    is FindAction.SearchPeople -> {
                        handleNewMedia(this, action.filterList) {
                            searchUseCase(MediaType.People, action.query, it)
                        }
                    }
                    is FindAction.ClearFilters -> {
                        handleClearFilter(this)
                    }
                }
            }

        private suspend fun handleClearFilter(flowCollector: FlowCollector<FindResult>) {
            val updatedGenres =
                viewStates.value.genres.data?.map {
                    it.copy(selected = false)
                }

            flowCollector.emit(FindResult.GenreList(CommonViewState(data = updatedGenres)))
            flowCollector.emit(FindResult.Type(MediaType.All))
        }

        private suspend fun handleToggleGenre(
            flowCollector: FlowCollector<FindResult>,
            genre: Genre,
        ) {
            val updatedGenres =
                viewStates.value.genres.data?.map {
                    if (it.id == genre.id) it.copy(selected = !it.selected) else it
                }

            flowCollector.emit(FindResult.GenreList(CommonViewState(data = updatedGenres)))
        }

        private suspend fun handleGetGenreList(flowCollector: FlowCollector<FindResult>) {
            flowCollector.emit(FindResult.GenreList(CommonViewState(isLoading = true)))

            flowCollector.emit(FindResult.GenreList(getGenreListUseCase().toListViewState()))
        }
    }

private suspend fun handleNewMedia(
    flowCollector: FlowCollector<FindResult>,
    filterList: List<Genre>,
    getPage: suspend (Int) -> DataResult<List<MediaItem>>,
) {
    flowCollector.emit(FindResult.MediaLoaded(MediaViewState(isLoading = true)))

    if (filterList.isEmpty()) {
        flowCollector.emit(FindResult.MediaLoaded(getPage(1).toListViewState()))
        return
    }

    // TMDB can't filter these lists by genre, so keep fetching pages until there are enough matches.
    val selectedIds = filterList.mapNotNull { it.id }
    val collectedItems = mutableListOf<MediaItem>()
    var currentPage = 1

    while (collectedItems.size < FILTERED_PAGE_SIZE) {
        when (val result = getPage(currentPage)) {
            is DataResult.Error -> {
                flowCollector.emit(FindResult.MediaLoaded(MediaViewState(error = result.error)))
                return
            }
            is DataResult.Success -> {
                if (result.data.isEmpty()) break
                collectedItems += result.data.filter { item -> item.genreIds?.any { it in selectedIds } == true }
                currentPage++
            }
        }
    }

    flowCollector.emit(FindResult.MediaLoaded(DataResult.Success(collectedItems.take(FILTERED_PAGE_SIZE)).toListViewState()))
}

private const val FILTERED_PAGE_SIZE = 20
