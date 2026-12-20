package com.quranapp.android.compose.components.homepage

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.ui.draw.rotate
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.res.painterResource
import com.quranapp.android.R
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.TextStyle
import com.quranapp.android.compose.theme.extendedColors
import com.quranapp.android.prayer.PrayerPreferences
import com.quranapp.android.prayer.PrayerTimeCalculator
import kotlinx.coroutines.delay
import java.util.Date

@Composable
fun PrayerHeroCard(
    onLocationClick: (() -> Unit)? = null,
    onSettingsClick: (() -> Unit)? = null
) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val userLocation by PrayerPreferences.locationFlow.collectAsState()
    val isRefreshing by com.quranapp.android.prayer.AutoLocationManager.isRefreshing.collectAsState()

    var currentTimeMillis by remember { mutableLongStateOf(System.currentTimeMillis()) }

    val permissionLauncher = androidx.activity.compose.rememberLauncherForActivityResult(
        contract = androidx.activity.result.contract.ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val granted = permissions.values.any { it }
        if (granted) {
            com.quranapp.android.prayer.AutoLocationManager.refreshLocation(context) { success, name ->
                if (success) {
                    android.widget.Toast.makeText(context, "Lokasi diperbarui: $name", android.widget.Toast.LENGTH_SHORT).show()
                }
            }
        } else {
            android.widget.Toast.makeText(context, "Izin lokasi diperlukan untuk deteksi otomatis", android.widget.Toast.LENGTH_SHORT).show()
        }
    }

    val triggerLocationRefresh = {
        if (com.quranapp.android.prayer.AutoLocationManager.hasLocationPermission(context)) {
            com.quranapp.android.prayer.AutoLocationManager.refreshLocation(context) { success, name ->
                if (success) {
                    android.widget.Toast.makeText(context, "Lokasi diperbarui: $name", android.widget.Toast.LENGTH_SHORT).show()
                } else {
                    android.widget.Toast.makeText(context, "Gagal memperbarui: $name", android.widget.Toast.LENGTH_SHORT).show()
                }
            }
        } else {
            permissionLauncher.launch(
                arrayOf(
                    android.Manifest.permission.ACCESS_FINE_LOCATION,
                    android.Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        }
    }

    // Auto refresh on first start if permission already granted and not yet GPS updated
    LaunchedEffect(Unit) {
        if (com.quranapp.android.prayer.AutoLocationManager.hasLocationPermission(context) && !PrayerPreferences.isGpsActive(context)) {
            com.quranapp.android.prayer.AutoLocationManager.refreshLocation(context)
        }
    }

    // Update timer setiap detik
    LaunchedEffect(Unit) {
        while (true) {
            delay(1000L)
            currentTimeMillis = System.currentTimeMillis()
        }
    }

    val prayerData = remember(userLocation.latitude, userLocation.longitude, currentTimeMillis / 60000) {
        PrayerTimeCalculator.getPrayerTimes(
            latitude = userLocation.latitude,
            longitude = userLocation.longitude,
            locationName = userLocation.name,
            date = Date(currentTimeMillis)
        )
    }

    val remainingMillis = (prayerData.nextPrayerTime.time - currentTimeMillis).coerceAtLeast(0L)
    val remainingHours = remainingMillis / (1000 * 3600)
    val remainingMinutes = (remainingMillis % (1000 * 3600)) / (1000 * 60)
    val remainingSeconds = (remainingMillis % (1000 * 60)) / 1000
    val formattedCountdown = "%02d:%02d:%02d".format(remainingHours, remainingMinutes, remainingSeconds)

    val hijriDate = remember(currentTimeMillis / 86400000) {
        PrayerTimeCalculator.getEstimatedHijriDate(Date(currentTimeMillis))
    }

    val refreshRotation by androidx.compose.animation.core.animateFloatAsState(
        targetValue = if (isRefreshing) 360f else 0f,
        animationSpec = if (isRefreshing) {
            androidx.compose.animation.core.infiniteRepeatable(
                animation = androidx.compose.animation.core.tween(1000, easing = androidx.compose.animation.core.LinearEasing),
                repeatMode = androidx.compose.animation.core.RepeatMode.Restart
            )
        } else {
            androidx.compose.animation.core.tween(300)
        },
        label = "refresh_rotation"
    )

    val extColors = MaterialTheme.extendedColors
    val nextPrayerTimeFormatted = remember(prayerData.nextPrayerTime) {
        prayerData.formatTime(prayerData.nextPrayerTime)
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 6.dp,
                shape = RoundedCornerShape(24.dp),
                spotColor = extColors.heroGradientStart.copy(alpha = 0.25f)
            )
            .clip(RoundedCornerShape(24.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        extColors.heroGradientStart,
                        extColors.heroGradientMid,
                        extColors.heroGradientEnd
                    )
                )
            )
            .border(1.dp, Color.White.copy(alpha = 0.12f), RoundedCornerShape(24.dp))
            .padding(20.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            // Baris 1: Chip Lokasi GPS & Tanggal Hijriyah
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Lokasi Chip dengan tombol refresh
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color.White.copy(alpha = 0.16f))
                        .border(1.dp, Color.White.copy(alpha = 0.2f), RoundedCornerShape(20.dp))
                        .clickable { triggerLocationRefresh() }
                        .padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_location_pin),
                        contentDescription = null,
                        tint = extColors.heroAccent,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    val displayLocation = remember(userLocation.name) {
                        userLocation.name
                            .replace(Regex("(?i)\\bKecamatan\\s+"), "Kec. ")
                            .replace(Regex("(?i)\\bKabupaten\\s+"), "Kab. ")
                    }
                    Text(
                        text = displayLocation,
                        color = Color.White,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.widthIn(max = 175.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        painter = painterResource(R.drawable.dr_icon_refresh),
                        contentDescription = "Pembaruan Lokasi",
                        tint = extColors.heroAccent,
                        modifier = Modifier
                            .size(13.dp)
                            .rotate(refreshRotation)
                    )
                }

                // Tanggal Hijriyah
                Text(
                    text = hijriDate,
                    color = extColors.heroMutedText,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Baris 2: Countdown Waktu Sholat Berikutnya + Jam Target
            Text(
                text = "Menuju ${prayerData.nextPrayerName} • $nextPrayerTimeFormatted",
                color = extColors.heroMutedText,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 0.3.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = formattedCountdown,
                style = TextStyle(
                    fontSize = 36.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White,
                    letterSpacing = 1.2.sp,
                    fontFeatureSettings = "tnum"
                )
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Baris 3: 5 Waktu Sholat Symmetrical Capsule Row
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .background(Color.Black.copy(alpha = 0.22f))
                    .then(
                        if (onSettingsClick != null) Modifier.clickable { onSettingsClick() } else Modifier
                    )
                    .padding(vertical = 8.dp, horizontal = 6.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    PrayerPill("Subuh", prayerData.formatTime(prayerData.subuh), prayerData.nextPrayerName == "Subuh", extColors.heroAccent, extColors.onHeroAccent, extColors.heroMutedText, Modifier.weight(1f))
                    PrayerPill("Dzuhur", prayerData.formatTime(prayerData.dzuhur), prayerData.nextPrayerName == "Dzuhur", extColors.heroAccent, extColors.onHeroAccent, extColors.heroMutedText, Modifier.weight(1f))
                    PrayerPill("Ashar", prayerData.formatTime(prayerData.ashar), prayerData.nextPrayerName == "Ashar", extColors.heroAccent, extColors.onHeroAccent, extColors.heroMutedText, Modifier.weight(1f))
                    PrayerPill("Maghrib", prayerData.formatTime(prayerData.maghrib), prayerData.nextPrayerName == "Maghrib", extColors.heroAccent, extColors.onHeroAccent, extColors.heroMutedText, Modifier.weight(1f))
                    PrayerPill("Isya", prayerData.formatTime(prayerData.isya), prayerData.nextPrayerName == "Isya", extColors.heroAccent, extColors.onHeroAccent, extColors.heroMutedText, Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun PrayerPill(
    name: String,
    time: String,
    isNext: Boolean,
    accentColor: Color,
    onAccentColor: Color,
    mutedColor: Color,
    modifier: Modifier = Modifier
) {
    val bgColor = if (isNext) accentColor else Color.Transparent
    val textColor = if (isNext) onAccentColor else mutedColor
    val timeColor = if (isNext) onAccentColor else Color.White

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(bgColor)
            .padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = name,
            fontSize = 11.sp,
            fontWeight = if (isNext) FontWeight.Bold else FontWeight.Medium,
            color = textColor
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = time,
            style = TextStyle(
                fontSize = 12.sp,
                fontWeight = if (isNext) FontWeight.ExtraBold else FontWeight.SemiBold,
                color = timeColor,
                fontFeatureSettings = "tnum"
            )
        )
    }
}
