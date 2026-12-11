package com.besha.shinobihub.core.data.session

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "user_prefs")

/** The session id, account id and settings stored on the device. Only the data layer sees the ids. */
@Singleton
internal class SessionLocalDataSource @Inject constructor(
    @ApplicationContext context: Context,
) {
    private val dataStore = context.dataStore

    val sessionId: Flow<String?> = dataStore.data.map { it[SESSION_ID_KEY] }

    val accountId: Flow<Int?> = dataStore.data.map { it[ACCOUNT_ID_KEY] }

    val notificationsEnabled: Flow<Boolean?> = dataStore.data.map { it[NOTIFICATION_KEY] }

    suspend fun saveSessionId(sessionId: String) {
        dataStore.edit { it[SESSION_ID_KEY] = sessionId }
    }

    suspend fun saveAccountId(accountId: Int) {
        dataStore.edit { it[ACCOUNT_ID_KEY] = accountId }
    }

    suspend fun saveNotificationsEnabled(enabled: Boolean) {
        dataStore.edit { it[NOTIFICATION_KEY] = enabled }
    }

    suspend fun clearSession() {
        dataStore.edit {
            it.remove(SESSION_ID_KEY)
            it.remove(ACCOUNT_ID_KEY)
        }
    }

    private companion object {
        val SESSION_ID_KEY = stringPreferencesKey("session_id")
        val ACCOUNT_ID_KEY = intPreferencesKey("account_id")
        val NOTIFICATION_KEY = booleanPreferencesKey("notification")
    }
}
