package com.quranapp.android.prayer

import android.appwidget.AppWidgetManager
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Shader
import android.os.Bundle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.Image
import androidx.glance.ImageProvider
import androidx.glance.LocalSize
import androidx.glance.action.clickable
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.SizeMode
import androidx.glance.appwidget.action.actionStartActivity
import androidx.glance.appwidget.cornerRadius
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.ContentScale
import androidx.glance.layout.Row
import androidx.glance.layout.RowScope
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxHeight
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.size
import androidx.glance.layout.width
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import com.quranapp.android.R
import com.quranapp.android.activities.MainActivity
import com.quranapp.android.compose.theme.colors.QuranExtendedColors
import com.quranapp.android.compose.utils.ThemeUtils
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch
import java.util.Date

class PrayerWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = PrayerGlanceWidget()

    override fun onAppWidgetOptionsChanged(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetId: Int,
        newOptions: Bundle
    ) {
        super.onAppWidgetOptionsChanged(context, appWidgetManager, appWidgetId, newOptions)
        val manager = GlanceAppWidgetManager(context)
        val widget = PrayerGlanceWidget()
        val glanceId = manager.getGlanceIdBy(appWidgetId)

        CoroutineScope(Dispatchers.Default).launch {
            widget.update(context, glanceId)
        }
    }
}

class PrayerGlanceWidget : GlanceAppWidget() {
    override val sizeMode = SizeMode.Exact

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val lat = PrayerPreferences.getLatitude(context)
        val lng = PrayerPreferences.getLongitude(context)
        val locName = PrayerPreferences.getLocationName(context)

        val prayerData = PrayerTimeCalculator.getPrayerTimes(
            latitude = lat,
            longitude = lng,
            locationName = locName,
            date = Date()
        )

        val hijriDate = PrayerTimeCalculator.getEstimatedHijriDate(Date())
        val extColors = ThemeUtils.extendedColorsFromPreferences(context)

