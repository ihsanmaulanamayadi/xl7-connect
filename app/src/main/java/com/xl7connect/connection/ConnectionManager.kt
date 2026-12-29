package com.xl7connect.connection

import android.content.Context
import com.xl7connect.data.AppPreferences
import com.xl7connect.model.ConnectionStatus
import com.xl7connect.model.DashboardUiState
import com.xl7connect.model.PreferredConnectionMethod

class ConnectionManager(private val context: Context) {

    val bluetoothManager = BluetoothManager(context)
    val wifiManager = WiFiManager(context)
    val hotspotManager = HotspotManager(context)
    val usbManager = USBManager(context)
    val androidAutoManager = AndroidAutoManager(context)
    val preferences = AppPreferences(context)

    fun readSnapshot(isInMultiWindow: Boolean): DashboardUiState {
        val headUnitHint = preferences.getHeadUnitNameHint()
        val preferredMethod = preferences.getPreferredMethod()

        val btStatus = bluetoothManager.readStatus(headUnitHint)
        val wifiStatus = wifiManager.readStatus()
        val hotspotStatus = hotspotManager.readStatus()
        val usbStatus = usbManager.readStatus()
        val aaStatus = androidAutoManager.readStatus(
            bluetoothStatus = btStatus.status,
            wifiEnabled = wifiManager.isWifiEnabled(),
            usbStatus = usbStatus.status
        )

        val conflictWarning = hotspotStatus.status == ConnectionStatus.CONNECTED &&
            preferredMethod == PreferredConnectionMethod.WIRELESS_ANDROID_AUTO

        return DashboardUiState(
            bluetooth = btStatus,
            wifi = wifiStatus,
            hotspot = hotspotStatus,
            androidAuto = aaStatus,
            usb = usbStatus,
            isInMultiWindow = isInMultiWindow,
            supportsMultiWindow = true,
            mapsInstalled = isPackageInstalled(MAPS_PACKAGE),
            youtubeInstalled = isPackageInstalled(YOUTUBE_PACKAGE),
            hasBluetoothPermission = bluetoothManager.hasConnectPermission(),
            hotspotAndroidAutoConflictWarning = conflictWarning,
            preferredMethod = preferredMethod,
            headUnitFilterName = headUnitHint
        )
    }

    fun triggerPreferredConnect(state: DashboardUiState) {
        when (state.preferredMethod) {
            PreferredConnectionMethod.WIRELESS_ANDROID_AUTO -> {
                when {
                    state.bluetooth.status == ConnectionStatus.DISCONNECTED ->
                        bluetoothManager.openBluetoothSettings()
                    !wifiManager.isWifiEnabled() ->
                        wifiManager.openWifiSettings()
                    else ->
                        androidAutoManager.openAndroidAutoSettings()
                }
            }
            PreferredConnectionMethod.WIFI_HOTSPOT -> {
                hotspotManager.openHotspotSettings()
            }
            PreferredConnectionMethod.USB -> {
                androidAutoManager.openAndroidAutoSettings()
            }
        }
    }

    private fun isPackageInstalled(packageName: String): Boolean {
        return runCatching {
            context.packageManager.getPackageInfo(packageName, 0)
            true
        }.getOrDefault(false)
    }

    companion object {
        const val MAPS_PACKAGE = "com.google.android.apps.maps"
        const val YOUTUBE_PACKAGE = "com.google.android.youtube"
    }
}
