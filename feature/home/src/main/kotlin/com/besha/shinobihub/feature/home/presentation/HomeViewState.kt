package com.besha.shinobihub.feature.home.presentation

import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.core.model.account.Account
import com.besha.shinobihub.core.ui.mvi.CommonViewState
import com.besha.shinobihub.core.ui.mvi.MediaViewState
import com.besha.shinobihub.core.ui.mvi.ViewState

data class HomeViewState(
    val mediaType: CommonViewState<MediaType> = CommonViewState(data = MediaType.All),
    val trendingAll: MediaViewState = CommonViewState(),
    val trendingMovies: MediaViewState = CommonViewState(),
    val trendingTv: MediaViewState = CommonViewState(),
    val trendingPeople: MediaViewState = CommonViewState(),
    val popularMovies: MediaViewState = CommonViewState(),
    val topRatedMovies: MediaViewState = CommonViewState(),
    val upComingMovies: MediaViewState = CommonViewState(),
    val onTheAirTv: MediaViewState = CommonViewState(),
    val popularTv: MediaViewState = CommonViewState(),
    val topRatedTv: MediaViewState = CommonViewState(),
    val account: CommonViewState<Account> = CommonViewState(),
) : ViewState
