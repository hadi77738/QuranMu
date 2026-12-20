package com.quranapp.android.compose.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.quranapp.android.compose.theme.colors.LocalExtendedColors
import com.quranapp.android.compose.theme.colors.QuranExtendedColors
import com.quranapp.android.compose.utils.LocalAppLocale
import com.quranapp.android.compose.utils.ThemeUtils
import com.quranapp.android.compose.utils.appLocaleFlow

val MaterialTheme.extendedColors: QuranExtendedColors
    @Composable
    get() = LocalExtendedColors.current

@Composable
fun QuranAppTheme(
    content: @Composable () -> Unit
) {
    val view = LocalView.current
    val context = LocalContext.current

    val isDarkTheme = ThemeUtils.observeDarkTheme()
    val colorScheme = ThemeUtils.observeColorScheme(context, isDarkTheme)
    val extendedColors = ThemeUtils.observeExtendedColors(context, isDarkTheme)
    val appLocale by appLocaleFlow.collectAsState()

    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window

            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !isDarkTheme
                isAppearanceLightNavigationBars = !isDarkTheme
            }
        }
    }

    CompositionLocalProvider(
        LocalAppLocale provides appLocale,
        LocalExtendedColors provides extendedColors
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            shapes = AppShapes,
            typography = getAppTypography(),
            content = content
        )
    }
}
