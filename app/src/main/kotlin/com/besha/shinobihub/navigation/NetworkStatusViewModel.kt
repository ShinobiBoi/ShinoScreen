package com.besha.shinobihub.navigation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.besha.shinobihub.core.domain.NetworkMonitor
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

@HiltViewModel
class NetworkStatusViewModel
    @Inject
    constructor(
        networkMonitor: NetworkMonitor,
    ) : ViewModel() {
        // Starts as "online" so the offline message never flashes on launch.
        val isOffline: StateFlow<Boolean> =
            networkMonitor.isOnline
                .map { isOnline -> !isOnline }
                .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)
    }
