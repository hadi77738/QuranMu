package com.quranapp.android.compose.theme.colors

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

class ThemeMonoColors : BaseColors() {
    override fun lightColors(): ColorScheme {
        return lightColorScheme(
            primary = Color(0xFF222524),
            onPrimary = Color(0xFFFFFFFF),
            primaryContainer = Color(0xFFE5E7E6),
            onPrimaryContainer = Color(0xFF141716),
            secondary = Color(0xFF78716C),
            onSecondary = Color(0xFFFFFFFF),
            secondaryContainer = Color(0xFFF0EFEB),
            onSecondaryContainer = Color(0xFF2A2725),
            tertiary = Color(0xFF4A4E4D),
            onTertiary = Color(0xFFFFFFFF),
            tertiaryContainer = Color(0xFFE1E4E3),
            onTertiaryContainer = Color(0xFF141615),
            error = Color(0xFFBA1A1A),
            onError = Color(0xFFFFFFFF),
            errorContainer = Color(0xFFFFDAD6),
            onErrorContainer = Color(0xFF410002),
            background = Color(0xFFF6F6F5),
            onBackground = Color(0xFF1D1F1E),
            surface = Color(0xFFFFFFFF),
            onSurface = Color(0xFF1D1F1E),
            surfaceVariant = Color(0xFFE2E4E3),
            onSurfaceVariant = Color(0xFF555958),
            outlineVariant = Color(0xFFDCDFD8),
            inverseOnSurface = Color(0xFFF3F3F2),
            inverseSurface = Color(0xFF2E3130),
            inversePrimary = Color(0xFFC7CAC9),
            surfaceContainer = Color(0xFFFFFFFF),
            surfaceContainerLow = Color(0xFFF2F2F1),
            surfaceContainerHigh = Color(0xFFEBEBEA),
        )
    }

    override fun darkColors(): ColorScheme {
        return darkColorScheme(
            primary = Color(0xFFE2E4E3),
            onPrimary = Color(0xFF1B1E1D),
            primaryContainer = Color(0xFF353938),
            onPrimaryContainer = Color(0xFFECEEED),
            secondary = Color(0xFFC4BFBA),
            onSecondary = Color(0xFF2F2C29),
            secondaryContainer = Color(0xFF474441),
            onSecondaryContainer = Color(0xFFEDEBE8),
            tertiary = Color(0xFFBFC4C3),
            onTertiary = Color(0xFF252928),
            tertiaryContainer = Color(0xFF3C4140),
            onTertiaryContainer = Color(0xFFE1E5E4),
            error = Color(0xFFFFB4AB),
            onError = Color(0xFF690005),
            errorContainer = Color(0xFF93000A),
            onErrorContainer = Color(0xFFFFDAD6),
            background = Color(0xFF0C0D0D),
            onBackground = Color(0xFFE5E7E6),
            surface = Color(0xFF161818),
            onSurface = Color(0xFFE5E7E6),
            surfaceVariant = Color(0xFF222625),
            onSurfaceVariant = Color(0xFFA1A6A5),
            outlineVariant = Color(0xFF2E3332),
            inverseOnSurface = Color(0xFF1D1F1E),
            inverseSurface = Color(0xFFE5E7E6),
            inversePrimary = Color(0xFF222524),
            surfaceContainerLow = Color(0xFF101212),
            surfaceContainer = Color(0xFF1A1C1C),
            surfaceContainerHigh = Color(0xFF242726),
        )
    }

    override fun lightExtendedColors(): QuranExtendedColors {
        return QuranExtendedColors(
            heroGradientStart = Color(0xFF2C302F),
            heroGradientMid = Color(0xFF1E2120),
            heroGradientEnd = Color(0xFF121414),
            heroAccent = Color(0xFFD4A359),
            onHeroAccent = Color(0xFF261802),
            heroMutedText = Color(0xFFD5D8D7),
            cardBorder = Color(0xFFDCDFD8),
        )
    }

    override fun darkExtendedColors(): QuranExtendedColors {
        return QuranExtendedColors(
            heroGradientStart = Color(0xFF252928),
            heroGradientMid = Color(0xFF1A1D1C),
            heroGradientEnd = Color(0xFF0F1111),
            heroAccent = Color(0xFFE5B56E),
            onHeroAccent = Color(0xFF261802),
            heroMutedText = Color(0xFFB6BCBA),
            cardBorder = Color(0xFF2E3332),
        )
    }
}
