package com.xl7connect.ui

import android.content.Context
import android.content.Intent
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
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.xl7connect.connection.ConnectionManager
import com.xl7connect.model.DashboardUiState
import com.xl7connect.ui.theme.AutoBlack
import com.xl7connect.ui.theme.AutoCardBorder
import com.xl7connect.ui.theme.AutoRed
import com.xl7connect.ui.theme.AutoSurface
import com.xl7connect.ui.theme.AutoTextPrimary
import com.xl7connect.ui.theme.AutoTextSecondary
import com.xl7connect.ui.theme.StatusConnectedGreen
import com.xl7connect.ui.theme.StatusErrorRed
import com.xl7connect.ui.theme.StatusWaitingYellow

@Composable
fun SplitScreenGuide(
    state: DashboardUiState,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var parkedConfirmed by remember { mutableStateOf(false) }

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
                text = "SPLIT SCREEN GUIDE",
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

        // Safety & Android Auto official policy notice
        InfoBox(
            title = "Safety & Official Android Auto Policy",
            borderColor = StatusErrorRed,
            content = "Android Auto officially blocks YouTube video playback while driving to prevent driver distraction. " +
                "XL7 Connect does NOT bypass Android Auto safety restrictions.\n\n" +
                "Video playback (YouTube) must ONLY be used when the vehicle is safely parked on a head unit or Android device that officially supports multi-window video."
        )

        // Device multi-window status
        val mwStatusText = if (state.isInMultiWindow) {
            "Active: This device is currently in Multi-Window (Split Screen) mode."
        } else {
            "Inactive: Enter Android Split Screen from Recent Apps (Overview) to run two apps side-by-side."
        }
        InfoBox(
            title = "Device Multi-Window Status",
            borderColor = if (state.isInMultiWindow) StatusConnectedGreen else StatusWaitingYellow,
            content = "$mwStatusText\n\n" +
                "Google Maps installed: ${if (state.mapsInstalled) "Yes" else "No"}\n" +
                "YouTube installed: ${if (state.youtubeInstalled) "Yes" else "No"}"
        )

        // OEM Head Unit vs Android OS Head Unit explanation
        InfoBox(
            title = "Target Layout: Maps (Left) + YouTube (Right)",
            borderColor = AutoCardBorder,
            content = "1. On Android OS Aftermarket Head Units or Tablets (while parked):\n" +
                "   - Open Recent Apps -> choose Split Screen.\n" +
                "   - Place Google Maps on the left and YouTube on the right.\n\n" +
                "2. On Suzuki XL7 OEM Head Unit (Factory SmartPlay):\n" +
                "   - Factory OEM head units do not grant third-party phone apps permission to control head unit split screen.\n" +
                "   - Official alternative: Use Android Auto Coolwalk split screen for Google Maps + Music/Audio while driving, and use the head unit's built-in multimedia mode for video only when parked."
        )

        // Parked safety confirmation before enabling adjacent app launch
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(10.dp))
                .background(AutoSurface)
                .border(1.dp, AutoCardBorder, RoundedCornerShape(10.dp))
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = parkedConfirmed,
                onCheckedChange = { parkedConfirmed = it },
                colors = CheckboxDefaults.colors(
                    checkedColor = AutoRed,
                    uncheckedColor = AutoTextSecondary
                )
            )
            Text(
                text = "I confirm the vehicle is safely parked before launching multimedia apps.",
                style = MaterialTheme.typography.bodyMedium,
                color = AutoTextPrimary
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Button(
                onClick = { launchApp(context, ConnectionManager.MAPS_PACKAGE, state.isInMultiWindow) },
                enabled = state.mapsInstalled,
                modifier = Modifier.weight(1f).height(52.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AutoRed)
            ) {
                Text("Open Maps", color = Color.White)
            }
            Button(
                onClick = { launchApp(context, ConnectionManager.YOUTUBE_PACKAGE, state.isInMultiWindow) },
                enabled = state.youtubeInstalled && parkedConfirmed,
                modifier = Modifier.weight(1f).height(52.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AutoRed)
            ) {
                Text("Open YouTube", color = Color.White)
            }
        }
    }
}

@Composable
private fun InfoBox(
    title: String,
    borderColor: Color,
    content: String
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(AutoSurface)
            .border(1.dp, borderColor, RoundedCornerShape(10.dp))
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
            text = content,
            style = MaterialTheme.typography.bodyMedium,
            color = AutoTextSecondary
        )
    }
}

private fun launchApp(context: Context, packageName: String, launchAdjacent: Boolean) {
    val intent = context.packageManager.getLaunchIntentForPackage(packageName) ?: return
    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    if (launchAdjacent) {
        intent.addFlags(Intent.FLAG_ACTIVITY_LAUNCH_ADJACENT)
    }
    runCatching { context.startActivity(intent) }
}
