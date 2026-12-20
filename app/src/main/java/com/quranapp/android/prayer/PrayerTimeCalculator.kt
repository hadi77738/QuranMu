package com.quranapp.android.prayer

import java.util.Calendar
import java.util.Date
import kotlin.math.abs
import kotlin.math.acos
import kotlin.math.atan
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.roundToLong
import kotlin.math.sin
import kotlin.math.tan

data class PrayerTimeData(
    val locationName: String,
    val latitude: Double,
    val longitude: Double,
    val subuh: Date,
    val terbit: Date,
    val dzuhur: Date,
    val ashar: Date,
    val maghrib: Date,
    val isya: Date,
    val nextPrayerName: String,
    val nextPrayerTime: Date,
    val timeRemainingMillis: Long
) {
    fun formatTime(date: Date): String {
        val cal = Calendar.getInstance().apply { time = date }
        val h = cal.get(Calendar.HOUR_OF_DAY).toString().padStart(2, '0')
        val m = cal.get(Calendar.MINUTE).toString().padStart(2, '0')
        return "$h:$m"
    }
}

object PrayerTimeCalculator {
    const val DEFAULT_LAT = -6.2088
    const val DEFAULT_LNG = 106.8456
    const val DEFAULT_LOCATION_NAME = "Jakarta, Indonesia"

    /**
     * Hitung arah kiblat (Great-Circle bearing ke Ka'bah di Makkah)
     */
    fun calculateQibla(latitude: Double, longitude: Double): Double {
        val makkahLat = Math.toRadians(21.4225)
        val makkahLng = Math.toRadians(39.8262)
        val phi = Math.toRadians(latitude)
        val lambda = Math.toRadians(longitude)
        val deltaLambda = makkahLng - lambda

        val y = sin(deltaLambda)
        val x = cos(phi) * tan(makkahLat) - sin(phi) * cos(deltaLambda)
        val qibla = Math.toDegrees(atan2(y, x))
        return (qibla + 360.0) % 360.0
    }

    /**
     * Hitung waktu 5 sholat + Syuruq berdasarkan rumus hisab astronomis standar Kemenag RI (+2 menit ikhtiyat)
     */
    fun getPrayerTimes(
        latitude: Double = DEFAULT_LAT,
        longitude: Double = DEFAULT_LNG,
        locationName: String = DEFAULT_LOCATION_NAME,
        date: Date = Date()
    ): PrayerTimeData {
        val times = calculateAstronomicalTimes(latitude, longitude, date)
        val subuh = times["Subuh"]!!
        val terbit = times["Terbit"]!!
        val dzuhur = times["Dzuhur"]!!
        val ashar = times["Ashar"]!!
        val maghrib = times["Maghrib"]!!
        val isya = times["Isya"]!!

        val now = date.time
        var nextName = "Subuh"
        var nextTime = subuh

        when {
            now < subuh.time -> {
                nextName = "Subuh"
                nextTime = subuh
            }
            now < terbit.time -> {
                nextName = "Syuruq"
                nextTime = terbit
            }
            now < dzuhur.time -> {
                nextName = "Dzuhur"
                nextTime = dzuhur
            }
            now < ashar.time -> {
                nextName = "Ashar"
                nextTime = ashar
            }
            now < maghrib.time -> {
                nextName = "Maghrib"
                nextTime = maghrib
            }
            now < isya.time -> {
                nextName = "Isya"
                nextTime = isya
            }
            else -> {
                // Lewat Isya, waktu berikutnya adalah Subuh besok
                val calTomorrow = Calendar.getInstance().apply {
                    time = date
                    add(Calendar.DAY_OF_YEAR, 1)
                }
                val tomorrowTimes = calculateAstronomicalTimes(latitude, longitude, calTomorrow.time)
                nextName = "Subuh"
                nextTime = tomorrowTimes["Subuh"]!!
            }
        }

        val remaining = (nextTime.time - now).coerceAtLeast(0L)

        return PrayerTimeData(
            locationName = locationName,
            latitude = latitude,
            longitude = longitude,
            subuh = subuh,
            terbit = terbit,
            dzuhur = dzuhur,
            ashar = ashar,
            maghrib = maghrib,
            isya = isya,
            nextPrayerName = nextName,
            nextPrayerTime = nextTime,
            timeRemainingMillis = remaining
        )
    }

