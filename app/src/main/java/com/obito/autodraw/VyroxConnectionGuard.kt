package com.obito.autodraw

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.SystemClock

enum class VyroxConnectionState {
    CHECKING, NO_INTERNET, SLOW, SERVER_UNAVAILABLE, MAINTENANCE, ONLINE
}

object VyroxConnectionGuard {
    suspend fun check(context: Context): VyroxConnectionState {
        val manager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val network = manager.activeNetwork ?: return VyroxConnectionState.NO_INTERNET
        val capabilities = manager.getNetworkCapabilities(network)
            ?: return VyroxConnectionState.NO_INTERNET
        if (!capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) ||
            !capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
        ) return VyroxConnectionState.NO_INTERNET

        val started = SystemClock.elapsedRealtime()
        val maintenance = runCatching { VyroxTelemetry.checkMaintenance(context) }.getOrNull()
            ?: return VyroxConnectionState.SERVER_UNAVAILABLE
        if (maintenance) return VyroxConnectionState.MAINTENANCE
        val elapsed = SystemClock.elapsedRealtime() - started
        return if (elapsed > 3_500L) VyroxConnectionState.SLOW else VyroxConnectionState.ONLINE
    }
}
