package com.quranapp.android.compose.theme.colors

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

class ThemeBlueColors : BaseColors() {
    override fun lightColors(): ColorScheme {
        return lightColorScheme(
            primary = Color(0xFF164E78),
            onPrimary = Color(0xFFFFFFFF),
            primaryContainer = Color(0xFFD3E4F4),
            onPrimaryContainer = Color(0xFF001D36),
            secondary = Color(0xFFC9963B),
            onSecondary = Color(0xFFFFFFFF),
            secondaryContainer = Color(0xFFFDF0D5),
            onSecondaryContainer = Color(0xFF382300),
            tertiary = Color(0xFF2C5E7A),
            onTertiary = Color(0xFFFFFFFF),
            tertiaryContainer = Color(0xFFD4E8F5),
            onTertiaryContainer = Color(0xFF072436),
            error = Color(0xFFBA1A1A),
            onError = Color(0xFFFFFFFF),
            errorContainer = Color(0xFFFFDAD6),
            onErrorContainer = Color(0xFF410002),
            background = Color(0xFFF4F7FA),
            onBackground = Color(0xFF162028),
            surface = Color(0xFFFFFFFF),
            onSurface = Color(0xFF162028),
            surfaceVariant = Color(0xFFDFE6ED),
            onSurfaceVariant = Color(0xFF4C5B67),
            outlineVariant = Color(0xFFD6DFE7),
            inverseOnSurface = Color(0xFFF1F5F9),
            inverseSurface = Color(0xFF2B333B),
            inversePrimary = Color(0xFF86C3F7),
            surfaceContainer = Color(0xFFFFFFFF),
            surfaceContainerLow = Color(0xFFF0F4F8),
            surfaceContainerHigh = Color(0xFFE7EEF5),
        )
    }

    override fun darkColors(): ColorScheme {
        return darkColorScheme(
            primary = Color(0xFF86C3F7),
            onPrimary = Color(0xFF003357),
            primaryContainer = Color(0xFF004B7B),
            onPrimaryContainer = Color(0xFFCBE6FF),
            secondary = Color(0xFFF6C268),
            onSecondary = Color(0xFF412C00),
            secondaryContainer = Color(0xFF5B4006),
            onSecondaryContainer = Color(0xFFFDE4B5),
            tertiary = Color(0xFF9DD4F8),
            onTertiary = Color(0xFF00344F),
            tertiaryContainer = Color(0xFF114C6E),
            onTertiaryContainer = Color(0xFFCDE8FD),
            error = Color(0xFFFFB4AB),
            onError = Color(0xFF690005),
            errorContainer = Color(0xFF93000A),
            onErrorContainer = Color(0xFFFFDAD6),
            background = Color(0xFF0B1117),
            onBackground = Color(0xFFE2E9F0),
            surface = Color(0xFF131C26),
            onSurface = Color(0xFFE2E9F0),
            surfaceVariant = Color(0xFF1B2836),
            onSurfaceVariant = Color(0xFF94A5B5),
            outlineVariant = Color(0xFF243444),
            inverseOnSurface = Color(0xFF162028),
            inverseSurface = Color(0xFFE2E9F0),
            inversePrimary = Color(0xFF164E78),
            surfaceContainerLow = Color(0xFF0F1720),
            surfaceContainer = Color(0xFF16212D),
            surfaceContainerHigh = Color(0xFF1D2B3A),
        )
    }

    override fun lightExtendedColors(): QuranExtendedColors {
        return QuranExtendedColors(
            heroGradientStart = Color(0xFF1A5A8A),
            heroGradientMid = Color(0xFF134266),
            heroGradientEnd = Color(0xFF0C2D47),
            heroAccent = Color(0xFFE5AA4A),
            onHeroAccent = Color(0xFF332000),
            heroMutedText = Color(0xFFCBE1F5),
            cardBorder = Color(0xFFD6DFE7),
        )
    }

    override fun darkExtendedColors(): QuranExtendedColors {
        return QuranExtendedColors(
            heroGradientStart = Color(0xFF154469),
            heroGradientMid = Color(0xFF0E304B),
            heroGradientEnd = Color(0xFF071B2B),
            heroAccent = Color(0xFFF6C268),
            onHeroAccent = Color(0xFF332000),
            heroMutedText = Color(0xFFA5C9E6),
            cardBorder = Color(0xFF243444),
        )
    }
}
