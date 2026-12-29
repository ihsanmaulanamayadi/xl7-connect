package com.xl7connect.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.xl7connect.connection.ConnectionManager
import com.xl7connect.model.DashboardUiState
import com.xl7connect.model.PreferredConnectionMethod
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class DashboardViewModel(application: Application) : AndroidViewModel(application) {

    val connectionManager = ConnectionManager(application.applicationContext)

    private val _uiState = MutableStateFlow(connectionManager.readSnapshot(isInMultiWindow = false))
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    fun refreshStatus(isInMultiWindow: Boolean = _uiState.value.isInMultiWindow) {
        _uiState.value = connectionManager.readSnapshot(isInMultiWindow = isInMultiWindow)
    }

    fun onConnectClicked() {
        connectionManager.triggerPreferredConnect(_uiState.value)
    }

    fun openBluetoothSettings() = connectionManager.bluetoothManager.openBluetoothSettings()

    fun openWifiSettings() = connectionManager.wifiManager.openWifiSettings()

    fun openHotspotSettings() = connectionManager.hotspotManager.openHotspotSettings()

    fun openAndroidAutoSettings() = connectionManager.androidAutoManager.openAndroidAutoSettings()

    fun updatePreferredMethod(method: PreferredConnectionMethod) {
        connectionManager.preferences.setPreferredMethod(method)
        refreshStatus()
    }

    fun updateHeadUnitNameHint(name: String) {
        connectionManager.preferences.setHeadUnitNameHint(name)
        refreshStatus()
    }
}
