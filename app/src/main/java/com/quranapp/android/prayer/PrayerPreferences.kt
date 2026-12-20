package com.quranapp.android.prayer

import android.content.Context
import androidx.core.content.edit
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

object PrayerPreferences {
    private const val PREFS_NAME = "sp_prayer_configs"

    private const val KEY_LATITUDE = "key.prayer.latitude"
    private const val KEY_LONGITUDE = "key.prayer.longitude"
    private const val KEY_LOCATION_NAME = "key.prayer.location_name"
    private const val KEY_IS_GPS_ACTIVE = "key.prayer.is_gps_active"
    private const val KEY_ADHAN_SOUND = "key.prayer.adhan_sound"

    private const val KEY_NOTIF_SUBUH = "key.prayer.notif_subuh"
    private const val KEY_NOTIF_DZUHUR = "key.prayer.notif_dzuhur"
    private const val KEY_NOTIF_ASHAR = "key.prayer.notif_ashar"
    private const val KEY_NOTIF_MAGHRIB = "key.prayer.notif_maghrib"
    private const val KEY_NOTIF_ISYA = "key.prayer.notif_isya"

    const val SOUND_MADINAH = "adzan_madinah"
    const val SOUND_MAKKAH = "adzan_makkah"

    private val _locationFlow = MutableStateFlow(
        IndonesianCity(
            name = "Jakarta Pusat",
            province = "DKI Jakarta",
            latitude = PrayerTimeCalculator.DEFAULT_LAT,
            longitude = PrayerTimeCalculator.DEFAULT_LNG
        )
    )
    val locationFlow: StateFlow<IndonesianCity> = _locationFlow.asStateFlow()

    private fun sp(context: Context) =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun init(context: Context) {
        val sp = sp(context)
        val lat = sp.getFloat(KEY_LATITUDE, PrayerTimeCalculator.DEFAULT_LAT.toFloat()).toDouble()
        val lng = sp.getFloat(KEY_LONGITUDE, PrayerTimeCalculator.DEFAULT_LNG.toFloat()).toDouble()
        val loc = sp.getString(KEY_LOCATION_NAME, PrayerTimeCalculator.DEFAULT_LOCATION_NAME)
            ?: PrayerTimeCalculator.DEFAULT_LOCATION_NAME

        _locationFlow.value = IndonesianCity(
            name = loc,
            province = "Indonesia",
            latitude = lat,
            longitude = lng
        )
    }

    fun setLocation(
        context: Context,
        locationName: String,
        latitude: Double,
        longitude: Double,
        isGps: Boolean = false
    ) {
        sp(context).edit {
            putString(KEY_LOCATION_NAME, locationName)
            putFloat(KEY_LATITUDE, latitude.toFloat())
            putFloat(KEY_LONGITUDE, longitude.toFloat())
            putBoolean(KEY_IS_GPS_ACTIVE, isGps)
        }
        _locationFlow.value = IndonesianCity(
            name = locationName,
            province = "Indonesia",
            latitude = latitude,
            longitude = longitude
        )
        // Jadwalkan ulang alarm sholat dan perbarui widget saat lokasi berubah
        PrayerAlarmScheduler.scheduleNextPrayer(context)
        updateAllPrayerWidgets(context)
    }

    fun getLocationName(context: Context): String =
        sp(context).getString(KEY_LOCATION_NAME, PrayerTimeCalculator.DEFAULT_LOCATION_NAME)
            ?: PrayerTimeCalculator.DEFAULT_LOCATION_NAME

    fun getLatitude(context: Context): Double =
        sp(context).getFloat(KEY_LATITUDE, PrayerTimeCalculator.DEFAULT_LAT.toFloat()).toDouble()

    fun getLongitude(context: Context): Double =
        sp(context).getFloat(KEY_LONGITUDE, PrayerTimeCalculator.DEFAULT_LNG.toFloat()).toDouble()

    fun isGpsActive(context: Context): Boolean =
        sp(context).getBoolean(KEY_IS_GPS_ACTIVE, false)

    fun getAdhanSound(context: Context): String {
        val saved = sp(context).getString(KEY_ADHAN_SOUND, SOUND_MAKKAH) ?: SOUND_MAKKAH
        return if (saved == SOUND_MADINAH) SOUND_MADINAH else SOUND_MAKKAH
    }

    fun setAdhanSound(context: Context, soundId: String) {
        sp(context).edit {
            putString(KEY_ADHAN_SOUND, soundId)
        }
        PrayerAlarmScheduler.scheduleNextPrayer(context)
    }

    fun isPrayerNotifEnabled(context: Context, prayerName: String): Boolean {
        val key = when (prayerName.lowercase()) {
            "subuh" -> KEY_NOTIF_SUBUH
            "dzuhur" -> KEY_NOTIF_DZUHUR
            "ashar" -> KEY_NOTIF_ASHAR
            "maghrib" -> KEY_NOTIF_MAGHRIB
            "isya" -> KEY_NOTIF_ISYA
            else -> return true
        }
        return sp(context).getBoolean(key, true)
    }

    fun setPrayerNotifEnabled(context: Context, prayerName: String, enabled: Boolean) {
        val key = when (prayerName.lowercase()) {
            "subuh" -> KEY_NOTIF_SUBUH
            "dzuhur" -> KEY_NOTIF_DZUHUR
            "ashar" -> KEY_NOTIF_ASHAR
            "maghrib" -> KEY_NOTIF_MAGHRIB
            "isya" -> KEY_NOTIF_ISYA
            else -> return
        }
        sp(context).edit {
            putBoolean(key, enabled)
        }
        PrayerAlarmScheduler.scheduleNextPrayer(context)
    }
}
