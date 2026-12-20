package com.quranapp.android.compose.theme.colors

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

class ThemeYellowColors : BaseColors() {
    override fun lightColors(): ColorScheme {
        return lightColorScheme(
            primary = Color(0xFF8C5E1A),
            onPrimary = Color(0xFFFFFFFF),
            primaryContainer = Color(0xFFFBE8C8),
            onPrimaryContainer = Color(0xFF331F00),
            secondary = Color(0xFFB88328),
            onSecondary = Color(0xFFFFFFFF),
            secondaryContainer = Color(0xFFFCEECB),
            onSecondaryContainer = Color(0xFF3B2700),
            tertiary = Color(0xFF6B5838),
            onTertiary = Color(0xFFFFFFFF),
            tertiaryContainer = Color(0xFFF5E4C4),
            onTertiaryContainer = Color(0xFF261D09),
            error = Color(0xFFBA1A1A),
            onError = Color(0xFFFFFFFF),
            errorContainer = Color(0xFFFFDAD6),
            onErrorContainer = Color(0xFF410002),
            background = Color(0xFFFAF6EE),
            onBackground = Color(0xFF241D14),
            surface = Color(0xFFFFFDF8),
            onSurface = Color(0xFF241D14),
            surfaceVariant = Color(0xFFEBE3D3),
            onSurfaceVariant = Color(0xFF5E523F),
            outlineVariant = Color(0xFFE4DAC7),
            inverseOnSurface = Color(0xFFFAF6EE),
            inverseSurface = Color(0xFF352D21),
            inversePrimary = Color(0xFFF3C068),
            surfaceContainer = Color(0xFFFFFDF8),
            surfaceContainerLow = Color(0xFFF7F2E6),
            surfaceContainerHigh = Color(0xFFF0E9DA),
        )
    }

    override fun darkColors(): ColorScheme {
        return darkColorScheme(
            primary = Color(0xFFF3C068),
            onPrimary = Color(0xFF472D00),
            primaryContainer = Color(0xFF674309),
            onPrimaryContainer = Color(0xFFFFDE9F),
            secondary = Color(0xFFDFC17A),
            onSecondary = Color(0xFF3C2C00),
            secondaryContainer = Color(0xFF533F0F),
            onSecondaryContainer = Color(0xFFFDE4B2),
            tertiary = Color(0xFFD7C29E),
            onTertiary = Color(0xFF3B2E15),
            tertiaryContainer = Color(0xFF524429),
            onTertiaryContainer = Color(0xFFF4DEBA),
            error = Color(0xFFFFB4AB),
            onError = Color(0xFF690005),
            errorContainer = Color(0xFF93000A),
            onErrorContainer = Color(0xFFFFDAD6),
            background = Color(0xFF14110B),
            onBackground = Color(0xFFEBE3D7),
            surface = Color(0xFF1F1A12),
            onSurface = Color(0xFFEBE3D7),
            surfaceVariant = Color(0xFF2D251B),
            onSurfaceVariant = Color(0xFFB5A793),
            outlineVariant = Color(0xFF3A3124),
            inverseOnSurface = Color(0xFF241D14),
            inverseSurface = Color(0xFFEBE3D7),
            inversePrimary = Color(0xFF8C5E1A),
            surfaceContainerLow = Color(0xFF18140E),
            surfaceContainer = Color(0xFF241F16),
            surfaceContainerHigh = Color(0xFF2D271D),
        )
    }

    override fun lightExtendedColors(): QuranExtendedColors {
        return QuranExtendedColors(
            heroGradientStart = Color(0xFF6E4711),
            heroGradientMid = Color(0xFF52340B),
            heroGradientEnd = Color(0xFF3A2406),
            heroAccent = Color(0xFFF0BD5D),
            onHeroAccent = Color(0xFF362000),
            heroMutedText = Color(0xFFF5E4C7),
            cardBorder = Color(0xFFE4DAC7),
        )
    }

    override fun darkExtendedColors(): QuranExtendedColors {
        return QuranExtendedColors(
            heroGradientStart = Color(0xFF54370D),
            heroGradientMid = Color(0xFF3D2708),
            heroGradientEnd = Color(0xFF261803),
            heroAccent = Color(0xFFF3C068),
            onHeroAccent = Color(0xFF362000),
            heroMutedText = Color(0xFFDEC59E),
            cardBorder = Color(0xFF3A3124),
        )
    }
}
