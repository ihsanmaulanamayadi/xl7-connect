package com.xl7connect.connection

import android.Manifest
import android.annotation.SuppressLint
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothManager as AndroidBluetoothManager
import android.bluetooth.BluetoothProfile
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.provider.Settings
import androidx.core.content.ContextCompat
import com.xl7connect.model.ConnectionStatus
import com.xl7connect.model.ModuleStatus

class BluetoothManager(private val context: Context) {

    private val systemManager: AndroidBluetoothManager? =
        context.getSystemService(Context.BLUETOOTH_SERVICE) as? AndroidBluetoothManager

    private val adapter: BluetoothAdapter?
        get() = systemManager?.adapter

    fun hasConnectPermission(): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.BLUETOOTH_CONNECT
            ) == PackageManager.PERMISSION_GRANTED
        } else {
            true
        }
    }

    @SuppressLint("MissingPermission")
    fun readStatus(headUnitHint: String): ModuleStatus {
        val btAdapter = adapter ?: return ModuleStatus(
            status = ConnectionStatus.ERROR,
            summary = "Bluetooth unavailable",
            detail = "Device has no Bluetooth hardware"
        )

        if (!btAdapter.isEnabled) {
            return ModuleStatus(
                status = ConnectionStatus.DISCONNECTED,
                summary = "Off",
                detail = "Turn on Bluetooth to pair with Suzuki XL7"
            )
        }

        if (!hasConnectPermission()) {
            return ModuleStatus(
                status = ConnectionStatus.WAITING,
                summary = "Permission required",
                detail = "Allow Nearby Devices permission to inspect connections"
            )
        }

        val a2dpState = runCatching {
            btAdapter.getProfileConnectionState(BluetoothProfile.A2DP)
        }.getOrDefault(BluetoothProfile.STATE_DISCONNECTED)

        val headsetState = runCatching {
            btAdapter.getProfileConnectionState(BluetoothProfile.HEADSET)
        }.getOrDefault(BluetoothProfile.STATE_DISCONNECTED)

        val bondedDevices = runCatching { btAdapter.bondedDevices.orEmpty() }.getOrDefault(emptySet())
        val matchedHeadUnit = bondedDevices.firstOrNull { device ->
            val name = device.name.orEmpty()
            name.contains(headUnitHint, ignoreCase = true) ||
                name.contains("XL7", ignoreCase = true) ||
                name.contains("CAR", ignoreCase = true)
        }

        val isConnected = a2dpState == BluetoothProfile.STATE_CONNECTED ||
            headsetState == BluetoothProfile.STATE_CONNECTED
        val isConnecting = a2dpState == BluetoothProfile.STATE_CONNECTING ||
            headsetState == BluetoothProfile.STATE_CONNECTING

        return when {
            isConnected -> {
                val label = matchedHeadUnit?.name ?: "Audio / Car profile active"
                ModuleStatus(
                    status = ConnectionStatus.CONNECTED,
                    summary = "Connected",
                    detail = label
                )
            }
            isConnecting -> ModuleStatus(
                status = ConnectionStatus.WAITING,
                summary = "Connecting",
                detail = matchedHeadUnit?.name ?: "Establishing Bluetooth link"
            )
            matchedHeadUnit != null -> ModuleStatus(
                status = ConnectionStatus.WAITING,
                summary = "Ready (Paired)",
                detail = "Paired: ${matchedHeadUnit.name}. Waiting for head unit"
            )
            else -> ModuleStatus(
                status = ConnectionStatus.DISCONNECTED,
                summary = "On (Not Connected)",
                detail = "Pair with Suzuki XL7 head unit in Bluetooth settings"
            )
        }
    }

    fun openBluetoothSettings() {
        val intent = Intent(Settings.ACTION_BLUETOOTH_SETTINGS).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
    }
}
