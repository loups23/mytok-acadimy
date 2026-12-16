package com.mytok.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.typographyFrom
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.googlefonts.GoogleFont
import androidx.compose.ui.text.googlefonts.Font
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.mytok.app.R

val CyberCyan = Color(0xFF00FFF5)
val CyberMagenta = Color(0xFFFF00FF)
val CyberViolet = Color(0xFF9D00FF)
val DarkBase = Color(0xFF05050A)
val DarkCard = Color(0xFF0D0F1D)
val TextMain = Color(0xFFF0F4FC)
val TextMuted = Color(0xFF8C9BB5)

private val provider = GoogleFont.Provider(
    providerAuthority = "com.google.android.gms.fonts",
    providerPackage = "com.google.android.gms",
    certificates = R.array.com_google_android_gms_fonts_certs
)

val OrbitronFont = FontFamily(Font(googleFont = GoogleFont("Orbitron"), fontProvider = provider))
val RajdhaniFont = FontFamily(Font(googleFont = GoogleFont("Rajdhani"), fontProvider = provider))

private val DarkColors = darkColorScheme(
    primary = CyberCyan,
    secondary = CyberViolet,
    background = DarkBase,
    surface = DarkCard,
    onPrimary = Color.Black,
    onBackground = TextMain,
    onSurface = TextMain
)

val AppTypography = androidx.compose.material3.Typography(
    headlineLarge = TextStyle(fontFamily = OrbitronFont, fontWeight = FontWeight.Bold, fontSize = 24.sp),
    bodyMedium = TextStyle(fontFamily = RajdhaniFont, fontWeight = FontWeight.Normal, fontSize = 16.sp),
    labelMedium = TextStyle(fontFamily = RajdhaniFont, fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
)

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColors,
        typography = AppTypography,
        content = content
    )
}