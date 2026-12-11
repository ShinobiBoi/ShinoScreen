package com.besha.shinobihub.core.data.connectivity

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.NetworkCapabilities.NET_CAPABILITY_INTERNET
import android.net.NetworkCapabilities.NET_CAPABILITY_VALIDATED
import android.net.NetworkRequest
import com.besha.shinobihub.core.domain.NetworkMonitor
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.flow.distinctUntilChanged

internal class ConnectivityManagerNetworkMonitor
    @Inject
    constructor(
        @ApplicationContext private val context: Context,
    ) : NetworkMonitor {
        override val isOnline: Flow<Boolean> =
            callbackFlow {
                val connectivityManager = context.getSystemService(ConnectivityManager::class.java)
                if (connectivityManager == null) {
                    send(false)
                    close()
                    return@callbackFlow
                }

                // Every network that currently reaches the internet. The device is online while
                // any of them is left, so losing Wi-Fi while mobile data still works stays online.
                val validatedNetworks = mutableSetOf<Network>()

                fun update(
                    network: Network,
                    capabilities: NetworkCapabilities?,
                ) {
                    if (capabilities?.hasCapability(NET_CAPABILITY_VALIDATED) == true) {
                        validatedNetworks += network
                    } else {
                        validatedNetworks -= network
                    }
                    trySend(validatedNetworks.isNotEmpty())
                }

                val callback =
                    object : ConnectivityManager.NetworkCallback() {
                        override fun onAvailable(network: Network) {
                            // Before API 26 onCapabilitiesChanged is not guaranteed after onAvailable.
                            update(network, connectivityManager.getNetworkCapabilities(network))
                        }

                        override fun onCapabilitiesChanged(
                            network: Network,
                            networkCapabilities: NetworkCapabilities,
                        ) {
                            update(network, networkCapabilities)
                        }

                        override fun onLost(network: Network) {
                            validatedNetworks -= network
                            trySend(validatedNetworks.isNotEmpty())
                        }
                    }

                val request =
                    NetworkRequest.Builder()
                        .addCapability(NET_CAPABILITY_INTERNET)
                        .build()
                connectivityManager.registerNetworkCallback(request, callback)

                // Emit the current state right away so collectors don't wait for the first callback.
                trySend(connectivityManager.isCurrentlyConnected())

                awaitClose { connectivityManager.unregisterNetworkCallback(callback) }
            }.conflate()
                .distinctUntilChanged()

        private fun ConnectivityManager.isCurrentlyConnected(): Boolean =
            activeNetwork
                ?.let(::getNetworkCapabilities)
                ?.hasCapability(NET_CAPABILITY_VALIDATED) == true
    }
