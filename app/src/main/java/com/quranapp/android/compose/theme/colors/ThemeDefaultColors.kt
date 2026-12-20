package com.quranapp.android.compose.theme.colors

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

class ThemeDefaultColors : BaseColors() {
    override fun lightColors(): ColorScheme {
        return lightColorScheme(
            primary = Color(0xFF0A5C46),
            onPrimary = Color(0xFFFFFFFF),
            primaryContainer = Color(0xFFD6EDE3),
            onPrimaryContainer = Color(0xFF023628),
            secondary = Color(0xFFC8922A),
            onSecondary = Color(0xFFFFFFFF),
            secondaryContainer = Color(0xFFFDF0D5),
            onSecondaryContainer = Color(0xFF382300),
            tertiary = Color(0xFF1B6B56),
            onTertiary = Color(0xFFFFFFFF),
            tertiaryContainer = Color(0xFFCEECE1),
            onTertiaryContainer = Color(0xFF03261E),
            error = Color(0xFFBA1A1A),
            onError = Color(0xFFFFFFFF),
            errorContainer = Color(0xFFFFDAD6),
            onErrorContainer = Color(0xFF410002),
            background = Color(0xFFF5F7F5),
            onBackground = Color(0xFF18221E),
            surface = Color(0xFFFFFFFF),
            onSurface = Color(0xFF18221E),
            surfaceVariant = Color(0xFFE2EBE5),
            onSurfaceVariant = Color(0xFF4E635B),
            outlineVariant = Color(0xFFDFE5E2),
            inverseOnSurface = Color(0xFFF0F4F1),
            inverseSurface = Color(0xFF2C3430),
            inversePrimary = Color(0xFF2DD4A1),
            surfaceContainer = Color(0xFFFFFFFF),
            surfaceContainerLow = Color(0xFFF3F6F4),
            surfaceContainerHigh = Color(0xFFECF1EE),
        )
    }

    override fun darkColors(): ColorScheme {
        return darkColorScheme(
            primary = Color(0xFF2DD4A1),
            onPrimary = Color(0xFF003828),
            primaryContainer = Color(0xFF064B38),
            onPrimaryContainer = Color(0xFFB5F5DE),
            secondary = Color(0xFFF5C067),
            onSecondary = Color(0xFF402A00),
            secondaryContainer = Color(0xFF4A3408),
            onSecondaryContainer = Color(0xFFFDE4B8),
            tertiary = Color(0xFF5BE3B9),
            onTertiary = Color(0xFF003827),
            tertiaryContainer = Color(0xFF0E4A3B),
            onTertiaryContainer = Color(0xFFB5F6DF),
            error = Color(0xFFFFB4AB),
            onError = Color(0xFF690005),
            errorContainer = Color(0xFF93000A),
            onErrorContainer = Color(0xFFFFDAD6),
            background = Color(0xFF0A1210),
            onBackground = Color(0xFFE2EBE6),
            surface = Color(0xFF121E1A),
            onSurface = Color(0xFFE2EBE6),
            surfaceVariant = Color(0xFF1A2A25),
            onSurfaceVariant = Color(0xFF97AEA4),
            outlineVariant = Color(0xFF24332E),
            inverseOnSurface = Color(0xFF18221E),
            inverseSurface = Color(0xFFE2EBE6),
            inversePrimary = Color(0xFF0A5C46),
            surfaceContainerLow = Color(0xFF0E1715),
            surfaceContainer = Color(0xFF14221D),
            surfaceContainerHigh = Color(0xFF1B2C26),
        )
    }

    override fun lightExtendedColors(): QuranExtendedColors {
        return QuranExtendedColors(
            heroGradientStart = Color(0xFF0D6950),
            heroGradientMid = Color(0xFF074535),
            heroGradientEnd = Color(0xFF053327),
            heroAccent = Color(0xFFE0A948),
            onHeroAccent = Color(0xFF2B1D02),
            heroMutedText = Color(0xFFC4E6DA),
            cardBorder = Color(0xFFDFE5E2),
        )
    }

    override fun darkExtendedColors(): QuranExtendedColors {
        return QuranExtendedColors(
            heroGradientStart = Color(0xFF104A3B),
            heroGradientMid = Color(0xFF093126),
            heroGradientEnd = Color(0xFF041913),
            heroAccent = Color(0xFFF5C067),
            onHeroAccent = Color(0xFF2E1C00),
            heroMutedText = Color(0xFF9ECEBE),
            cardBorder = Color(0xFF24332E),
        )
    }
}
