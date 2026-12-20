package com.quranapp.android.compose.theme.colors

import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class QuranExtendedColors(
    val heroGradientStart: Color,
    val heroGradientMid: Color,
    val heroGradientEnd: Color,
    val heroAccent: Color,           // Warna aksen kontras di atas Hero/Widget (mis. Warm Gold / Amber / Champagne)
    val onHeroAccent: Color,         // Warna teks di atas pill aktif heroAccent
    val heroMutedText: Color,        // Teks sekunder di atas Hero/Widget
    val cardBorder: Color,           // Garis tepi halus 1dp untuk kartu permukaan
)

val LocalExtendedColors = staticCompositionLocalOf {
    QuranExtendedColors(
        heroGradientStart = Color(0xFF0D6950),
        heroGradientMid = Color(0xFF074535),
        heroGradientEnd = Color(0xFF053327),
        heroAccent = Color(0xFFE0A948),
        onHeroAccent = Color(0xFF2B1D02),
        heroMutedText = Color(0xFFC4E6DA),
        cardBorder = Color(0xFFDFE5E2),
    )
}

abstract class BaseColors {
    abstract fun lightColors(): ColorScheme
    abstract fun darkColors(): ColorScheme
    abstract fun lightExtendedColors(): QuranExtendedColors
    abstract fun darkExtendedColors(): QuranExtendedColors
}
