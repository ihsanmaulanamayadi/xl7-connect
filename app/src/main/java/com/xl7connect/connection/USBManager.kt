package com.xl7connect.connection

import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.hardware.usb.UsbManager as AndroidUsbManager
import android.os.BatteryManager
import com.xl7connect.model.ConnectionStatus
import com.xl7connect.model.ModuleStatus

class USBManager(private val context: Context) {

    private val systemUsbManager: AndroidUsbManager? =
        context.getSystemService(Context.USB_SERVICE) as? AndroidUsbManager

    fun readStatus(): ModuleStatus {
        val usbStateIntent = context.registerReceiver(null, IntentFilter(ACTION_USB_STATE))
        val usbConnected = usbStateIntent?.getBooleanExtra(EXTRA_CONNECTED, false) == true
        val usbConfigured = usbStateIntent?.getBooleanExtra(EXTRA_CONFIGURED, false) == true
        val usbAccessoryFlag = usbStateIntent?.getBooleanExtra(EXTRA_ACCESSORY, false) == true

        val accessories = runCatching { systemUsbManager?.accessoryList.orEmpty() }.getOrDefault(emptyArray())
        val hostDevices = runCatching { systemUsbManager?.deviceList.orEmpty() }.getOrDefault(emptyMap())

        val batteryIntent = context.registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
        val plugged = batteryIntent?.getIntExtra(BatteryManager.EXTRA_PLUGGED, -1) ?: -1
        val pluggedUsbPower = plugged == BatteryManager.BATTERY_PLUGGED_USB

        return when {
            accessories.isNotEmpty() || usbAccessoryFlag -> {
                val model = accessories.firstOrNull()?.model ?: "USB Head Unit"
                ModuleStatus(
                    status = ConnectionStatus.CONNECTED,
                    summary = "USB Accessory Connected",
                    detail = "Active data link: $model"
                )
            }
            hostDevices.isNotEmpty() -> {
                val first = hostDevices.values.first()
                val label = first.productName ?: "USB Device (${first.vendorId})"
                ModuleStatus(
                    status = ConnectionStatus.CONNECTED,
                    summary = "USB Device Detected",
                    detail = "${hostDevices.size} device(s): $label"
                )
            }
            usbConnected && usbConfigured -> ModuleStatus(
                status = ConnectionStatus.CONNECTED,
                summary = "USB Data Connected",
                detail = "USB link configured with host"
            )
            usbConnected || pluggedUsbPower -> ModuleStatus(
                status = ConnectionStatus.ERROR,
                summary = "Charging Only / Unconfigured",
                detail = "Use a data-capable USB cable and switch USB mode to File Transfer / Android Auto"
            )
            else -> ModuleStatus(
                status = ConnectionStatus.DISCONNECTED,
                summary = "Disconnected",
                detail = "Connect smartphone to Suzuki XL7 USB data port"
            )
        }
    }

    companion object {
        private const val ACTION_USB_STATE = "android.hardware.usb.action.USB_STATE"
        private const val EXTRA_CONNECTED = "connected"
        private const val EXTRA_CONFIGURED = "configured"
        private const val EXTRA_ACCESSORY = "accessory"
    }
}
