package com.besha.shinobihub.core.data.account

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class AccountResponse(
    val id: Int? = null,
    val name: String? = null,
    val username: String? = null,
    val avatar: AvatarDto? = null,
    @SerialName("include_adult") val includeAdult: Boolean? = null,
    @SerialName("iso_639_1") val language: String? = null,
    @SerialName("iso_3166_1") val country: String? = null,
)

@Serializable
internal data class AvatarDto(
    val gravatar: GravatarDto? = null,
    val tmdb: TmdbAvatarDto? = null,
)

@Serializable
internal data class GravatarDto(
    val hash: String? = null,
)

@Serializable
internal data class TmdbAvatarDto(
    @SerialName("avatar_path") val avatarPath: String? = null,
)

@Serializable
internal data class AccountStatesResponse(
    val id: Int? = null,
    val favorite: Boolean = false,
    val watchlist: Boolean = false,
)

/** Body for adding to or removing from favourites or the watchlist. Send one of [favorite] or [watchlist]. */
@Serializable
internal data class MarkRequest(
    @SerialName("media_type") val mediaType: String,
    @SerialName("media_id") val mediaId: Int,
    val favorite: Boolean? = null,
    val watchlist: Boolean? = null,
)

@Serializable
internal data class MarkResponse(
    @SerialName("status_code") val statusCode: Int? = null,
    @SerialName("status_message") val statusMessage: String? = null,
)
