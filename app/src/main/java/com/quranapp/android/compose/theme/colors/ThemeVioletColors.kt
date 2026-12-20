package com.quranapp.android.compose.theme.colors

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

class ThemeVioletColors : BaseColors() {
    override fun lightColors(): ColorScheme {
        return lightColorScheme(
            primary = Color(0xFF394685),
            onPrimary = Color(0xFFFFFFFF),
            primaryContainer = Color(0xFFDFE2F9),
            onPrimaryContainer = Color(0xFF101948),
            secondary = Color(0xFFC78865),
            onSecondary = Color(0xFFFFFFFF),
            secondaryContainer = Color(0xFFFBEADB),
            onSecondaryContainer = Color(0xFF381C08),
            tertiary = Color(0xFF4C588F),
            onTertiary = Color(0xFFFFFFFF),
            tertiaryContainer = Color(0xFFE2E4FA),
            onTertiaryContainer = Color(0xFF19204A),
            error = Color(0xFFBA1A1A),
            onError = Color(0xFFFFFFFF),
            errorContainer = Color(0xFFFFDAD6),
            onErrorContainer = Color(0xFF410002),
            background = Color(0xFFF5F6FA),
            onBackground = Color(0xFF181B24),
            surface = Color(0xFFFFFFFF),
            onSurface = Color(0xFF181B24),
            surfaceVariant = Color(0xFFE2E3EB),
            onSurfaceVariant = Color(0xFF50525E),
            outlineVariant = Color(0xFFD8D9E3),
            inverseOnSurface = Color(0xFFF2F3FB),
            inverseSurface = Color(0xFF2D3039),
            inversePrimary = Color(0xFFB9C3FF),
            surfaceContainer = Color(0xFFFFFFFF),
            surfaceContainerLow = Color(0xFFF1F2F8),
            surfaceContainerHigh = Color(0xFFE9EAF2),
        )
    }

    override fun darkColors(): ColorScheme {
        return darkColorScheme(
            primary = Color(0xFFB9C3FF),
            onPrimary = Color(0xFF1E2B67),
            primaryContainer = Color(0xFF364483),
            onPrimaryContainer = Color(0xFFDFE2FF),
            secondary = Color(0xFFE6A681),
            onSecondary = Color(0xFF44210A),
            secondaryContainer = Color(0xFF5E341B),
            onSecondaryContainer = Color(0xFFFFDCC9),
            tertiary = Color(0xFFC7CDFF),
            onTertiary = Color(0xFF2B3367),
            tertiaryContainer = Color(0xFF424A7F),
            onTertiaryContainer = Color(0xFFE2E5FF),
            error = Color(0xFFFFB4AB),
            onError = Color(0xFF690005),
            errorContainer = Color(0xFF93000A),
            onErrorContainer = Color(0xFFFFDAD6),
            background = Color(0xFF0E101A),
            onBackground = Color(0xFFE4E6F0),
            surface = Color(0xFF171A29),
            onSurface = Color(0xFFE4E6F0),
            surfaceVariant = Color(0xFF22263A),
            onSurfaceVariant = Color(0xFF9EA2B4),
            outlineVariant = Color(0xFF2E334B),
            inverseOnSurface = Color(0xFF181B24),
            inverseSurface = Color(0xFFE4E6F0),
            inversePrimary = Color(0xFF394685),
            surfaceContainerLow = Color(0xFF121421),
            surfaceContainer = Color(0xFF1A1D2E),
            surfaceContainerHigh = Color(0xFF22263B),
        )
    }

    override fun lightExtendedColors(): QuranExtendedColors {
        return QuranExtendedColors(
            heroGradientStart = Color(0xFF415096),
            heroGradientMid = Color(0xFF2D3870),
            heroGradientEnd = Color(0xFF1E264F),
            heroAccent = Color(0xFFE39B72),
            onHeroAccent = Color(0xFF331505),
            heroMutedText = Color(0xFFD2D8F6),
            cardBorder = Color(0xFFD8D9E3),
        )
    }

    override fun darkExtendedColors(): QuranExtendedColors {
        return QuranExtendedColors(
            heroGradientStart = Color(0xFF2E396E),
            heroGradientMid = Color(0xFF202852),
            heroGradientEnd = Color(0xFF141938),
            heroAccent = Color(0xFFE6A681),
            onHeroAccent = Color(0xFF331505),
            heroMutedText = Color(0xFFAEB7DF),
            cardBorder = Color(0xFF2E334B),
        )
    }
}
