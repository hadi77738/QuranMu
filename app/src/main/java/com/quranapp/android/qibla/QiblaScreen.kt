package com.quranapp.android.qibla

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.quranapp.android.R
import com.quranapp.android.compose.theme.extendedColors
import com.quranapp.android.prayer.PrayerPreferences
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QiblaScreen(
    onBackClick: () -> Unit,
    onChangeCityClick: () -> Unit
) {
    val context = LocalContext.current
    val compassManager = remember { QiblaCompassManager(context) }

    DisposableEffect(Unit) {
        compassManager.startListening()
        onDispose { compassManager.stopListening() }
    }

    val currentAzimuth by compassManager.azimuthFlow.collectAsState()
    val needsCalibration by compassManager.needsCalibration.collectAsState()
    val hasSensor = compassManager.hasCompassSensor
    val userLocation by PrayerPreferences.locationFlow.collectAsState()
    val colorScheme = MaterialTheme.colorScheme
    val extColors = MaterialTheme.extendedColors

    val qiblaBearing = remember(userLocation.latitude, userLocation.longitude) {
        QiblaCompassManager.calculateQiblaBearing(userLocation.latitude, userLocation.longitude)
    }

    val distanceToMakkah = remember(userLocation.latitude, userLocation.longitude) {
        QiblaCompassManager.calculateDistanceToMakkah(userLocation.latitude, userLocation.longitude)
    }

    val diff = ((qiblaBearing - currentAzimuth + 360f) % 360f).let {
        if (it > 180f) it - 360f else it
    }
    val isAligned = hasSensor && abs(diff) <= 3f

    var hasVibrated by remember { mutableStateOf(false) }
    LaunchedEffect(isAligned) {
        if (isAligned && !hasVibrated) {
            hasVibrated = true
            val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator?.vibrate(VibrationEffect.createOneShot(100, VibrationEffect.DEFAULT_AMPLITUDE))
            } else {
                @Suppress("DEPRECATION")
                vibrator?.vibrate(100)
            }
        } else if (!isAligned) {
            hasVibrated = false
        }
    }

    val statusBg by animateColorAsState(
        targetValue = when {
            !hasSensor -> colorScheme.errorContainer
            isAligned -> colorScheme.primary
            needsCalibration -> colorScheme.secondaryContainer
            else -> colorScheme.surfaceVariant
        },
        label = "statusBg"
    )
    val statusTextColor = when {
        !hasSensor -> colorScheme.onErrorContainer
        isAligned -> colorScheme.onPrimary
        needsCalibration -> colorScheme.onSecondaryContainer
        else -> colorScheme.onSurfaceVariant
    }
    val statusText = when {
        !hasSensor -> "Perangkat ini tidak memiliki sensor kompas magnetik"
        isAligned -> "Tepat Mengarah ke Ka'bah!"
        needsCalibration -> "Akurasi kompas rendah • Gerakkan HP membentuk angka 8 untuk kalibrasi"
        else -> "Putar perangkat hingga panah emas tegak lurus"
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Arah Kiblat", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            painter = painterResource(R.drawable.dr_icon_arrow_left),
                            contentDescription = "Kembali",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onChangeCityClick) {
                        Icon(
                            painter = painterResource(R.drawable.dr_icon_refresh),
                            contentDescription = "Ganti Kota",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(MaterialTheme.colorScheme.background)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Kartu Lokasi & Jarak
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onChangeCityClick() },
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                shadowElevation = 2.dp,
                border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primaryContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_location_pin),
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(24.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = userLocation.name,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Jarak ke Ka'bah: ~$distanceToMakkah km • Arah: ${qiblaBearing.roundToInt()}°",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Kompas Kiblat Visual
            Box(
                modifier = Modifier
                    .size(280.dp)
                    .shadow(12.dp, CircleShape)
                    .clip(CircleShape)
                    .background(
                        Brush.radialGradient(
                            listOf(
                                MaterialTheme.colorScheme.surface,
                                MaterialTheme.colorScheme.surfaceVariant
                            )
                        )
                    )
                    .border(
                        width = if (isAligned) 4.dp else 2.dp,
                        color = if (isAligned) extColors.heroAccent else colorScheme.outlineVariant,
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                // Dial Kompas (Berputar berlawanan azimuth perangkat)
                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                        .rotate(-currentAzimuth)
                ) {
                    val center = Offset(size.width / 2f, size.height / 2f)
                    val radius = size.width / 2f

                    for (i in 0 until 360 step 30) {
                        val angleRad = Math.toRadians(i.toDouble() - 90.0)
                        val startX = center.x + (radius - 14.dp.toPx()) * cos(angleRad).toFloat()
                        val startY = center.y + (radius - 14.dp.toPx()) * sin(angleRad).toFloat()
                        val endX = center.x + radius * cos(angleRad).toFloat()
                        val endY = center.y + radius * sin(angleRad).toFloat()

                        drawLine(
                            color = if (i == 0) Color.Red else Color.Gray.copy(alpha = 0.5f),
                            start = Offset(startX, startY),
                            end = Offset(endX, endY),
                            strokeWidth = if (i % 90 == 0) 3.dp.toPx() else 1.5.dp.toPx()
                        )
                    }

                    drawCircle(
                        color = Color.Gray.copy(alpha = 0.2f),
                        radius = radius * 0.7f,
                        style = Stroke(width = 1.dp.toPx())
                    )
                }

                // Jarum Penunjuk Arah Ka'bah
                val relativeQiblaAngle = qiblaBearing - currentAzimuth
                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp)
                        .rotate(relativeQiblaAngle)
                ) {
                    val center = Offset(size.width / 2f, size.height / 2f)
                    val tipY = center.y - (size.height / 2f) + 10.dp.toPx()

                    val path = Path().apply {
                        moveTo(center.x, tipY)
                        lineTo(center.x - 14.dp.toPx(), center.y)
                        lineTo(center.x, center.y - 10.dp.toPx())
                        lineTo(center.x + 14.dp.toPx(), center.y)
                        close()
                    }

                    drawPath(
                        path = path,
                        color = extColors.heroAccent
                    )

                    val bottomPath = Path().apply {
                        moveTo(center.x, center.y + (size.height / 2.5f))
                        lineTo(center.x - 10.dp.toPx(), center.y)
                        lineTo(center.x + 10.dp.toPx(), center.y)
                        close()
                    }

                    drawPath(
                        path = bottomPath,
                        color = Color.Gray.copy(alpha = 0.4f)
                    )

                    drawCircle(
                        color = colorScheme.primary,
                        radius = 8.dp.toPx(),
                        center = center
                    )
                }

                // Ka'bah Icon Badge di Tengah
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(extColors.heroGradientEnd)
                        .border(1.5.dp, extColors.heroAccent, RoundedCornerShape(8.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "🕋",
                        fontSize = 18.sp
                    )
                }
            }

            // Info Sudut Derajat
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "${currentAzimuth.roundToInt()}°",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "Arah Ka'bah dari Utara: ${qiblaBearing.roundToInt()}°",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Status Banner Alignment
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = statusBg
            ) {
                Text(
                    text = statusText,
                    modifier = Modifier.padding(vertical = 14.dp, horizontal = 20.dp),
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = statusTextColor
                )
            }
        }
    }
}
