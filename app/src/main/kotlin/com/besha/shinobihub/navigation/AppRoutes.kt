package com.besha.shinobihub.navigation

import com.besha.shinobihub.core.model.MediaType
import kotlinx.serialization.Serializable

/** Root graph: splash + login, shown until the user is signed in (or skips sign-in). */
@Serializable
data object AuthRoute

/**
 * Root graph: the signed-in app with the bottom bar.
 * [mediaId]/[mediaType] carry a notification deep link to open on arrival.
 */
@Serializable
data class MainRoute(
    val mediaId: Int? = null,
    val mediaType: MediaType? = null,
)
