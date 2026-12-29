package com.xl7connect.connection

import android.content.Context
import android.content.Intent
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.net.wifi.WifiManager as AndroidWifiManager
import android.provider.Settings
import com.xl7connect.model.ConnectionStatus
import com.xl7connect.model.ModuleStatus

class WiFiManager(private val context: Context) {

    private val wifiManager: AndroidWifiManager? =
        context.applicationContext.getSystemService(Context.WIFI_SERVICE) as? AndroidWifiManager

    private val connectivityManager: ConnectivityManager? =
        context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager

    fun isWifiEnabled(): Boolean = wifiManager?.isWifiEnabled == true

    fun readStatus(): ModuleStatus {
        val manager = wifiManager ?: return ModuleStatus(
            status = ConnectionStatus.ERROR,
            summary = "Wi-Fi unavailable",
            detail = "No Wi-Fi hardware detected"
        )

        if (!manager.isWifiEnabled) {
            return ModuleStatus(
                status = ConnectionStatus.DISCONNECTED,
                summary = "Off",
                detail = "Required for Wireless Android Auto (5 GHz P2P)"
            )
        }

        val activeNetwork = connectivityManager?.activeNetwork
        val capabilities = activeNetwork?.let { connectivityManager?.getNetworkCapabilities(it) }
        val onWifiTransport = capabilities?.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) == true
        val hasInternet = capabilities?.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) == true

        return if (onWifiTransport) {
            val detailText = if (hasInternet) {
                "Connected with internet access"
            } else {
                "Connected (local / projection link, no internet)"
            }
            ModuleStatus(
                status = ConnectionStatus.CONNECTED,
                summary = "Connected",
                detail = detailText
            )
        } else {
            ModuleStatus(
                status = ConnectionStatus.WAITING,
                summary = "Enabled",
                detail = "Ready for Wireless Android Auto or Wi-Fi network"
            )
        }
    }

    fun openWifiSettings() {
        val intent = Intent(Settings.Panel.ACTION_WIFI).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        val launched = runCatching { context.startActivity(intent) }.isSuccess
        if (!launched) {
            val fallback = Intent(Settings.ACTION_WIFI_SETTINGS).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(fallback)
        }
    }
}
