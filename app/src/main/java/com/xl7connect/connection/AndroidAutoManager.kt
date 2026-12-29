package com.xl7connect.connection

import android.app.UiModeManager
import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.net.Uri
import android.provider.Settings
import com.xl7connect.model.ConnectionStatus
import com.xl7connect.model.ModuleStatus

class AndroidAutoManager(private val context: Context) {

    private val uiModeManager: UiModeManager? =
        context.getSystemService(Context.UI_MODE_SERVICE) as? UiModeManager

    fun isAndroidAutoInstalled(): Boolean {
        return runCatching {
            context.packageManager.getPackageInfo(ANDROID_AUTO_PACKAGE, 0)
            true
        }.getOrDefault(false)
    }

    fun isCarModeActive(): Boolean {
        return uiModeManager?.currentModeType == Configuration.UI_MODE_TYPE_CAR
    }

    fun readStatus(
        bluetoothStatus: ConnectionStatus,
        wifiEnabled: Boolean,
        usbStatus: ConnectionStatus
    ): ModuleStatus {
        if (!isAndroidAutoInstalled()) {
            return ModuleStatus(
                status = ConnectionStatus.ERROR,
                summary = "Not Installed",
                detail = "Install official Android Auto from Google Play"
            )
        }

        if (isCarModeActive()) {
            return ModuleStatus(
                status = ConnectionStatus.CONNECTED,
                summary = "Active (Car Mode)",
                detail = "Android Auto session is running on head unit"
            )
        }

        val wirelessReady = bluetoothStatus == ConnectionStatus.CONNECTED && wifiEnabled
        val usbReady = usbStatus == ConnectionStatus.CONNECTED

        return when {
            wirelessReady -> ModuleStatus(
                status = ConnectionStatus.WAITING,
                summary = "Ready (Wireless)",
                detail = "Bluetooth & Wi-Fi active. Waiting for head unit Android Auto projection"
            )
            usbReady -> ModuleStatus(
                status = ConnectionStatus.WAITING,
                summary = "Ready (USB)",
                detail = "USB data link active. Select Android Auto on head unit"
            )
            else -> ModuleStatus(
                status = ConnectionStatus.DISCONNECTED,
                summary = "Standby",
                detail = "Pair Bluetooth + enable Wi-Fi (Wireless) or connect USB data cable"
            )
        }
    }

    fun openAndroidAutoSettings() {
        val launchIntent = context.packageManager.getLaunchIntentForPackage(ANDROID_AUTO_PACKAGE)
        if (launchIntent != null) {
            launchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            if (runCatching { context.startActivity(launchIntent) }.isSuccess) return
        }

        val appDetailsIntent = Intent(
            Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
            Uri.fromParts("package", ANDROID_AUTO_PACKAGE, null)
        ).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        val openedDetails = runCatching { context.startActivity(appDetailsIntent) }.isSuccess
        if (!openedDetails) {
            val fallback = Intent(Settings.ACTION_SETTINGS).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(fallback)
        }
    }

    companion object {
        const val ANDROID_AUTO_PACKAGE = "com.google.android.projection.gearhead"
    }
}
