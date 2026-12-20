package com.quranapp.android.compose.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.quranapp.android.R
import com.quranapp.android.compose.components.IndexMenuButton
import com.quranapp.android.compose.components.homepage.AyatHariIniCard
import com.quranapp.android.compose.components.homepage.HomeResourceUpdatesBanner
import com.quranapp.android.compose.components.homepage.HomeSectionFeaturedReading
import com.quranapp.android.compose.components.homepage.PrayerHeroCard
import com.quranapp.android.compose.components.homepage.QuranMuLastReadCard
import com.quranapp.android.compose.components.homepage.QuranMuQuickGrid
import com.quranapp.android.compose.components.settings.PrayerSettingsSheet
import com.quranapp.android.compose.theme.extendedColors
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import com.quranapp.android.compose.components.player.MINI_PLAYER_HEIGHT

import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Intent
import androidx.compose.runtime.LaunchedEffect
import com.quranapp.android.views.reader.VotdWidgetReceiver

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onMurottalClick: () -> Unit = {}
) {
    val context = LocalContext.current
    var showPrayerNotificationSheet by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        try {
            val appWidgetManager = AppWidgetManager.getInstance(context)
            val votdComponent = ComponentName(context, VotdWidgetReceiver::class.java)
            val votdIds = appWidgetManager.getAppWidgetIds(votdComponent)
            if (votdIds != null && votdIds.isNotEmpty()) {
                val intent = Intent(context, VotdWidgetReceiver::class.java).apply {
                    action = AppWidgetManager.ACTION_APPWIDGET_UPDATE
                    putExtra(AppWidgetManager.EXTRA_APPWIDGET_IDS, votdIds)
                }
                context.sendBroadcast(intent)
            }
        } catch (_: Exception) {}
    }
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 18.dp, vertical = 12.dp)
            .padding(bottom = MINI_PLAYER_HEIGHT + 16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // 1. Header Salam & Branding QuranMu
        HomeHeaderSection(
            onNotificationClick = {
                showPrayerNotificationSheet = true
            }
        )

        // Banner Pembaruan Resource (Terjemahan, Qari, WBW)
        HomeResourceUpdatesBanner()

        // 2. Banner Kartu Jadwal Sholat Utama (Gradient Emerald & Gold, GPS Otomatis)
        PrayerHeroCard(
            onSettingsClick = { showPrayerNotificationSheet = true }
        )

        // 3. Section Terakhir Dibaca (Quick Resume Banner)
        QuranMuLastReadCard()

        // 4. Menu Fitur Cepat (Symmetrical 4-Grid: Arah Kiblat, Al-Qur'an, Tahlil, Lain-lain)
        QuranMuQuickGrid(
            onMurottalClick = onMurottalClick
        )

        // 5. Kartu Ayat Hari Ini (Ayat Pilihan 8 Jam Sekali)
        AyatHariIniCard()

        // 6. Bacaan Unggulan dari QuranApp Engine
        HomeSectionFeaturedReading()
    }

    if (showPrayerNotificationSheet) {
        PrayerSettingsSheet(
            onDismiss = { showPrayerNotificationSheet = false }
        )
    }
}

@Composable
private fun HomeHeaderSection(
    onNotificationClick: () -> Unit
) {
    val extColors = MaterialTheme.extendedColors
    val calendar = Calendar.getInstance()
    val hour = calendar.get(Calendar.HOUR_OF_DAY)
    val greeting = when (hour) {
        in 3..10 -> "Selamat Pagi"
        in 11..14 -> "Selamat Siang"
        in 15..17 -> "Selamat Sore"
        else -> "Selamat Malam"
    }
    val dateFormat = SimpleDateFormat("EEEE, d MMMM", Locale.forLanguageTag("id-ID"))
    val dateStr = dateFormat.format(Date())

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = "$greeting • $dateStr",
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = "QuranMu",
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold,
                color = colorScheme.onSurface,
                letterSpacing = (-0.5).sp
            )
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = colorScheme.surfaceContainerLow,
                border = androidx.compose.foundation.BorderStroke(1.dp, extColors.cardBorder)
            ) {
                IconButton(
                    onClick = onNotificationClick,
                    modifier = Modifier.size(40.dp)
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_notification_bell),
                        contentDescription = "Notifikasi",
                        tint = colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = colorScheme.surfaceContainerLow,
                border = androidx.compose.foundation.BorderStroke(1.dp, extColors.cardBorder)
            ) {
                IndexMenuButton()
            }
        }
    }
}