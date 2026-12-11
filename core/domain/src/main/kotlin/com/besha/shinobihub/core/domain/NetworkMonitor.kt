package com.besha.shinobihub.core.domain

import kotlinx.coroutines.flow.Flow

/**
 * Reports whether the device currently has a working (validated) internet connection.
 */
interface NetworkMonitor {
    val isOnline: Flow<Boolean>
}
