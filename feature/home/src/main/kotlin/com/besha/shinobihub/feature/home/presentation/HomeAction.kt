package com.besha.shinobihub.feature.home.presentation

import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.core.ui.mvi.Action

sealed class HomeAction : Action {
    data class ChangeMediaType(val type: MediaType) : HomeAction()

    object GetTrendingAll : HomeAction()

    object GetTrendingMovies : HomeAction()

    object GetTrendingTv : HomeAction()

    object GetTrendingPeople : HomeAction()

    object GetPopularMovies : HomeAction()

    object GetTopRatedMovies : HomeAction()

    object GetUpComingMovies : HomeAction()

    object GetOnTheAirTv : HomeAction()

    object GetPopularTv : HomeAction()

    object GetTopRatedTv : HomeAction()

    object GetAccount : HomeAction()
}
