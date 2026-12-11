package com.besha.shinobihub.core.data.account

import com.besha.shinobihub.core.model.account.Account
import com.besha.shinobihub.core.model.account.AccountStates

internal fun AccountResponse.toDomain() =
    Account(
        id = id ?: 0,
        username = username.orEmpty(),
        name = name.orEmpty(),
        avatarPath = avatar?.tmdb?.avatarPath,
    )

internal fun AccountStatesResponse.toDomain() =
    AccountStates(
        isFavorite = favorite,
        isInWatchlist = watchlist,
    )
