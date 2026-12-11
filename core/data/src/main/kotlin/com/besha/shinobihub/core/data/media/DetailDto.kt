package com.besha.shinobihub.core.data.media

import com.besha.shinobihub.core.data.genre.GenreDto
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/** The full details of a movie, TV show or person. */
@Serializable
internal data class DetailMediaItemDto(
    val id: Int,
    @SerialName("media_type") val mediaType: String? = null,
    val adult: Boolean? = null,
    val popularity: Double? = null,
    val overview: String? = null,
    val genres: List<GenreDto>? = null,
    @SerialName("poster_path") val posterPath: String? = null,
    @SerialName("backdrop_path") val backdropPath: String? = null,
    @SerialName("vote_average") val voteAverage: Double? = null,
    @SerialName("vote_count") val voteCount: Int? = null,
    @SerialName("original_language") val originalLanguage: String? = null,
    // Movie
    val title: String? = null,
    @SerialName("original_title") val originalTitle: String? = null,
    @SerialName("release_date") val releaseDate: String? = null,
    /** Minutes. TMDB sends a number. */
    val runtime: Int? = null,
    // TV
    val name: String? = null,
    @SerialName("original_name") val originalName: String? = null,
    @SerialName("first_air_date") val firstAirDate: String? = null,
    @SerialName("origin_country") val originCountry: List<String>? = null,
    @SerialName("number_of_seasons") val numberOfSeasons: Int? = null,
    val seasons: List<SeasonDto>? = null,
    // Person
    @SerialName("known_for_department") val knownForDepartment: String? = null,
    @SerialName("profile_path") val profilePath: String? = null,
    val gender: Int? = null,
    val birthday: String? = null,
    val biography: String? = null,
    @SerialName("known_for") val knownFor: List<MediaItemDto>? = null,
)

@Serializable
internal data class SeasonDto(
    val id: Int? = null,
    val name: String? = null,
    val overview: String? = null,
    @SerialName("air_date") val airDate: String? = null,
    @SerialName("episode_count") val episodeCount: Int? = null,
    @SerialName("poster_path") val posterPath: String? = null,
    @SerialName("season_number") val seasonNumber: Int? = null,
    @SerialName("vote_average") val voteAverage: Double? = null,
)

@Serializable
internal data class CreditsResponse(
    val id: Int? = null,
    val cast: List<CastDto?> = emptyList(),
    val crew: List<CrewDto?> = emptyList(),
)

@Serializable
internal data class CastDto(
    val id: Int? = null,
    val name: String? = null,
    val character: String? = null,
    @SerialName("profile_path") val profilePath: String? = null,
    @SerialName("known_for_department") val knownForDepartment: String? = null,
    val order: Int? = null,
)

@Serializable
internal data class CrewDto(
    val id: Int? = null,
    val name: String? = null,
    val job: String? = null,
    val department: String? = null,
    @SerialName("profile_path") val profilePath: String? = null,
)

@Serializable
internal data class ReviewResponse(
    val id: Int? = null,
    val page: Int? = null,
    @SerialName("results") val reviews: List<ReviewDto> = emptyList(),
    @SerialName("total_pages") val totalPages: Int? = null,
    @SerialName("total_results") val totalResults: Int? = null,
)

@Serializable
internal data class ReviewDto(
    val id: String? = null,
    val author: String? = null,
    @SerialName("author_details") val authorDetails: AuthorDetailsDto? = null,
    val content: String? = null,
    @SerialName("created_at") val createdAt: String? = null,
    @SerialName("updated_at") val updatedAt: String? = null,
    val url: String? = null,
)

@Serializable
internal data class AuthorDetailsDto(
    val name: String? = null,
    val username: String? = null,
    @SerialName("avatar_path") val avatarPath: String? = null,
    val rating: Double? = null,
)

@Serializable
internal data class VideoResponse(
    val id: Int? = null,
    @SerialName("results") val videoItems: List<VideoDto> = emptyList(),
)

@Serializable
internal data class VideoDto(
    val id: String? = null,
    val key: String? = null,
    val name: String? = null,
    val site: String? = null,
    val size: Int? = null,
    val type: String? = null,
    val official: Boolean? = null,
    @SerialName("published_at") val publishedAt: String? = null,
    @SerialName("iso_639_1") val language: String? = null,
    @SerialName("iso_3166_1") val country: String? = null,
)
