package com.besha.shinobihub.core.model.account

/** Whether the signed-in user has a title in their favourites and watchlist. */
data class AccountStates(
    val isFavorite: Boolean,
    val isInWatchlist: Boolean,
)
