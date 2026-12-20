package com.quranapp.android.compose.components.settings

import android.media.MediaPlayer
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.res.painterResource
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.widget.Toast
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import com.quranapp.android.R
import com.quranapp.android.prayer.BatteryOptimizationUtils
import com.quranapp.android.prayer.PrayerAlarmReceiver
import com.quranapp.android.prayer.PrayerPreferences

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrayerSettingsSheet(
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    var selectedSound by remember { mutableStateOf(PrayerPreferences.getAdhanSound(context)) }

    var notifSubuh by remember { mutableStateOf(PrayerPreferences.isPrayerNotifEnabled(context, "subuh")) }
    var notifDzuhur by remember { mutableStateOf(PrayerPreferences.isPrayerNotifEnabled(context, "dzuhur")) }
    var notifAshar by remember { mutableStateOf(PrayerPreferences.isPrayerNotifEnabled(context, "ashar")) }
    var notifMaghrib by remember { mutableStateOf(PrayerPreferences.isPrayerNotifEnabled(context, "maghrib")) }
    var notifIsya by remember { mutableStateOf(PrayerPreferences.isPrayerNotifEnabled(context, "isya")) }

    var mediaPlayer by remember { mutableStateOf<MediaPlayer?>(null) }
    var isPlaying by remember { mutableStateOf(false) }

    DisposableEffect(Unit) {
        onDispose {
            mediaPlayer?.release()
            mediaPlayer = null
        }
    }

    fun playPreview(soundId: String) {
        mediaPlayer?.release()
        val resId = when (soundId) {
            PrayerPreferences.SOUND_MADINAH -> R.raw.adzan_madinah
            else -> R.raw.adzan_makkah
        }
        try {
            val mp = MediaPlayer.create(context, resId)
            mediaPlayer = mp
            mp.setOnCompletionListener { isPlaying = false }
            mp.start()
            isPlaying = true
        } catch (_: Exception) {
            isPlaying = false
        }
    }

    fun stopPreview() {
        mediaPlayer?.stop()
        mediaPlayer?.release()
        mediaPlayer = null
        isPlaying = false
    }

    ModalBottomSheet(
        onDismissRequest = {
            stopPreview()
            onDismiss()
        },
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .padding(bottom = 32.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = "Pengaturan Jadwal Sholat & Azan",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "PILIHAN SUARA AZAN",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(8.dp))

            val sounds = listOf(
                PrayerPreferences.SOUND_MAKKAH to "Azan Makkah",
                PrayerPreferences.SOUND_MADINAH to "Azan Madinah"
            )

            sounds.forEach { (id, label) ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            selectedSound = id
                            PrayerPreferences.setAdhanSound(context, id)
                        }
                        .padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = selectedSound == id,
                        onClick = {
                            selectedSound = id
                            PrayerPreferences.setAdhanSound(context, id)
                        }
                    )
                    Text(
                        text = label,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(
                        onClick = {
                            if (isPlaying && selectedSound == id) {
                                stopPreview()
                            } else {
                                selectedSound = id
                                PrayerPreferences.setAdhanSound(context, id)
                                playPreview(id)
                            }
                        }
                    ) {
                        val iconRes = if (isPlaying && selectedSound == id) R.drawable.ic_pause else R.drawable.ic_play
                        Icon(
                            painter = painterResource(iconRes),
                            contentDescription = "Dengarkan",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Divider(color = MaterialTheme.colorScheme.surfaceVariant)
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "NOTIFIKASI WAKTU SHOLAT",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(8.dp))

            PrayerSwitchRow("Subuh", notifSubuh) {
                notifSubuh = it
                PrayerPreferences.setPrayerNotifEnabled(context, "subuh", it)
            }
            PrayerSwitchRow("Dzuhur", notifDzuhur) {
                notifDzuhur = it
                PrayerPreferences.setPrayerNotifEnabled(context, "dzuhur", it)
            }
            PrayerSwitchRow("Ashar", notifAshar) {
                notifAshar = it
                PrayerPreferences.setPrayerNotifEnabled(context, "ashar", it)
            }
            PrayerSwitchRow("Maghrib", notifMaghrib) {
                notifMaghrib = it
                PrayerPreferences.setPrayerNotifEnabled(context, "maghrib", it)
            }
            PrayerSwitchRow("Isya", notifIsya) {
                notifIsya = it
                PrayerPreferences.setPrayerNotifEnabled(context, "isya", it)
            }

            Spacer(modifier = Modifier.height(16.dp))
            Divider(color = MaterialTheme.colorScheme.surfaceVariant)
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "UJI COBA NOTIFIKASI",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(8.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        val loc = PrayerPreferences.getLocationName(context)
                        PrayerAlarmReceiver.sendPrayerNotification(context, "Dzuhur", loc)
                        Toast.makeText(context, "Notifikasi & suara azan uji coba telah dikirim", Toast.LENGTH_SHORT).show()
                    },
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_notification_bell),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Test Notifikasi & Suara Azan",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Kirim notifikasi sholat & bunyikan azan sekarang",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            val isBatteryOptimized = !BatteryOptimizationUtils.isIgnoringBatteryOptimizations(context)

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        if (isBatteryOptimized) {
                            BatteryOptimizationUtils.requestIgnoreBatteryOptimizations(context)
                        } else {
                            Toast.makeText(context, "Aktivitas latar belakang sudah diizinkan (optimal)", Toast.LENGTH_SHORT).show()
                        }
                    },
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isBatteryOptimized) {
                        MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.4f)
                    } else {
                        MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.4f)
                    }
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(R.drawable.dr_icon_settings),
                        contentDescription = null,
                        tint = if (isBatteryOptimized) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isBatteryOptimized) "Izin Aktivitas Latar Belakang" else "Aktivitas Latar Belakang Optimal",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = if (isBatteryOptimized) {
                                "Ketuk untuk mengizinkan aplikasi berjalan tanpa dibatasi penghemat baterai agar azan tepat waktu."
                            } else {
                                "Penghemat baterai tidak membatasi aplikasi. Notifikasi azan akan muncul tepat waktu saat aplikasi ditutup."
                            },
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PrayerSwitchRow(
    prayerName: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Waktu $prayerName",
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
    }
}
