package com.xl7connect.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.xl7connect.ui.theme.AutoBlack
import com.xl7connect.ui.theme.AutoCardBorder
import com.xl7connect.ui.theme.AutoRed
import com.xl7connect.ui.theme.AutoSurface
import com.xl7connect.ui.theme.AutoTextPrimary
import com.xl7connect.ui.theme.AutoTextSecondary
import com.xl7connect.ui.theme.StatusWaitingYellow

@Composable
fun ConnectionGuideScreen(
    onBack: () -> Unit,
    onOpenHotspot: () -> Unit,
    onOpenBluetooth: () -> Unit,
    onOpenWifi: () -> Unit,
    onOpenAndroidAuto: () -> Unit
) {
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
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "CONNECTION GUIDE",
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

        GuideCard(
            title = "Important: Hotspot vs Wireless Android Auto",
            accentBorder = StatusWaitingYellow,
            body = "Wi-Fi Hotspot shares internet from your phone to the head unit.\n" +
                "Wireless Android Auto uses a dedicated 5 GHz Wi-Fi P2P link managed by Android Auto.\n" +
                "Most smartphones cannot run both at the same time. Turn off Hotspot when using Wireless Android Auto."
        )

        GuideCard(
            title = "A. Wi-Fi Hotspot (Internet Sharing)",
            body = "1. Open Android Hotspot settings using the button below.\n" +
                "2. Enable Personal Hotspot (Android 10+ requires manual toggle for security).\n" +
                "3. On Suzuki XL7 head unit (if Wi-Fi capable), select your phone hotspot SSID and enter the password.\n" +
                "4. Head unit now has internet access for built-in apps."
        ) {
            Button(
                onClick = onOpenHotspot,
                modifier = Modifier.fillMaxWidth().height(48.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AutoRed)
            ) {
                Text("Open Hotspot Settings", color = Color.White)
            }
        }

        GuideCard(
            title = "B. Wireless Android Auto",
            body = "1. Ensure Suzuki XL7 head unit (or compatible wireless adapter) supports Wireless Android Auto.\n" +
                "2. Turn on Bluetooth and pair your phone with the head unit.\n" +
                "3. Keep Wi-Fi ON (do not turn on Hotspot).\n" +
                "4. Open Android Auto settings and enable Wireless Android Auto.\n" +
                "5. Android Auto will automatically establish the 5 GHz projection link."
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = onOpenBluetooth,
                    modifier = Modifier.weight(1f).height(46.dp),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, AutoRed)
                ) {
                    Text("Bluetooth", color = AutoTextPrimary)
                }
                OutlinedButton(
                    onClick = onOpenWifi,
                    modifier = Modifier.weight(1f).height(46.dp),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, AutoCardBorder)
                ) {
                    Text("Wi-Fi", color = AutoTextPrimary)
                }
                OutlinedButton(
                    onClick = onOpenAndroidAuto,
                    modifier = Modifier.weight(1f).height(46.dp),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, AutoCardBorder)
                ) {
                    Text("Android Auto", color = AutoTextPrimary)
                }
            }
        }

        GuideCard(
            title = "C. USB Cable Connection",
            body = "1. Use a short, high-quality USB data cable (avoid charge-only cables).\n" +
                "2. Plug into Suzuki XL7 primary USB data port on the center console.\n" +
                "3. Unlock your phone and select 'File Transfer / Android Auto' if prompted.\n" +
                "4. If Dashboard shows red 'Charging Only', replace the cable or clean the USB port."
        )

        GuideCard(
            title = "D. Head Unit Server (Android Auto Developer Mode)",
            accentBorder = AutoRed,
            body = "Needed when connecting to aftermarket Android head units (e.g. Headunit Reloaded / Wi-Fi mode).\n" +
                "Android restricts third-party apps from starting Android Auto's internal server automatically, so follow these quick steps:\n\n" +
                "1. Tap 'Open Android Auto Settings' below (if App Info opens, tap 'Additional settings in the app').\n" +
                "2. Scroll to 'Version' at the bottom and tap it 10 times -> tap OK to enable Developer settings.\n" +
                "3. Tap the 3-dot menu (top-right) -> 'Developer settings' -> 'Start head unit server'."
        ) {
            Button(
                onClick = onOpenAndroidAuto,
                modifier = Modifier.fillMaxWidth().height(48.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AutoRed)
            ) {
                Text("Open Android Auto Settings", color = Color.White)
            }
        }
    }
}

@Composable
private fun GuideCard(
    title: String,
    body: String,
    accentBorder: Color = AutoCardBorder,
    actions: @Composable (() -> Unit)? = null
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(AutoSurface)
            .border(1.dp, accentBorder, RoundedCornerShape(10.dp))
            .padding(14.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = AutoTextPrimary
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = body,
            style = MaterialTheme.typography.bodyMedium,
            color = AutoTextSecondary
        )
        if (actions != null) {
            Spacer(modifier = Modifier.height(10.dp))
            actions()
        }
    }
}
