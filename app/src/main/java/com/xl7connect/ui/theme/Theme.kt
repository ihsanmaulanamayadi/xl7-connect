package com.xl7connect.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val AutoBlack = Color(0xFF000000)
val AutoSurface = Color(0xFF121212)
val AutoCardBorder = Color(0xFF262626)
val AutoRed = Color(0xFFD32F2F)
val AutoRedDark = Color(0xFFB71C1C)
val AutoTextPrimary = Color(0xFFFFFFFF)
val AutoTextSecondary = Color(0xFFB0B0B0)

val StatusConnectedGreen = Color(0xFF4CAF50)
val StatusDisconnectedGray = Color(0xFF757575)
val StatusWaitingYellow = Color(0xFFFFC107)
val StatusErrorRed = Color(0xFFEF5350)

private val XL7ColorScheme = darkColorScheme(
    primary = AutoRed,
    onPrimary = Color.White,
    secondary = AutoRedDark,
    onSecondary = Color.White,
    background = AutoBlack,
    onBackground = AutoTextPrimary,
    surface = AutoSurface,
    onSurface = AutoTextPrimary,
    surfaceVariant = Color(0xFF1A1A1A),
    onSurfaceVariant = AutoTextSecondary,
    error = StatusErrorRed,
    onError = Color.White
)

private val XL7Typography = Typography(
    headlineSmall = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp,
        letterSpacing = 0.5.sp
    ),
    titleMedium = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp
    ),
    bodyMedium = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp
    ),
    labelLarge = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 15.sp,
        letterSpacing = 0.3.sp
    )
)

@Composable
fun XL7ConnectTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = XL7ColorScheme,
        typography = XL7Typography,
        content = content
    )
}
