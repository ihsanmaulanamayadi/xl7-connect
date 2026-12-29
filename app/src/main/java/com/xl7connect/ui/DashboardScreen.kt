package com.xl7connect.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.xl7connect.model.ConnectionStatus
import com.xl7connect.model.DashboardUiState
import com.xl7connect.model.ModuleStatus
import com.xl7connect.ui.theme.AutoBlack
import com.xl7connect.ui.theme.AutoCardBorder
import com.xl7connect.ui.theme.AutoRed
import com.xl7connect.ui.theme.AutoSurface
import com.xl7connect.ui.theme.AutoTextPrimary
import com.xl7connect.ui.theme.AutoTextSecondary
import com.xl7connect.ui.theme.StatusConnectedGreen
import com.xl7connect.ui.theme.StatusDisconnectedGray
import com.xl7connect.ui.theme.StatusErrorRed
import com.xl7connect.ui.theme.StatusWaitingYellow

@Composable
fun DashboardScreen(
    state: DashboardUiState,
    onConnectClick: () -> Unit,
    onRefreshClick: () -> Unit,
    onGuideClick: () -> Unit,
    onSplitScreenClick: () -> Unit,
    onSettingsClick: () -> Unit,
    onRequestBtPermission: () -> Unit,
    onBluetoothCardClick: () -> Unit,
    onWifiCardClick: () -> Unit,
    onHotspotCardClick: () -> Unit,
    onAndroidAutoCardClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AutoBlack)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Minimal automotive header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "XL7 CONNECT",
                    style = MaterialTheme.typography.headlineSmall,
                    color = AutoTextPrimary
                )
                Text(
                    text = "Suzuki XL7 Smart Head Unit Companion",
                    style = MaterialTheme.typography.bodyMedium,
                    color = AutoTextSecondary
                )
            }
            OutlinedButton(
                onClick = onRefreshClick,
                border = BorderStroke(1.dp, AutoCardBorder),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("Refresh", color = AutoTextPrimary)
            }
        }

        if (!state.hasBluetoothPermission) {
            NoticeBanner(
                text = "Bluetooth permission is needed to detect Suzuki XL7 pairing state.",
                accent = StatusWaitingYellow,
                onClick = onRequestBtPermission
            )
        }

        if (state.hotspotAndroidAutoConflictWarning) {
            NoticeBanner(
                text = "Wi-Fi Hotspot is active. Most phones cannot run Hotspot and Wireless Android Auto simultaneously.",
                accent = StatusWaitingYellow,
                onClick = onGuideClick
            )
        }

        StatusCard(
            title = "Bluetooth",
            module = state.bluetooth,
            onClick = onBluetoothCardClick
        )
        StatusCard(
            title = "Wi-Fi",
            module = state.wifi,
            onClick = onWifiCardClick
        )
        StatusCard(
            title = "Wi-Fi Hotspot",
            module = state.hotspot,
            onClick = onHotspotCardClick
        )
        StatusCard(
            title = "Android Auto",
            module = state.androidAuto,
            onClick = onAndroidAutoCardClick
        )
        StatusCard(
            title = "USB Connection",
            module = state.usb,
            onClick = onGuideClick
        )

        Spacer(modifier = Modifier.height(6.dp))

        // Large primary automotive action button
        Button(
            onClick = onConnectClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = AutoRed)
        ) {
            Text(
                text = "CONNECT (${state.preferredMethod.label.uppercase()})",
                style = MaterialTheme.typography.labelLarge,
                color = Color.White
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedButton(
                onClick = onGuideClick,
                modifier = Modifier
                    .weight(1f)
                    .height(52.dp),
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.dp, AutoRed)
            ) {
                Text("Connection Guide", color = AutoTextPrimary, fontSize = 14.sp)
            }
            OutlinedButton(
                onClick = onSettingsClick,
                modifier = Modifier
                    .weight(1f)
                    .height(52.dp),
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.dp, AutoCardBorder)
            ) {
                Text("Settings", color = AutoTextPrimary, fontSize = 14.sp)
            }
        }

        OutlinedButton(
            onClick = onAndroidAutoCardClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(10.dp),
            border = BorderStroke(1.dp, AutoRed)
        ) {
            Text(
                text = "Android Auto Settings (Head Unit Server)",
                color = AutoTextPrimary,
                fontSize = 14.sp
            )
        }

        OutlinedButton(
            onClick = onSplitScreenClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(10.dp),
            border = BorderStroke(1.dp, AutoCardBorder)
        ) {
            Text(
                text = "Split Screen & Multimedia (Parked Mode)",
                color = AutoTextPrimary,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
private fun StatusCard(
    title: String,
    module: ModuleStatus,
    onClick: () -> Unit
) {
    val dotColor = statusColor(module.status)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(AutoSurface)
            .border(1.dp, AutoCardBorder, RoundedCornerShape(10.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(12.dp)
                .clip(CircleShape)
                .background(dotColor)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = AutoTextPrimary
                )
                Text(
                    text = module.summary,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = dotColor
                )
            }
            if (module.detail.isNotEmpty()) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = module.detail,
                    style = MaterialTheme.typography.bodyMedium,
                    color = AutoTextSecondary
                )
            }
        }
    }
}

@Composable
private fun NoticeBanner(
    text: String,
    accent: Color,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(AutoSurface)
            .border(1.dp, accent, RoundedCornerShape(8.dp))
            .clickable(onClick = onClick)
            .padding(12.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = accent
        )
    }
}

private fun statusColor(status: ConnectionStatus): Color = when (status) {
    ConnectionStatus.CONNECTED -> StatusConnectedGreen
    ConnectionStatus.WAITING -> StatusWaitingYellow
    ConnectionStatus.DISCONNECTED -> StatusDisconnectedGray
    ConnectionStatus.ERROR -> StatusErrorRed
}
