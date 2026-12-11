package com.besha.shinobihub.core.data.genre

import com.besha.shinobihub.core.model.Genre

internal fun GenreDto.toDomain() = Genre(id = id, name = name.orEmpty())
