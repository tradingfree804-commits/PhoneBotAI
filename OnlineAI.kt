
package com.phonebot.aiassistant

object OnlineAI {

    fun isInternetAvailable(context: android.content.Context): Boolean {
        val connectivity = context.getSystemService(
            android.content.Context.CONNECTIVITY_SERVICE
        ) as android.net.ConnectivityManager

        val network = connectivity.activeNetwork ?: return false

        val capabilities = connectivity.getNetworkCapabilities(network)
            ?: return false

        return capabilities.hasCapability(
            android.net.NetworkCapabilities.NET_CAPABILITY_INTERNET
        )
    }

    fun getStatus(context: android.content.Context): String {
        return if (isInternetAvailable(context)) {
            "Internet available: Online AI can be used."
        } else {
            "Internet unavailable: Offline commands are active."
        }
    }
}
