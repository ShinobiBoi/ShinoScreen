package com.besha.shinobihub.feature.home.presentation.model

import com.besha.shinobihub.core.model.Genre

data class GenreIconListItem(
    val id: Int,
    val title: String,
    val icon: Int,
)

fun GenreIconListItem.toGenre(): Genre {
    return Genre(
        id = id,
        name = title,
    )
}
