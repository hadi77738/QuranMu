package com.quranapp.android.prayer

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.media.AudioAttributes
import android.net.Uri
import android.os.Build
import android.util.Log
import androidx.core.app.NotificationCompat
import com.quranapp.android.R
import com.quranapp.android.activities.MainActivity

class PrayerAlarmReceiver : BroadcastReceiver() {

    companion object {
        private const val TAG = "PrayerAlarmReceiver"
        const val ACTION_PRAYER_ALARM = "com.quranapp.android.prayer.ACTION_PRAYER_ALARM"
        const val EXTRA_PRAYER_NAME = "extra_prayer_name"
        const val EXTRA_LOCATION_NAME = "extra_location_name"
        const val EXTRA_NOTIF_ID = "extra_notif_id"
        const val CHANNEL_ID = "quranmu_prayer_channel"
        private const val DEFAULT_NOTIF_ID = 9901

        fun sendPrayerNotification(
            context: Context,
            prayerName: String = "Dzuhur",
            locationName: String = "Uji Coba"
        ) {
            PrayerAlarmReceiver().showPrayerNotification(context, prayerName, locationName, DEFAULT_NOTIF_ID)
        }
    }

    override fun onReceive(context: Context, intent: Intent) {
        val action = intent.action
        Log.d(TAG, "onReceive action: $action")

        // Respon terhadap boot, restart, atau perubahan tanggal/jam/zona waktu -> jadwalkan ulang alarm & perbarui widget
        if (action == Intent.ACTION_BOOT_COMPLETED ||
            action == Intent.ACTION_MY_PACKAGE_REPLACED ||
            action == "android.intent.action.QUICKBOOT_POWERON" ||
            action == "com.htc.intent.action.QUICKBOOT_POWERON" ||
            action == Intent.ACTION_DATE_CHANGED ||
            action == Intent.ACTION_TIME_CHANGED ||
            action == Intent.ACTION_TIMEZONE_CHANGED
        ) {
            Log.d(TAG, "System event ($action). Rescheduling prayer alarms and refreshing widgets...")
            PrayerAlarmScheduler.schedulePrayerNotifications(context)
            updateAllPrayerWidgets(context)
            return
        }

        val prayerName = intent.getStringExtra(EXTRA_PRAYER_NAME) ?: "Sholat"
        val locationName = intent.getStringExtra(EXTRA_LOCATION_NAME) ?: "Wilayah Anda"
        val notifId = intent.getIntExtra(EXTRA_NOTIF_ID, DEFAULT_NOTIF_ID)

        showPrayerNotification(context, prayerName, locationName, notifId)

        // Perbarui / jadwalkan sholat berikutnya agar antrean 7 hari tetap terisi
        PrayerAlarmScheduler.schedulePrayerNotifications(context)

        // Perbarui widget waktu sholat di layar utama secara instan
        updateAllPrayerWidgets(context)
    }

    fun showPrayerNotification(
        context: Context,
        prayerName: String,
        locationName: String,
        notifId: Int = DEFAULT_NOTIF_ID
    ) {
        val notificationManager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager ?: return

        val soundId = PrayerPreferences.getAdhanSound(context)
        val soundRes = when (soundId) {
            PrayerPreferences.SOUND_MADINAH -> R.raw.adzan_madinah
            else -> R.raw.adzan_makkah
        }

        val soundUri = Uri.parse("android.resource://${context.packageName}/$soundRes")
        val activeChannelId = "${CHANNEL_ID}_$soundId"

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val audioAttributes = AudioAttributes.Builder()
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .setUsage(AudioAttributes.USAGE_ALARM)
                .build()

            val channel = NotificationChannel(
                activeChannelId,
                "Jadwal Sholat & Azan",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Notifikasi suara azan saat waktu sholat tiba"
                setSound(soundUri, audioAttributes)
                enableVibration(true)
                lockscreenVisibility = Notification.VISIBILITY_PUBLIC
                setBypassDnd(true)
            }
            notificationManager.createNotificationChannel(channel)
        }

        val openAppIntent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }

        val pendingIntent = PendingIntent.getActivity(
            context,
            notifId,
            openAppIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(context, activeChannelId)
            .setSmallIcon(R.drawable.dr_logo)
            .setContentTitle("Waktu Sholat $prayerName Telah Tiba")
            .setContentText("Mari tunaikan sholat $prayerName untuk wilayah $locationName.")
            .setPriority(NotificationCompat.PRIORITY_MAX)
            .setCategory(NotificationCompat.CATEGORY_ALARM)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .setSound(soundUri)
            .build()

        notificationManager.notify(notifId, notification)
    }
}
