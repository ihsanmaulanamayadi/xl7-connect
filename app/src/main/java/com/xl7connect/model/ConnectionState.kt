package com.xl7connect.model

enum class ConnectionStatus {
    CONNECTED,
    WAITING,
    DISCONNECTED,
    ERROR
}

enum class PreferredConnectionMethod(val key: String, val label: String) {
    WIRELESS_ANDROID_AUTO("wireless_aa", "Wireless Android Auto"),
    WIFI_HOTSPOT("wifi_hotspot", "Wi-Fi Hotspot"),
    USB("usb", "USB Cable");

    companion object {
        fun fromKey(key: String?): PreferredConnectionMethod =
            entries.firstOrNull { it.key == key } ?: WIRELESS_ANDROID_AUTO
    }
}

data class ModuleStatus(
    val status: ConnectionStatus = ConnectionStatus.DISCONNECTED,
    val summary: String = "",
    val detail: String = ""
)

data class DashboardUiState(
    val bluetooth: ModuleStatus = ModuleStatus(),
    val wifi: ModuleStatus = ModuleStatus(),
    val hotspot: ModuleStatus = ModuleStatus(),
    val androidAuto: ModuleStatus = ModuleStatus(),
    val usb: ModuleStatus = ModuleStatus(),
    val isInMultiWindow: Boolean = false,
    val supportsMultiWindow: Boolean = true,
    val mapsInstalled: Boolean = false,
    val youtubeInstalled: Boolean = false,
    val hasBluetoothPermission: Boolean = true,
    val hotspotAndroidAutoConflictWarning: Boolean = false,
    val preferredMethod: PreferredConnectionMethod = PreferredConnectionMethod.WIRELESS_ANDROID_AUTO,
    val headUnitFilterName: String = "SUZUKI"
)
