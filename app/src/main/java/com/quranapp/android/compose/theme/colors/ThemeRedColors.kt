package com.quranapp.android.compose.theme.colors

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

class ThemeRedColors : BaseColors() {
    override fun lightColors(): ColorScheme {
        return lightColorScheme(
            primary = Color(0xFF8F3529),
            onPrimary = Color(0xFFFFFFFF),
            primaryContainer = Color(0xFFFDDCD7),
            onPrimaryContainer = Color(0xFF3B0B05),
            secondary = Color(0xFFC4913A),
            onSecondary = Color(0xFFFFFFFF),
            secondaryContainer = Color(0xFFFDEFD5),
            onSecondaryContainer = Color(0xFF382300),
            tertiary = Color(0xFF6B603D),
            onTertiary = Color(0xFFFFFFFF),
            tertiaryContainer = Color(0xFFF3E7C2),
            onTertiaryContainer = Color(0xFF241D05),
            error = Color(0xFFBA1A1A),
            onError = Color(0xFFFFFFFF),
            errorContainer = Color(0xFFFFDAD6),
            onErrorContainer = Color(0xFF410002),
            background = Color(0xFFFAF6F4),
            onBackground = Color(0xFF231A18),
            surface = Color(0xFFFFFFFF),
            onSurface = Color(0xFF231A18),
            surfaceVariant = Color(0xFFECE0DD),
            onSurfaceVariant = Color(0xFF5B4F4D),
            outlineVariant = Color(0xFFE2D6D3),
            inverseOnSurface = Color(0xFFF9F0EE),
            inverseSurface = Color(0xFF342826),
            inversePrimary = Color(0xFFFFB3A9),
            surfaceContainer = Color(0xFFFFFFFF),
            surfaceContainerLow = Color(0xFFF6F0EE),
            surfaceContainerHigh = Color(0xFFEFE8E5),
        )
    }

    override fun darkColors(): ColorScheme {
        return darkColorScheme(
            primary = Color(0xFFFFB3A9),
            onPrimary = Color(0xFF561D15),
            primaryContainer = Color(0xFF73291F),
            onPrimaryContainer = Color(0xFFFFDAD5),
            secondary = Color(0xFFF4C16B),
            onSecondary = Color(0xFF3E2800),
            secondaryContainer = Color(0xFF583B05),
            onSecondaryContainer = Color(0xFFFDE3B2),
            tertiary = Color(0xFFD6C89F),
            onTertiary = Color(0xFF3A3114),
            tertiaryContainer = Color(0xFF524828),
            onTertiaryContainer = Color(0xFFF3E4BA),
            error = Color(0xFFFFB4AB),
            onError = Color(0xFF690005),
            errorContainer = Color(0xFF93000A),
            onErrorContainer = Color(0xFFFFDAD6),
            background = Color(0xFF160E0D),
            onBackground = Color(0xFFEDE3E1),
            surface = Color(0xFF231715),
            onSurface = Color(0xFFEDE3E1),
            surfaceVariant = Color(0xFF322220),
            onSurfaceVariant = Color(0xFFAFA29F),
            outlineVariant = Color(0xFF3F2D2B),
            inverseOnSurface = Color(0xFF231A18),
            inverseSurface = Color(0xFFEDE3E1),
            inversePrimary = Color(0xFF8F3529),
            surfaceContainerLow = Color(0xFF1B1110),
            surfaceContainer = Color(0xFF261917),
            surfaceContainerHigh = Color(0xFF30201D),
        )
    }

    override fun lightExtendedColors(): QuranExtendedColors {
        return QuranExtendedColors(
            heroGradientStart = Color(0xFF96382B),
            heroGradientMid = Color(0xFF70271D),
            heroGradientEnd = Color(0xFF4A1811),
            heroAccent = Color(0xFFE2A746),
            onHeroAccent = Color(0xFF2E1B00),
            heroMutedText = Color(0xFFF9D5CE),
            cardBorder = Color(0xFFE2D6D3),
        )
    }

    override fun darkExtendedColors(): QuranExtendedColors {
        return QuranExtendedColors(
            heroGradientStart = Color(0xFF782B20),
            heroGradientMid = Color(0xFF561D16),
            heroGradientEnd = Color(0xFF35100B),
            heroAccent = Color(0xFFF4C16B),
            onHeroAccent = Color(0xFF2E1B00),
            heroMutedText = Color(0xFFE2B7B0),
            cardBorder = Color(0xFF3F2D2B),
        )
    }
}
