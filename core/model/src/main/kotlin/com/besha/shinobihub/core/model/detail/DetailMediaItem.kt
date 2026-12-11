package com.besha.shinobihub.core.model.detail

import com.besha.shinobihub.core.model.Genre
import com.besha.shinobihub.core.model.MediaItem
import com.besha.shinobihub.core.model.MediaType

data class DetailMediaItem(
    val id: Int,
    val mediaType: MediaType,
    val resolvedTitle: String,
    val resolvedPoster: String,
    val resolvedDate: String,
    val adult: Boolean? = null,
    val popularity: Double? = null,
    val overview: String? = null,
    val genres: List<Genre>? = null,
    val posterPath: String? = null,
    val backdropPath: String? = null,
    val voteAverage: Double? = null,
    val voteCount: Int? = null,
    val originalLanguage: String? = null,
    // Movie-specific
    val title: String? = null,
    val originalTitle: String? = null,
    val releaseDate: String? = null,
    val runtime: String? = null,
    // TV-specific
    val name: String? = null,
    val originalName: String? = null,
    val firstAirDate: String? = null,
    val originCountry: List<String>? = null,
    val numberOfSeasons: Int? = null,
    val seasons: List<Season>? = null,
    // Person-specific
    val knownForDepartment: String? = null,
    val profilePath: String? = null,
    val gender: Int? = null,
    val knownFor: List<MediaItem>? = null,
    val birthday: String? = null,
    val biography: String? = null,
)