    private fun calculateAstronomicalTimes(
        latitude: Double,
        longitude: Double,
        date: Date
    ): Map<String, Date> {
        val cal = Calendar.getInstance().apply { time = date }
        val timezone = cal.timeZone.getOffset(date.time) / (1000.0 * 3600.0)
        val dayOfYear = cal.get(Calendar.DAY_OF_YEAR)
        val gamma = 2.0 * Math.PI / 365.0 * (dayOfYear - 1)

        // Equation of time (menit)
        val eqTime = 229.18 * (
            0.000075 +
                0.001868 * cos(gamma) -
                0.032077 * sin(gamma) -
                0.014615 * cos(2.0 * gamma) -
                0.040849 * sin(2.0 * gamma)
            )

        // Solar declination (radian)
        val decl = 0.006918 -
            0.399912 * cos(gamma) +
            0.070257 * sin(gamma) -
            0.006758 * cos(2.0 * gamma) +
            0.000907 * sin(2.0 * gamma) -
            0.002697 * cos(3.0 * gamma) +
            0.00148 * sin(3.0 * gamma)

        val latRad = Math.toRadians(latitude)
        val solarNoon = 12.0 + timezone - (longitude / 15.0) - (eqTime / 60.0)

        fun hourAngle(angleDeg: Double, isNegative: Boolean = false): Double {
            val angleRad = Math.toRadians(angleDeg)
            val v = (sin(angleRad) - sin(latRad) * sin(decl)) / (cos(latRad) * cos(decl))
            val clamped = v.coerceIn(-1.0, 1.0)
            val ha = Math.toDegrees(acos(clamped)) / 15.0
            return if (isNegative) -ha else ha
        }

        val subuhHours = solarNoon + hourAngle(-20.0, isNegative = true)
        val sunriseHours = solarNoon + hourAngle(-0.833, isNegative = true)
        val dzuhurHours = solarNoon
        val asharAngle = Math.toDegrees(atan(1.0 + tan(abs(latRad - decl))))
        val asharHours = solarNoon + hourAngle(90.0 - asharAngle)
        val maghribHours = solarNoon + hourAngle(-0.833)
        val isyaHours = solarNoon + hourAngle(-18.0)

        fun toDate(hours: Double): Date {
            val h = floor(hours).toInt()
            val m = ((hours - h) * 60.0).roundToLong().toInt()
            val c = Calendar.getInstance().apply {
                time = date
                set(Calendar.HOUR_OF_DAY, h.coerceIn(0, 23))
                set(Calendar.MINUTE, m.coerceIn(0, 59))
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }
            return c.time
        }

        // Ditambahkan ikhtiyat +2 menit (standar Kemenag RI)
        val ikhtiyatHours = 2.0 / 60.0

        return mapOf(
            "Subuh" to toDate(subuhHours + ikhtiyatHours),
            "Terbit" to toDate(sunriseHours),
            "Dzuhur" to toDate(dzuhurHours + ikhtiyatHours),
            "Ashar" to toDate(asharHours + ikhtiyatHours),
            "Maghrib" to toDate(maghribHours + ikhtiyatHours),
            "Isya" to toDate(isyaHours + ikhtiyatHours)
        )
    }

    /**
     * Format tanggal Hijriyah perkiraan (Islamic Lunar Calendar)
     */
    fun getEstimatedHijriDate(date: Date = Date()): String {
        val cal = Calendar.getInstance().apply { time = date }
        val day = cal.get(Calendar.DAY_OF_MONTH)
        val month = cal.get(Calendar.MONTH)
        val year = cal.get(Calendar.YEAR)

        // Perhitungan Julian Day Number
        val a = (14 - (month + 1)) / 12
        val y = year + 4800 - a
        val m = (month + 1) + 12 * a - 3
        var jdn = day + (153 * m + 2) / 5 + 365 * y + y / 4 - y / 100 + y / 400 - 32045

        // Konversi ke Hijriyah
        val l = jdn - 1948440 + 10632
        val n = ((l - 1) / 10631).toInt()
        val lPrime = l - 10631 * n + 354
        val j = (((10985 - lPrime) / 5316).toInt()) * (((50 * lPrime) / 17719).toInt()) +
            ((lPrime / 5670).toInt()) * (((43 * lPrime) / 15238).toInt())
        val lDoublePrime = lPrime - (((30 - j) / 15).toInt()) * (((17719 * j) / 50).toInt()) -
            ((j / 16).toInt()) * (((15238 * j) / 43).toInt()) + 29
        val mHijri = ((24 * lDoublePrime) / 709).toInt()
        val dHijri = lDoublePrime - ((709 * mHijri) / 24).toInt()
        val yHijri = 30 * n + j - 30

        val hijriMonths = arrayOf(
            "Muharram", "Safar", "Rabiul Awal", "Rabiul Akhir",
            "Jumadil Awal", "Jumadil Akhir", "Rajab", "Sya'ban",
            "Ramadhan", "Syawwal", "Dzulqa'dah", "Dzulhijjah"
        )

        val monthName = hijriMonths.getOrElse(mHijri - 1) { "Bulan Hijriyah" }
        return "$dHijri $monthName $yHijri H"
    }
}
