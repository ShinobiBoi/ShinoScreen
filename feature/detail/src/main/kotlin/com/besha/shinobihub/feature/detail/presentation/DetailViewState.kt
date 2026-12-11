package com.besha.shinobihub.feature.detail.presentation

import com.besha.shinobihub.core.model.detail.Credits
import com.besha.shinobihub.core.model.detail.DetailMediaItem
import com.besha.shinobihub.core.model.detail.Review
import com.besha.shinobihub.core.model.detail.VideoItem
import com.besha.shinobihub.core.ui.mvi.CommonViewState
import com.besha.shinobihub.core.ui.mvi.MediaViewState
import com.besha.shinobihub.core.ui.mvi.ViewState

data class DetailViewState(
    val selectedTab: CommonViewState<DetailTab> = CommonViewState(data = DetailTab.INFO),
    val detailMediaItem: CommonViewState<DetailMediaItem> = CommonViewState(),
    val videoList: CommonViewState<List<VideoItem>> = CommonViewState(),
    val credits: CommonViewState<Credits> = CommonViewState(),
    val peopleCredits: MediaViewState = CommonViewState(),
    val similar: MediaViewState = CommonViewState(),
    val review: CommonViewState<List<Review>> = CommonViewState(),
    val isLoading: Boolean = false,
    val isFavorite: CommonViewState<Boolean> = CommonViewState(),
    val isWatchlist: CommonViewState<Boolean> = CommonViewState(),
    val toggleCode: Int = 0,
    val isLoggedIn: Boolean = false,
) : ViewState
