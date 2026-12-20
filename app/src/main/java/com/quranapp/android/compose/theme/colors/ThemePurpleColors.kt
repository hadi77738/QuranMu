package com.quranapp.android.compose.theme.colors

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

class ThemePurpleColors : BaseColors() {
    override fun lightColors(): ColorScheme {
        return lightColorScheme(
            primary = Color(0xFF523873),
            onPrimary = Color(0xFFFFFFFF),
            primaryContainer = Color(0xFFEADBFC),
            onPrimaryContainer = Color(0xFF261042),
            secondary = Color(0xFFC99A49),
            onSecondary = Color(0xFFFFFFFF),
            secondaryContainer = Color(0xFFFDF0D7),
            onSecondaryContainer = Color(0xFF382300),
            tertiary = Color(0xFF6B4D82),
            onTertiary = Color(0xFFFFFFFF),
            tertiaryContainer = Color(0xFFF1DCFD),
            onTertiaryContainer = Color(0xFF29103D),
            error = Color(0xFFBA1A1A),
            onError = Color(0xFFFFFFFF),
            errorContainer = Color(0xFFFFDAD6),
            onErrorContainer = Color(0xFF410002),
            background = Color(0xFFF7F5F9),
            onBackground = Color(0xFF1E1A22),
            surface = Color(0xFFFFFFFF),
            onSurface = Color(0xFF1E1A22),
            surfaceVariant = Color(0xFFE6E0EB),
            onSurfaceVariant = Color(0xFF554E5B),
            outlineVariant = Color(0xFFDED7E4),
            inverseOnSurface = Color(0xFFF4F0F8),
            inverseSurface = Color(0xFF312C36),
            inversePrimary = Color(0xFFD3B0FA),
            surfaceContainer = Color(0xFFFFFFFF),
            surfaceContainerLow = Color(0xFFF3F0F6),
            surfaceContainerHigh = Color(0xFFEBE6EE),
        )
    }

    override fun darkColors(): ColorScheme {
        return darkColorScheme(
            primary = Color(0xFFD3B0FA),
            onPrimary = Color(0xFF391D57),
            primaryContainer = Color(0xFF523275),
            onPrimaryContainer = Color(0xFFECD8FF),
            secondary = Color(0xFFF4C571),
            onSecondary = Color(0xFF3E2800),
            secondaryContainer = Color(0xFF583B06),
            onSecondaryContainer = Color(0xFFFDE3B2),
            tertiary = Color(0xFFE2C2FB),
            onTertiary = Color(0xFF3E2356),
            tertiaryContainer = Color(0xFF573970),
            onTertiaryContainer = Color(0xFFF3E2FF),
            error = Color(0xFFFFB4AB),
            onError = Color(0xFF690005),
            errorContainer = Color(0xFF93000A),
            onErrorContainer = Color(0xFFFFDAD6),
            background = Color(0xFF110E17),
            onBackground = Color(0xFFE9E4ED),
            surface = Color(0xFF1B1624),
            onSurface = Color(0xFFE9E4ED),
            surfaceVariant = Color(0xFF272132),
            onSurfaceVariant = Color(0xFFA69EAF),
            outlineVariant = Color(0xFF332B3F),
            inverseOnSurface = Color(0xFF1E1A22),
            inverseSurface = Color(0xFFE9E4ED),
            inversePrimary = Color(0xFF523873),
            surfaceContainerLow = Color(0xFF16121E),
            surfaceContainer = Color(0xFF1E1929),
            surfaceContainerHigh = Color(0xFF262033),
        )
    }

    override fun lightExtendedColors(): QuranExtendedColors {
        return QuranExtendedColors(
            heroGradientStart = Color(0xFF5E4082),
            heroGradientMid = Color(0xFF452C63),
            heroGradientEnd = Color(0xFF2C1B42),
            heroAccent = Color(0xFFE5AB4E),
            onHeroAccent = Color(0xFF301C00),
            heroMutedText = Color(0xFFE7D8F7),
            cardBorder = Color(0xFFDED7E4),
        )
    }

    override fun darkExtendedColors(): QuranExtendedColors {
        return QuranExtendedColors(
            heroGradientStart = Color(0xFF472D66),
            heroGradientMid = Color(0xFF321E4A),
            heroGradientEnd = Color(0xFF1E102E),
            heroAccent = Color(0xFFF4C571),
            onHeroAccent = Color(0xFF301C00),
            heroMutedText = Color(0xFFC7B5DC),
            cardBorder = Color(0xFF332B3F),
        )
    }
}
