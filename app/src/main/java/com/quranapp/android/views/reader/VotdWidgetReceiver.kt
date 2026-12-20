package com.quranapp.android.views.reader

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.graphics.Color
import android.util.Log
import android.widget.RemoteViews
import com.quranapp.android.R
import com.quranapp.android.activities.ActivityReader
import com.quranapp.android.dailyverse.DailyVerseData
import com.quranapp.android.utils.reader.factory.ReaderFactory

class VotdWidgetReceiver : AppWidgetProvider() {

    companion object {
        private const val TAG = "VotdWidgetReceiver"

        fun updateWidget(context: Context, appWidgetManager: AppWidgetManager, appWidgetId: Int) {
            try {
                // Ambil ayat aktif yang sinkron dengan rotasi 8 jam (sama persis dengan beranda)
                val verse = DailyVerseData.getDailyVerse()
                val periodLabel = DailyVerseData.getDailyVersePeriodLabel()

                val views = RemoteViews(context.packageName, R.layout.ayat_widget_layout)

                // Deteksi Night Mode perangkat
                val nightModeFlags = context.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK
                val isDark = nightModeFlags == Configuration.UI_MODE_NIGHT_YES

                if (isDark) {
                    views.setInt(R.id.widget_root, "setBackgroundResource", R.drawable.widget_card_bg_dark)
                    views.setTextColor(R.id.widget_app_title, Color.parseColor("#2DD4A1"))
                    views.setTextColor(R.id.widget_ayat_arabic, Color.parseColor("#E2EBE6"))
                    views.setTextColor(R.id.widget_ayat_translation, Color.parseColor("#CFD8DC"))
                    views.setTextColor(R.id.widget_ayat_period, Color.parseColor("#5BE3B9"))
                    views.setTextColor(R.id.widget_action_text, Color.parseColor("#F5C067"))
                } else {
                    views.setInt(R.id.widget_root, "setBackgroundResource", R.drawable.widget_card_bg)
                    views.setTextColor(R.id.widget_app_title, Color.parseColor("#0A5C46"))
                    views.setTextColor(R.id.widget_ayat_arabic, Color.parseColor("#18221E"))
                    views.setTextColor(R.id.widget_ayat_translation, Color.parseColor("#4E635B"))
                    views.setTextColor(R.id.widget_ayat_period, Color.parseColor("#0A5C46"))
                    views.setTextColor(R.id.widget_action_text, Color.parseColor("#C8922A"))
                }

                // 1. Identitas & Referensi Surah
                views.setTextViewText(R.id.widget_app_title, "QuranMu")
                views.setTextViewText(R.id.widget_surah_ref, "QS. ${verse.surahNama}: ${verse.ayatNomor}")

                // 2. Ayat Arab & Terjemahan (Harus ada ayatnya baru artinya)
                views.setTextViewText(R.id.widget_ayat_arabic, verse.teksArab)
                views.setTextViewText(R.id.widget_ayat_translation, "\"${verse.terjemahan}\"")

                // 3. Footer: Periode 8 Jam + Tema
                val footerText = if (verse.tema.isNotEmpty()) "$periodLabel • ${verse.tema}" else periodLabel
                views.setTextViewText(R.id.widget_ayat_period, footerText)
                views.setTextViewText(R.id.widget_action_text, "Buka Al-Qur'an →")

                // Intent klik langsung membuka ayat suci terkait di QuranMu
                val openIntent = try {
                    ReaderFactory.prepareSingleVerseIntent(verse.surahNomor, verse.ayatNomor)
                        .setClass(context, ActivityReader::class.java)
                        .apply {
                            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
                        }
                } catch (e: Exception) {
                    Intent(context, ActivityReader::class.java).apply {
                        flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
                    }
                }

                val pendingIntent = PendingIntent.getActivity(
                    context,
                    appWidgetId,
                    openIntent,
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )
                views.setOnClickPendingIntent(R.id.widget_root, pendingIntent)

                appWidgetManager.updateAppWidget(appWidgetId, views)
            } catch (e: Exception) {
                Log.e(TAG, "Gagal memperbarui widget ayat: ${e.message}", e)
            }
        }
    }

    override fun onUpdate(context: Context, appWidgetManager: AppWidgetManager, appWidgetIds: IntArray) {
        for (appWidgetId in appWidgetIds) {
            updateWidget(context, appWidgetManager, appWidgetId)
        }
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        try {
            val appWidgetManager = AppWidgetManager.getInstance(context)
            val component = ComponentName(context, VotdWidgetReceiver::class.java)
            val appWidgetIds = appWidgetManager.getAppWidgetIds(component)
            if (appWidgetIds != null && appWidgetIds.isNotEmpty()) {
                onUpdate(context, appWidgetManager, appWidgetIds)
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error in onReceive: ${e.message}", e)
        }
    }

    override fun onEnabled(context: Context) {
        super.onEnabled(context)
        try {
            val appWidgetManager = AppWidgetManager.getInstance(context)
            val component = ComponentName(context, VotdWidgetReceiver::class.java)
            val appWidgetIds = appWidgetManager.getAppWidgetIds(component)
            if (appWidgetIds != null && appWidgetIds.isNotEmpty()) {
                onUpdate(context, appWidgetManager, appWidgetIds)
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error in onEnabled: ${e.message}", e)
        }
    }
}

fun updateAllVotdWidgets(context: Context) {
    try {
        val appWidgetManager = AppWidgetManager.getInstance(context)
        val component = ComponentName(context, VotdWidgetReceiver::class.java)
        val appWidgetIds = appWidgetManager.getAppWidgetIds(component)
        if (appWidgetIds != null && appWidgetIds.isNotEmpty()) {
            for (appWidgetId in appWidgetIds) {
                VotdWidgetReceiver.updateWidget(context, appWidgetManager, appWidgetId)
            }
        }
    } catch (e: Exception) {
        Log.e("VotdWidgetReceiver", "Failed to update widgets: ${e.message}")
    }
}

fun startVotdWidgetPreferenceObserver(context: Context) {
    updateAllVotdWidgets(context)
}

