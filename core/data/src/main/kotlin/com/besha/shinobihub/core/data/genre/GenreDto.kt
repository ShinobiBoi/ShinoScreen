package com.besha.shinobihub.core.data.genre

import kotlinx.serialization.Serializable

@Serializable
internal data class GenreResponse(
    val genres: List<GenreDto> = emptyList(),
)

@Serializable
internal data class GenreDto(
    val id: Int,
    val name: String? = null,
)
