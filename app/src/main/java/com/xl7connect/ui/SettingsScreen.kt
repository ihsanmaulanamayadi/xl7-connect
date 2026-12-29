package com.xl7connect.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.xl7connect.BuildConfig
import com.xl7connect.model.DashboardUiState
import com.xl7connect.model.PreferredConnectionMethod
import com.xl7connect.ui.theme.AutoBlack
import com.xl7connect.ui.theme.AutoCardBorder
import com.xl7connect.ui.theme.AutoRed
import com.xl7connect.ui.theme.AutoSurface
import com.xl7connect.ui.theme.AutoTextPrimary
import com.xl7connect.ui.theme.AutoTextSecondary

@Composable
fun SettingsScreen(
    state: DashboardUiState,
    onBack: () -> Unit,
    onSelectMethod: (PreferredConnectionMethod) -> Unit,
    onSaveHeadUnitHint: (String) -> Unit,
    onOpenBluetooth: () -> Unit,
    onOpenWifi: () -> Unit,
    onOpenHotspot: () -> Unit,
    onOpenAndroidAuto: () -> Unit
) {
    var headUnitInput by remember(state.headUnitFilterName) {
        mutableStateOf(state.headUnitFilterName)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AutoBlack)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "SETTINGS",
                style = MaterialTheme.typography.headlineSmall,
                color = AutoTextPrimary
            )
            OutlinedButton(
                onClick = onBack,
                border = BorderStroke(1.dp, AutoCardBorder),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("Back", color = AutoTextPrimary)
            }
        }

        // Default Connect button action
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(10.dp))
                .background(AutoSurface)
                .border(1.dp, AutoCardBorder, RoundedCornerShape(10.dp))
                .padding(14.dp)
        ) {
            Text(
                text = "Default Connect Method",
                style = MaterialTheme.typography.titleMedium,
                color = AutoTextPrimary
            )
            Spacer(modifier = Modifier.height(6.dp))
            PreferredConnectionMethod.entries.forEach { method ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onSelectMethod(method) }
                        .padding(vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = state.preferredMethod == method,
                        onClick = { onSelectMethod(method) },
                        colors = RadioButtonDefaults.colors(
                            selectedColor = AutoRed,
                            unselectedColor = AutoTextSecondary
                        )
                    )
                    Text(
                        text = method.label,
                        style = MaterialTheme.typography.bodyMedium,
                        color = AutoTextPrimary
                    )
                }
            }
        }

        // Suzuki XL7 Bluetooth name keyword
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(10.dp))
                .background(AutoSurface)
                .border(1.dp, AutoCardBorder, RoundedCornerShape(10.dp))
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Head Unit Bluetooth Name Filter",
                style = MaterialTheme.typography.titleMedium,
                color = AutoTextPrimary
            )
            Text(
                text = "Used to identify your Suzuki XL7 head unit among paired Bluetooth devices.",
                style = MaterialTheme.typography.bodyMedium,
                color = AutoTextSecondary
            )
            OutlinedTextField(
                value = headUnitInput,
                onValueChange = { headUnitInput = it },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Keyword (e.g. SUZUKI, XL7, SMARTPLAY)") }
            )
            Button(
                onClick = { onSaveHeadUnitHint(headUnitInput) },
                modifier = Modifier.fillMaxWidth().height(48.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AutoRed)
            ) {
                Text("Save Filter", color = Color.White)
            }
        }

        // Quick Android System Shortcuts
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(10.dp))
                .background(AutoSurface)
                .border(1.dp, AutoCardBorder, RoundedCornerShape(10.dp))
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "System Shortcuts",
                style = MaterialTheme.typography.titleMedium,
                color = AutoTextPrimary
            )
            ShortcutRow("Bluetooth Settings", onOpenBluetooth)
            ShortcutRow("Wi-Fi Settings", onOpenWifi)
            ShortcutRow("Hotspot & Tethering Settings", onOpenHotspot)
            ShortcutRow("Android Auto Settings", onOpenAndroidAuto)
        }

        Text(
            text = "XL7 Connect v${BuildConfig.VERSION_NAME} • Offline • No Ads • Zero Background Services",
            style = MaterialTheme.typography.bodyMedium,
            color = AutoTextSecondary
        )
    }
}

@Composable
private fun ShortcutRow(label: String, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().height(46.dp),
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, AutoCardBorder)
    ) {
        Text(label, color = AutoTextPrimary)
    }
}
