package com.besha.shinobihub.core.data.session

import com.besha.shinobihub.core.domain.repository.SessionRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

internal class SessionRepositoryImpl @Inject constructor(
    private val local: SessionLocalDataSource,
) : SessionRepository {
    override val isLoggedIn: Flow<Boolean> = local.sessionId.map { !it.isNullOrEmpty() }

    override fun getNotification(): Flow<Boolean?> = local.notificationsEnabled

    override suspend fun saveNotification(enabled: Boolean) = local.saveNotificationsEnabled(enabled)
}
