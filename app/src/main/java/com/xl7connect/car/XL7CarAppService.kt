package com.xl7connect.car

import android.content.Intent
import androidx.car.app.CarAppService
import androidx.car.app.CarContext
import androidx.car.app.CarToast
import androidx.car.app.Screen
import androidx.car.app.Session
import androidx.car.app.model.Action
import androidx.car.app.model.ActionStrip
import androidx.car.app.model.ItemList
import androidx.car.app.model.ListTemplate
import androidx.car.app.model.Pane
import androidx.car.app.model.PaneTemplate
import androidx.car.app.model.Row
import androidx.car.app.model.Template
import androidx.car.app.validation.HostValidator
import com.xl7connect.connection.ConnectionManager
import com.xl7connect.model.ConnectionStatus
import com.xl7connect.model.ModuleStatus

class XL7CarAppService : CarAppService() {

    override fun createHostValidator(): HostValidator {
        return HostValidator.ALLOW_ALL_HOSTS_VALIDATOR
    }

    override fun onCreateSession(): Session {
        return XL7CarSession()
    }
}

class XL7CarSession : Session() {
    override fun onCreateScreen(intent: Intent): Screen {
        return XL7CarDashboardScreen(carContext)
    }
}

class XL7CarDashboardScreen(carContext: CarContext) : Screen(carContext) {

    private val connectionManager = ConnectionManager(carContext)

    override fun onGetTemplate(): Template {
        val state = connectionManager.readSnapshot(isInMultiWindow = false)

        val listBuilder = ItemList.Builder()
            .addItem(buildStatusRow("Bluetooth", state.bluetooth))
            .addItem(buildStatusRow("Wi-Fi", state.wifi))
            .addItem(buildStatusRow("Wi-Fi Hotspot", state.hotspot))
            .addItem(buildStatusRow("Android Auto", state.androidAuto))
            .addItem(buildStatusRow("USB Connection", state.usb))

        val actionStrip = ActionStrip.Builder()
            .addAction(
                Action.Builder()
                    .setTitle("Refresh")
                    .setOnClickListener {
                        invalidate()
                        CarToast.makeText(carContext, "Status refreshed", CarToast.LENGTH_SHORT).show()
                    }
                    .build()
            )
            .addAction(
                Action.Builder()
                    .setTitle("Guide")
                    .setOnClickListener {
                        screenManager.push(XL7CarGuideScreen(carContext))
                    }
                    .build()
            )
            .build()

        return ListTemplate.Builder()
            .setTitle("XL7 Connect")
            .setHeaderAction(Action.APP_ICON)
            .setActionStrip(actionStrip)
            .setSingleList(listBuilder.build())
            .build()
    }

    private fun buildStatusRow(label: String, module: ModuleStatus): Row {
        val tag = when (module.status) {
            ConnectionStatus.CONNECTED -> "[OK]"
            ConnectionStatus.WAITING -> "[WAIT]"
            ConnectionStatus.DISCONNECTED -> "[OFF]"
            ConnectionStatus.ERROR -> "[ERR]"
        }
        val subtitle = module.detail.ifEmpty { module.summary }
        return Row.Builder()
            .setTitle("$tag $label: ${module.summary}")
            .addText(subtitle)
            .setOnClickListener {
                CarToast.makeText(carContext, "$label: $subtitle", CarToast.LENGTH_SHORT).show()
            }
            .build()
    }
}

class XL7CarGuideScreen(carContext: CarContext) : Screen(carContext) {

    override fun onGetTemplate(): Template {
        val pane = Pane.Builder()
            .addRow(
                Row.Builder()
                    .setTitle("Wireless Android Auto")
                    .addText("Keep Bluetooth and Wi-Fi ON. Turn OFF Hotspot to avoid radio conflict.")
                    .build()
            )
            .addRow(
                Row.Builder()
                    .setTitle("Wi-Fi Hotspot Internet")
                    .addText("Toggle Personal Hotspot from your phone settings for Android head units.")
                    .build()
            )
            .addRow(
                Row.Builder()
                    .setTitle("USB & Driving Safety")
                    .addText("Use a data-capable USB cable. Video apps are restricted while driving.")
                    .build()
            )
            .addAction(
                Action.Builder()
                    .setTitle("Back to Dashboard")
                    .setOnClickListener { screenManager.pop() }
                    .build()
            )
            .build()

        return PaneTemplate.Builder(pane)
            .setTitle("XL7 Connection Guide")
            .setHeaderAction(Action.BACK)
            .build()
    }
}