        provideContent {
            PrayerWidgetContent(
                context = context,
                prayerData = prayerData,
                hijriDate = hijriDate,
                extColors = extColors
            )
        }
    }

    @Composable
    private fun PrayerWidgetContent(
        context: Context,
        prayerData: PrayerTimeData,
        hijriDate: String,
        extColors: QuranExtendedColors
    ) {
        val size = LocalSize.current
        val width = size.width
        val height = size.height

        val openAppIntent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }

        val density = context.resources.displayMetrics.density
        val widthPx = (width.value * density).toInt().coerceAtLeast(180)
        val heightPx = (height.value * density).toInt().coerceAtLeast(80)
        val radiusPx = 20.dp.value * density

        val bgBitmap = remember(widthPx, heightPx, extColors.heroGradientStart, extColors.heroGradientEnd) {
            createWidgetGradientBitmap(
                widthPx = widthPx,
                heightPx = heightPx,
                startColor = extColors.heroGradientStart.toArgb(),
                midColor = extColors.heroGradientMid.toArgb(),
                endColor = extColors.heroGradientEnd.toArgb(),
                radiusPx = radiusPx
            )
        }

        Box(
            modifier = GlanceModifier
                .fillMaxSize()
                .cornerRadius(20.dp)
                .clickable(actionStartActivity(openAppIntent))
        ) {
            // Smooth custom gradient canvas background
            Image(
                provider = ImageProvider(bgBitmap),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = GlanceModifier.fillMaxSize()
            )

            // Content layer according to responsive size mode
            if (width < 220.dp) {
                // Mode 1: Compact Square (2x2)
                CompactSquareWidget(
                    prayerData = prayerData,
                    hijriDate = hijriDate,
                    extColors = extColors
                )
            } else if (height < 105.dp) {
                // Mode 2: Slim Strip (4x1)
                SlimStripWidget(
                    prayerData = prayerData,
                    extColors = extColors
                )
            } else {
                // Mode 3: Modern Editorial Card (4x2 - Default)
                EditorialCardWidget(
                    prayerData = prayerData,
                    hijriDate = hijriDate,
                    extColors = extColors
                )
            }
        }
    }

    @Composable
    private fun CompactSquareWidget(
        prayerData: PrayerTimeData,
        hijriDate: String,
        extColors: QuranExtendedColors
    ) {
        val nextTime = prayerData.formatTime(prayerData.nextPrayerTime)

        Column(
            modifier = GlanceModifier
                .fillMaxSize()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = GlanceModifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    provider = ImageProvider(R.drawable.ic_location_pin),
                    contentDescription = null,
                    modifier = GlanceModifier.size(12.dp)
                )
                Spacer(modifier = GlanceModifier.width(4.dp))
                Text(
                    text = prayerData.locationName,
                    style = TextStyle(
                        color = ColorProvider(Color.White),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    ),
                    maxLines = 1
                )
            }

            Spacer(modifier = GlanceModifier.height(8.dp))

            Text(
                text = "BERIKUTNYA",
                style = TextStyle(
                    color = ColorProvider(extColors.heroMutedText),
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Medium
                )
            )

            Text(
                text = prayerData.nextPrayerName,
                style = TextStyle(
                    color = ColorProvider(extColors.heroAccent),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            )

            Text(
                text = nextTime,
                style = TextStyle(
                    color = ColorProvider(Color.White),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            )

            Spacer(modifier = GlanceModifier.defaultWeight())

            Text(
                text = hijriDate,
                style = TextStyle(
                    color = ColorProvider(extColors.heroMutedText),
                    fontSize = 10.sp
                ),
                maxLines = 1
            )
        }
    }

    @Composable
    private fun SlimStripWidget(
        prayerData: PrayerTimeData,
        extColors: QuranExtendedColors
    ) {
        Row(
            modifier = GlanceModifier
                .fillMaxSize()
                .padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = GlanceModifier.padding(end = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "QuranMu",
                    style = TextStyle(
                        color = ColorProvider(extColors.heroAccent),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
                Text(
                    text = prayerData.locationName,
                    style = TextStyle(
                        color = ColorProvider(Color.White),
                        fontSize = 9.sp
                    ),
                    maxLines = 1
                )
            }

            Row(
                modifier = GlanceModifier
                    .defaultWeight()
                    .cornerRadius(12.dp)
                    .background(ColorProvider(Color.Black.copy(alpha = 0.25f)))
                    .padding(vertical = 4.dp, horizontal = 2.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                WidgetPrayerPill("Subuh", prayerData.formatTime(prayerData.subuh), prayerData.nextPrayerName == "Subuh", extColors)
                WidgetPrayerPill("Dzuhur", prayerData.formatTime(prayerData.dzuhur), prayerData.nextPrayerName == "Dzuhur", extColors)
                WidgetPrayerPill("Ashar", prayerData.formatTime(prayerData.ashar), prayerData.nextPrayerName == "Ashar", extColors)
                WidgetPrayerPill("Maghrib", prayerData.formatTime(prayerData.maghrib), prayerData.nextPrayerName == "Maghrib", extColors)
                WidgetPrayerPill("Isya", prayerData.formatTime(prayerData.isya), prayerData.nextPrayerName == "Isya", extColors)
            }
        }
    }

    @Composable
    private fun EditorialCardWidget(
        prayerData: PrayerTimeData,
        hijriDate: String,
        extColors: QuranExtendedColors
    ) {
        val nextTime = prayerData.formatTime(prayerData.nextPrayerTime)

        Column(
            modifier = GlanceModifier
                .fillMaxSize()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Top Bar: Location on left, Hijri Date on right
            Row(
                modifier = GlanceModifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    provider = ImageProvider(R.drawable.ic_location_pin),
                    contentDescription = null,
                    modifier = GlanceModifier.size(13.dp)
                )
                Spacer(modifier = GlanceModifier.width(4.dp))
                Text(
                    text = prayerData.locationName,
                    style = TextStyle(
                        color = ColorProvider(Color.White),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    ),
                    maxLines = 1
                )

                Spacer(modifier = GlanceModifier.defaultWeight())

                Text(
                    text = hijriDate,
                    style = TextStyle(
                        color = ColorProvider(extColors.heroMutedText),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium
                    ),
                    maxLines = 1
                )
            }

            Spacer(modifier = GlanceModifier.height(8.dp))

            // Focus Row: Next Prayer Name & Time + QuranMu brand badge
            Row(
                modifier = GlanceModifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = GlanceModifier.defaultWeight()) {
                    Text(
                        text = "WAKTU BERIKUTNYA",
                        style = TextStyle(
                            color = ColorProvider(extColors.heroMutedText),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Medium
                        )
                    )
                    Spacer(modifier = GlanceModifier.height(2.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = prayerData.nextPrayerName,
                            style = TextStyle(
                                color = ColorProvider(Color.White),
                                fontSize = 19.sp,
                                fontWeight = FontWeight.Bold
                            )
                        )
                        Spacer(modifier = GlanceModifier.width(8.dp))
                        Text(
                            text = nextTime,
                            style = TextStyle(
                                color = ColorProvider(extColors.heroAccent),
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                }

                Box(
                    modifier = GlanceModifier
                        .cornerRadius(12.dp)
                        .background(ColorProvider(Color.White.copy(alpha = 0.16f)))
                        .padding(horizontal = 10.dp, vertical = 5.dp)
                ) {
                    Text(
                        text = "QuranMu",
                        style = TextStyle(
                            color = ColorProvider(Color.White),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
            }

            Spacer(modifier = GlanceModifier.height(10.dp))

            // Bottom 5-Prayer Schedule Strip
            Row(
                modifier = GlanceModifier
                    .fillMaxWidth()
                    .cornerRadius(12.dp)
                    .background(ColorProvider(Color.Black.copy(alpha = 0.25f)))
                    .padding(vertical = 6.dp, horizontal = 2.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                WidgetPrayerPill("Subuh", prayerData.formatTime(prayerData.subuh), prayerData.nextPrayerName == "Subuh", extColors)
                WidgetPrayerPill("Dzuhur", prayerData.formatTime(prayerData.dzuhur), prayerData.nextPrayerName == "Dzuhur", extColors)
                WidgetPrayerPill("Ashar", prayerData.formatTime(prayerData.ashar), prayerData.nextPrayerName == "Ashar", extColors)
                WidgetPrayerPill("Maghrib", prayerData.formatTime(prayerData.maghrib), prayerData.nextPrayerName == "Maghrib", extColors)
                WidgetPrayerPill("Isya", prayerData.formatTime(prayerData.isya), prayerData.nextPrayerName == "Isya", extColors)
            }
        }
    }

    @Composable
    private fun RowScope.WidgetPrayerPill(
        name: String,
        time: String,
        isNext: Boolean,
        extColors: QuranExtendedColors
    ) {
        val pillBg = if (isNext) ColorProvider(extColors.heroAccent) else ColorProvider(Color.Transparent)
        val titleColor = if (isNext) ColorProvider(extColors.onHeroAccent) else ColorProvider(extColors.heroMutedText)
        val timeColor = if (isNext) ColorProvider(extColors.onHeroAccent) else ColorProvider(Color.White)

        Column(
            modifier = GlanceModifier
                .defaultWeight()
                .cornerRadius(8.dp)
                .background(pillBg)
                .padding(vertical = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = name,
                style = TextStyle(
                    color = titleColor,
                    fontSize = 10.sp,
                    fontWeight = if (isNext) FontWeight.Bold else FontWeight.Normal
                )
            )
            Spacer(modifier = GlanceModifier.height(2.dp))
            Text(
                text = time,
                style = TextStyle(
                    color = timeColor,
                    fontSize = 11.sp,
                    fontWeight = if (isNext) FontWeight.Bold else FontWeight.Normal
                )
            )
        }
    }
}

private fun createWidgetGradientBitmap(
    widthPx: Int,
    heightPx: Int,
    startColor: Int,
    midColor: Int,
    endColor: Int,
    radiusPx: Float
): Bitmap {
    val w = widthPx.coerceAtLeast(100)
    val h = heightPx.coerceAtLeast(60)
    val bitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(bitmap)

    val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        shader = LinearGradient(
            0f, 0f, w.toFloat(), h.toFloat(),
            intArrayOf(startColor, midColor, endColor),
            floatArrayOf(0f, 0.5f, 1f),
            Shader.TileMode.CLAMP
        )
    }
    val rect = RectF(0f, 0f, w.toFloat(), h.toFloat())
    canvas.drawRoundRect(rect, radiusPx, radiusPx, paint)

    val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = 2f
        color = android.graphics.Color.argb(38, 255, 255, 255)
    }
    canvas.drawRoundRect(rect, radiusPx, radiusPx, strokePaint)

    return bitmap
}

fun updateAllPrayerWidgets(context: Context) {
    val manager = GlanceAppWidgetManager(context)
    val widget = PrayerGlanceWidget()

    CoroutineScope(Dispatchers.Default).launch {
        try {
            val glanceIds = manager.getGlanceIds(widget.javaClass)
            glanceIds.forEach { glanceId ->
                widget.update(context, glanceId)
            }
        } catch (_: Exception) {}
    }
}

private val prayerWidgetScope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

fun startPrayerWidgetPreferenceObserver(context: Context) {
    val app = context.applicationContext
    prayerWidgetScope.launch {
        combine(
            ThemeUtils.widgetAppearancePreferencesFlow(),
            PrayerPreferences.locationFlow,
        ) { _, _ -> Unit }
            .distinctUntilChanged()
            .collect {
                updateAllPrayerWidgets(app)
            }
    }
}
