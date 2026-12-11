package com.besha.shinobihub.core.data.media

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonNames

/** A page of movies, TV shows or people. Person credits send the same items under `cast`. */
@OptIn(ExperimentalSerializationApi::class)
@Serializable
internal data class MediaResponse(
    val page: Int? = null,
    @SerialName("results")
    @JsonNames("cast")
    val mediaItems: List<MediaItemDto> = emptyList(),
    @SerialName("total_pages") val totalPages: Int? = null,
    @SerialName("total_results") val totalResults: Int? = null,
)

/** One movie, TV show or person in a list. Which fields are set depends on the media type. */
@Serializable
internal data class MediaItemDto(
    val id: Int,
    @SerialName("media_type") val mediaType: String? = null,
    val adult: Boolean? = null,
    val popularity: Double? = null,
    val overview: String? = null,
    @SerialName("genre_ids") val genreIds: List<Int>? = null,
    @SerialName("poster_path") val posterPath: String? = null,
    @SerialName("backdrop_path") val backdropPath: String? = null,
    @SerialName("vote_average") val voteAverage: Double? = null,
    @SerialName("vote_count") val voteCount: Int? = null,
    // Movie
    val title: String? = null,
    @SerialName("original_title") val originalTitle: String? = null,
    @SerialName("release_date") val releaseDate: String? = null,
    // TV
    val name: String? = null,
    @SerialName("original_name") val originalName: String? = null,
    @SerialName("first_air_date") val firstAirDate: String? = null,
    @SerialName("origin_country") val originCountry: List<String>? = null,
    // Person
    @SerialName("known_for_department") val knownForDepartment: String? = null,
    @SerialName("profile_path") val profilePath: String? = null,
    val gender: Int? = null,
    @SerialName("known_for") val knownFor: List<MediaItemDto>? = null,
)
