package com.besha.shinobihub.core.model

data class MediaItem(
    val id: Int,
    val mediaType: MediaType,
    val resolvedTitle: String? = null,
    val resolvedPoster: String? = null,
    val resolvedDate: String? = null,
    val adult: Boolean? = null,
    val popularity: Double? = null,
    val overview: String? = null,
    val genreIds: List<Int>? = null,
    val backdropPath: String? = null,
    val voteAverage: Double? = null,
    val voteCount: Int? = null,
    // Movie-specific
    val originalTitle: String? = null,
    // TV-specific
    val originalName: String? = null,
    val originCountry: List<String>? = null,
    // Person-specific
    val knownForDepartment: String? = null,
    val gender: Int? = null,
    val knownFor: List<MediaItem>? = null,
)
