package com.quranapp.android.prayer

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log
import java.util.Calendar
import java.util.Date

object PrayerAlarmScheduler {
    private const val TAG = "PrayerAlarmScheduler"
    private const val DAYS_TO_SCHEDULE = 7

    /**
     * Menjadwalkan pengingat sholat hingga 7 hari ke depan (offline & presisi)
     * Menggunakan strategi multi-day seperti QuranMu agar tetap aktif walau aplikasi tidak dibuka berhari-hari.
     */
    fun schedulePrayerNotifications(context: Context, daysToSchedule: Int = DAYS_TO_SCHEDULE) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return

        val lat = PrayerPreferences.getLatitude(context)
        val lng = PrayerPreferences.getLongitude(context)
        val locName = PrayerPreferences.getLocationName(context)

        val now = System.currentTimeMillis()

        for (day in 0 until daysToSchedule) {
            val calendar = Calendar.getInstance().apply {
                timeInMillis = now
                add(Calendar.DAY_OF_YEAR, day)
            }

            val prayerTimes = PrayerTimeCalculator.getPrayerTimes(lat, lng, locName, calendar.time)

            val prayers = listOf(
                Triple("Subuh", prayerTimes.subuh, 1),
                Triple("Dzuhur", prayerTimes.dzuhur, 2),
                Triple("Ashar", prayerTimes.ashar, 3),
                Triple("Maghrib", prayerTimes.maghrib, 4),
                Triple("Isya", prayerTimes.isya, 5)
            )

            for ((prayerName, prayerTime, pIndex) in prayers) {
                val notifId = (day * 100) + (pIndex * 10)
                val enabled = PrayerPreferences.isPrayerNotifEnabled(context, prayerName)

                // Jika dinonaktifkan atau waktu sudah berlalu, batalkan alarm yang mungkin ada
                if (!enabled || prayerTime.time <= now) {
                    cancelAlarm(context, alarmManager, notifId)
                    continue
                }

                val intent = Intent(context, PrayerAlarmReceiver::class.java).apply {
                    action = PrayerAlarmReceiver.ACTION_PRAYER_ALARM
                    putExtra(PrayerAlarmReceiver.EXTRA_PRAYER_NAME, prayerName)
                    putExtra(PrayerAlarmReceiver.EXTRA_LOCATION_NAME, locName)
                    putExtra(PrayerAlarmReceiver.EXTRA_NOTIF_ID, notifId)
                }

                val pendingIntent = PendingIntent.getBroadcast(
                    context,
                    notifId,
                    intent,
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )

                try {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                        if (alarmManager.canScheduleExactAlarms()) {
                            alarmManager.setExactAndAllowWhileIdle(
                                AlarmManager.RTC_WAKEUP,
                                prayerTime.time,
                                pendingIntent
                            )
                        } else {
                            // Fallback jika exact alarm dibatasi oleh sistem
                            alarmManager.setAndAllowWhileIdle(
                                AlarmManager.RTC_WAKEUP,
                                prayerTime.time,
                                pendingIntent
                            )
                        }
                    } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                        alarmManager.setExactAndAllowWhileIdle(
                            AlarmManager.RTC_WAKEUP,
                            prayerTime.time,
                            pendingIntent
                        )
                    } else {
                        alarmManager.setExact(
                            AlarmManager.RTC_WAKEUP,
                            prayerTime.time,
                            pendingIntent
                        )
                    }
                } catch (e: Exception) {
                    Log.e(TAG, "Error scheduling alarm for $prayerName (id: $notifId): ${e.message}")
                    try {
                        alarmManager.setAndAllowWhileIdle(
                            AlarmManager.RTC_WAKEUP,
                            prayerTime.time,
                            pendingIntent
                        )
                    } catch (fallbackEx: Exception) {
                        Log.e(TAG, "Fallback alarm failed: ${fallbackEx.message}")
                    }
                }
            }
        }
    }

    /**
     * Membatalkan semua alarm sholat yang telah dijadwalkan
     */
    fun cancelAllPrayerNotifications(context: Context) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return
        for (day in 0 until DAYS_TO_SCHEDULE) {
            for (pIndex in 1..5) {
                val notifId = (day * 100) + (pIndex * 10)
                cancelAlarm(context, alarmManager, notifId)
            }
        }
    }

    private fun cancelAlarm(context: Context, alarmManager: AlarmManager, notifId: Int) {
        try {
            val intent = Intent(context, PrayerAlarmReceiver::class.java).apply {
                action = PrayerAlarmReceiver.ACTION_PRAYER_ALARM
            }
            val pendingIntent = PendingIntent.getBroadcast(
                context,
                notifId,
                intent,
                PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE
            )
            if (pendingIntent != null) {
                alarmManager.cancel(pendingIntent)
                pendingIntent.cancel()
            }
        } catch (_: Exception) {}
    }

    /**
     * Kompatibilitas mundur dengan pemanggilan scheduleNextPrayer
     */
    fun scheduleNextPrayer(context: Context) {
        schedulePrayerNotifications(context)
    }
}
