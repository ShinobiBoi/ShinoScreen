package com.besha.shinobihub.core.data.media

import com.besha.shinobihub.core.data.genre.toDomain
import com.besha.shinobihub.core.model.MediaItem
import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.core.model.detail.CastMember
import com.besha.shinobihub.core.model.detail.Credits
import com.besha.shinobihub.core.model.detail.CrewMember
import com.besha.shinobihub.core.model.detail.DetailMediaItem
import com.besha.shinobihub.core.model.detail.Review
import com.besha.shinobihub.core.model.detail.Season
import com.besha.shinobihub.core.model.detail.VideoItem

internal fun MediaResponse.toMediaItems(): List<MediaItem> = mediaItems.map { it.toDomain() }

internal fun MediaItemDto.toDomain(): MediaItem =
    MediaItem(
        id = id,
        mediaType = resolveMediaType(mediaType, knownForDepartment, profilePath, title, name),
        resolvedTitle = firstNotEmpty(title, name).orEmpty(),
        resolvedPoster = firstNotEmpty(posterPath, profilePath).orEmpty(),
        resolvedDate = firstNotEmpty(releaseDate, firstAirDate).orEmpty(),
        adult = adult,
        popularity = popularity,
        overview = overview,
        genreIds = genreIds,
        backdropPath = backdropPath,
        voteAverage = voteAverage,
        voteCount = voteCount,
        originalTitle = originalTitle,
        originalName = originalName,
        originCountry = originCountry,
        knownForDepartment = knownForDepartment,
        gender = gender,
        knownFor = knownFor?.map { it.toDomain() },
    )

internal fun DetailMediaItemDto.toDomain(): DetailMediaItem =
    DetailMediaItem(
        id = id,
        mediaType = resolveMediaType(mediaType, knownForDepartment, profilePath, title, name),
        resolvedTitle = firstNotEmpty(title, name).orEmpty(),
        resolvedPoster = firstNotEmpty(posterPath, profilePath).orEmpty(),
        resolvedDate = firstNotEmpty(releaseDate, firstAirDate).orEmpty(),
        originalLanguage = originalLanguage,
        runtime = runtime?.toString(),
        numberOfSeasons = numberOfSeasons,
        adult = adult,
        popularity = popularity,
        overview = overview,
        genres = genres?.map { it.toDomain() },
        posterPath = posterPath,
        backdropPath = backdropPath,
        voteAverage = voteAverage,
        voteCount = voteCount,
        title = title,
        originalTitle = originalTitle,
        releaseDate = releaseDate,
        name = name,
        originalName = originalName,
        firstAirDate = firstAirDate,
        seasons = seasons?.map { it.toDomain() },
        originCountry = originCountry,
        knownForDepartment = knownForDepartment,
        profilePath = profilePath,
        gender = gender,
        birthday = birthday,
        biography = biography,
        knownFor = knownFor?.map { it.toDomain() },
    )

internal fun SeasonDto.toDomain() =
    Season(
        id = id ?: 0,
        name = name.orEmpty(),
        overview = overview.orEmpty(),
        posterPath = posterPath,
        airDate = airDate,
        episodeCount = episodeCount ?: 0,
        seasonNumber = seasonNumber ?: 0,
        voteAverage = voteAverage ?: 0.0,
    )

internal fun CreditsResponse.toDomain() =
    Credits(
        cast =
            cast.filterNotNull().map {
                CastMember(
                    id = it.id ?: 0,
                    name = it.name.orEmpty(),
                    character = it.character.orEmpty(),
                    profilePath = it.profilePath,
                )
            },
        crew =
            crew.filterNotNull().map {
                CrewMember(
                    id = it.id ?: 0,
                    name = it.name.orEmpty(),
                    job = it.job.orEmpty(),
                    department = it.department.orEmpty(),
                    profilePath = it.profilePath,
                )
            },
    )

internal fun ReviewResponse.toReviews(): List<Review> =
    reviews.map {
        Review(
            id = it.id,
            author = it.author,
            authorAvatarPath = it.authorDetails?.avatarPath,
            rating = it.authorDetails?.rating,
            content = it.content,
            createdAt = it.createdAt,
        )
    }

/** Only YouTube trailers: the player can't show anything else. */
internal fun VideoResponse.toTrailers(): List<VideoItem> =
    videoItems
        .filter { it.type == "Trailer" && it.site == "YouTube" && !it.key.isNullOrEmpty() }
        .map {
            VideoItem(
                id = it.id,
                key = it.key.orEmpty(),
                name = it.name,
                site = it.site,
                type = it.type,
                official = it.official == true,
            )
        }

/** TMDB sends `media_type` only on mixed lists; otherwise tell the type from the fields that are set. */
private fun resolveMediaType(
    mediaType: String?,
    knownForDepartment: String?,
    profilePath: String?,
    title: String?,
    name: String?,
): MediaType =
    when {
        mediaType != null -> MediaType.entries.firstOrNull { it.value == mediaType && it != MediaType.All } ?: MediaType.All
        !knownForDepartment.isNullOrEmpty() || !profilePath.isNullOrEmpty() -> MediaType.People
        !title.isNullOrEmpty() -> MediaType.Movies
        !name.isNullOrEmpty() -> MediaType.Tv
        else -> MediaType.All
    }

private fun firstNotEmpty(vararg values: String?): String? = values.firstOrNull { !it.isNullOrEmpty() }
