package com.xl7connect

import android.Manifest
import android.bluetooth.BluetoothAdapter
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.net.wifi.WifiManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.xl7connect.ui.ConnectionGuideScreen
import com.xl7connect.ui.DashboardScreen
import com.xl7connect.ui.SettingsScreen
import com.xl7connect.ui.SplitScreenGuide
import com.xl7connect.ui.theme.XL7ConnectTheme
import com.xl7connect.viewmodel.DashboardViewModel

private enum class AppScreen {
    DASHBOARD,
    CONNECTION_GUIDE,
    SPLIT_SCREEN_GUIDE,
    SETTINGS
}

class MainActivity : ComponentActivity() {

    private val viewModel: DashboardViewModel by viewModels()

    private val bluetoothPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) {
        viewModel.refreshStatus(isInMultiWindowMode)
    }

    // Foreground-only receiver: registered in onStart, unregistered in onStop (zero background drain)
    private val connectivityReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            viewModel.refreshStatus(isInMultiWindowMode)
        }
    }

    private var receiverRegistered = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            XL7ConnectTheme {
                val uiState by viewModel.uiState.collectAsStateWithLifecycle()
                var currentScreen by rememberSaveable { mutableStateOf(AppScreen.DASHBOARD) }

                when (currentScreen) {
                    AppScreen.DASHBOARD -> DashboardScreen(
                        state = uiState,
                        onConnectClick = { viewModel.onConnectClicked() },
                        onRefreshClick = { viewModel.refreshStatus(isInMultiWindowMode) },
                        onGuideClick = { currentScreen = AppScreen.CONNECTION_GUIDE },
                        onSplitScreenClick = { currentScreen = AppScreen.SPLIT_SCREEN_GUIDE },
                        onSettingsClick = { currentScreen = AppScreen.SETTINGS },
                        onRequestBtPermission = { requestBluetoothPermissionIfNeeded() },
                        onBluetoothCardClick = { viewModel.openBluetoothSettings() },
                        onWifiCardClick = { viewModel.openWifiSettings() },
                        onHotspotCardClick = { viewModel.openHotspotSettings() },
                        onAndroidAutoCardClick = { viewModel.openAndroidAutoSettings() }
                    )

                    AppScreen.CONNECTION_GUIDE -> ConnectionGuideScreen(
                        onBack = { currentScreen = AppScreen.DASHBOARD },
                        onOpenHotspot = { viewModel.openHotspotSettings() },
                        onOpenBluetooth = { viewModel.openBluetoothSettings() },
                        onOpenWifi = { viewModel.openWifiSettings() },
                        onOpenAndroidAuto = { viewModel.openAndroidAutoSettings() }
                    )

                    AppScreen.SPLIT_SCREEN_GUIDE -> SplitScreenGuide(
                        state = uiState,
                        onBack = { currentScreen = AppScreen.DASHBOARD }
                    )

                    AppScreen.SETTINGS -> SettingsScreen(
                        state = uiState,
                        onBack = { currentScreen = AppScreen.DASHBOARD },
                        onSelectMethod = { viewModel.updatePreferredMethod(it) },
                        onSaveHeadUnitHint = { viewModel.updateHeadUnitNameHint(it) },
                        onOpenBluetooth = { viewModel.openBluetoothSettings() },
                        onOpenWifi = { viewModel.openWifiSettings() },
                        onOpenHotspot = { viewModel.openHotspotSettings() },
                        onOpenAndroidAuto = { viewModel.openAndroidAutoSettings() }
                    )
                }
            }
        }
    }

    override fun onStart() {
        super.onStart()
        registerForegroundReceiver()
        viewModel.refreshStatus(isInMultiWindowMode)
    }

    override fun onResume() {
        super.onResume()
        viewModel.refreshStatus(isInMultiWindowMode)
    }

    override fun onStop() {
        unregisterForegroundReceiver()
        super.onStop()
    }

    override fun onMultiWindowModeChanged(isInMultiWindowMode: Boolean) {
        super.onMultiWindowModeChanged(isInMultiWindowMode)
        viewModel.refreshStatus(isInMultiWindowMode)
    }

    private fun requestBluetoothPermissionIfNeeded() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            bluetoothPermissionLauncher.launch(Manifest.permission.BLUETOOTH_CONNECT)
        }
    }

    private fun registerForegroundReceiver() {
        if (receiverRegistered) return
        val filter = IntentFilter().apply {
            addAction(BluetoothAdapter.ACTION_STATE_CHANGED)
            addAction(BluetoothAdapter.ACTION_CONNECTION_STATE_CHANGED)
            addAction(WifiManager.WIFI_STATE_CHANGED_ACTION)
            addAction(WifiManager.NETWORK_STATE_CHANGED_ACTION)
            addAction("android.hardware.usb.action.USB_STATE")
            addAction("android.net.wifi.WIFI_AP_STATE_CHANGED")
        }
        ContextCompat.registerReceiver(
            this,
            connectivityReceiver,
            filter,
            ContextCompat.RECEIVER_EXPORTED
        )
        receiverRegistered = true
    }

    private fun unregisterForegroundReceiver() {
        if (!receiverRegistered) return
        runCatching { unregisterReceiver(connectivityReceiver) }
        receiverRegistered = false
    }
}
