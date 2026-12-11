package com.besha.shinobihub.core.domain.repository

import kotlinx.coroutines.flow.Flow

/**
 * What the device remembers about the user: whether someone is signed in, and their preferences.
 * The session and account ids themselves never leave the data layer.
 */
interface SessionRepository {
    val isLoggedIn: Flow<Boolean>

    fun getNotification(): Flow<Boolean?>

    suspend fun saveNotification(enabled: Boolean)
}
