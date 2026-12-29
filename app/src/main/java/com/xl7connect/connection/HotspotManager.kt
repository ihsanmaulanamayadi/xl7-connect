package com.xl7connect.connection

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.provider.Settings
import com.xl7connect.model.ConnectionStatus
import com.xl7connect.model.ModuleStatus
import java.net.Inet4Address
import java.net.NetworkInterface

class HotspotManager(private val context: Context) {

    fun isHotspotActive(): Boolean {
        return runCatching {
            val interfaces = NetworkInterface.getNetworkInterfaces() ?: return false
            while (interfaces.hasMoreElements()) {
                val iface = interfaces.nextElement()
                if (!iface.isUp || iface.isLoopback) continue
                val name = iface.name.lowercase()
                val looksLikeSoftAp = name.startsWith("ap") ||
                    name.startsWith("softap") ||
                    name.startsWith("swlan") ||
                    name == "wlan1" ||
                    name == "wlan2"
                if (looksLikeSoftAp) {
                    val hasIpv4 = iface.inetAddresses.toList().any { addr ->
                        addr is Inet4Address && !addr.isLoopbackAddress
                    }
                    if (hasIpv4) return true
                }
            }
            false
        }.getOrDefault(false)
    }

    fun readStatus(): ModuleStatus {
        return if (isHotspotActive()) {
            ModuleStatus(
                status = ConnectionStatus.CONNECTED,
                summary = "Active",
                detail = "Phone hotspot is active for head unit internet sharing"
            )
        } else {
            ModuleStatus(
                status = ConnectionStatus.DISCONNECTED,
                summary = "Inactive",
                detail = "Open Hotspot settings to enable internet tethering"
            )
        }
    }

    fun openHotspotSettings() {
        val tetherIntent = Intent(Intent.ACTION_MAIN).apply {
            component = ComponentName(
                "com.android.settings",
                "com.android.settings.TetherSettings"
            )
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        val launchedTether = runCatching { context.startActivity(tetherIntent) }.isSuccess
        if (!launchedTether) {
            val fallback = Intent(Settings.ACTION_WIRELESS_SETTINGS).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(fallback)
        }
    }
}
