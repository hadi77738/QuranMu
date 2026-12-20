package com.quranapp.android.prayer

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.location.Geocoder
import android.location.Location
import android.location.LocationListener
import android.location.LocationManager
import android.os.Build
import android.os.Bundle
import android.os.Looper
import androidx.core.content.ContextCompat
import com.quranapp.android.utils.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.Locale

object AutoLocationManager {

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing = _isRefreshing.asStateFlow()

    fun hasLocationPermission(context: Context): Boolean {
        val fine = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
        val coarse = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
        return fine || coarse
    }

    @SuppressLint("MissingPermission")
    fun refreshLocation(
        context: Context,
        onResult: ((success: Boolean, locationName: String) -> Unit)? = null
    ) {
        if (!hasLocationPermission(context)) {
            onResult?.invoke(false, "Izin lokasi belum diberikan")
            return
        }

        _isRefreshing.value = true
        val lm = context.getSystemService(Context.LOCATION_SERVICE) as? LocationManager
        if (lm == null) {
            _isRefreshing.value = false
            onResult?.invoke(false, "Layanan lokasi tidak tersedia")
            return
        }

        CoroutineScope(Dispatchers.IO).launch {
            try {
                // Cari lokasi terakhir terbaik
                val providers = listOf(
                    LocationManager.GPS_PROVIDER,
                    LocationManager.NETWORK_PROVIDER,
                    LocationManager.PASSIVE_PROVIDER
                )

                var bestLocation: Location? = null
                for (provider in providers) {
                    try {
                        if (lm.isProviderEnabled(provider)) {
                            val loc = lm.getLastKnownLocation(provider)
                            if (loc != null) {
                                if (bestLocation == null || loc.accuracy < bestLocation.accuracy) {
                                    bestLocation = loc
                                }
                            }
                        }
                    } catch (e: Exception) {
                        Log.saveError(e, "getLastKnownLocation_$provider")
                    }
                }

                if (bestLocation != null) {
                    resolveAndSaveLocation(context, bestLocation, onResult)
                } else {
                    // Minta update lokasi secara aktif
                    withContext(Dispatchers.Main) {
                        requestSingleUpdate(context, lm, onResult)
                    }
                }
            } catch (e: Exception) {
                Log.saveError(e, "refreshLocation")
                _isRefreshing.value = false
                withContext(Dispatchers.Main) {
                    onResult?.invoke(false, "Gagal mendeteksi lokasi")
                }
            }
        }
    }

    @SuppressLint("MissingPermission")
    private fun requestSingleUpdate(
        context: Context,
        lm: LocationManager,
        onResult: ((success: Boolean, locationName: String) -> Unit)?
    ) {
        val provider = when {
            lm.isProviderEnabled(LocationManager.NETWORK_PROVIDER) -> LocationManager.NETWORK_PROVIDER
            lm.isProviderEnabled(LocationManager.GPS_PROVIDER) -> LocationManager.GPS_PROVIDER
            else -> null
        }

        if (provider == null) {
            _isRefreshing.value = false
            onResult?.invoke(false, "GPS atau Lokasi Jaringan tidak aktif")
            return
        }

        val listener = object : LocationListener {
            override fun onLocationChanged(location: Location) {
                try {
                    lm.removeUpdates(this)
                } catch (e: Exception) {}

                CoroutineScope(Dispatchers.IO).launch {
                    resolveAndSaveLocation(context, location, onResult)
                }
            }

            override fun onProviderDisabled(provider: String) {
                _isRefreshing.value = false
                onResult?.invoke(false, "Provider $provider nonaktif")
            }

            override fun onProviderEnabled(provider: String) {}
            @Deprecated("Deprecated in Java")
            override fun onStatusChanged(provider: String?, status: Int, extras: Bundle?) {}
        }

        try {
            lm.requestSingleUpdate(provider, listener, Looper.getMainLooper())
        } catch (e: Exception) {
            try {
                lm.requestLocationUpdates(provider, 1000L, 10f, listener, Looper.getMainLooper())
            } catch (e2: Exception) {
                _isRefreshing.value = false
                onResult?.invoke(false, "Gagal meminta pembaruan GPS")
            }
        }
    }

    private suspend fun resolveAndSaveLocation(
        context: Context,
        location: Location,
        onResult: ((success: Boolean, locationName: String) -> Unit)?
    ) {
        val lat = location.latitude
        val lng = location.longitude
        var resolvedName = "Kecamatan Terdeteksi"

        try {
            val geocoder = Geocoder(context, Locale("in", "ID"))
            @Suppress("DEPRECATION")
            val addresses = geocoder.getFromLocation(lat, lng, 1)

            if (!addresses.isNullOrEmpty()) {
                val addr = addresses[0]
                // subLocality = Kecamatan di Indonesia (misal: "Lowokwaru", "Gambir", "Tebet")
                val kecamatan = addr.subLocality
                val kota = addr.locality ?: addr.subAdminArea

                resolvedName = when {
                    !kecamatan.isNullOrBlank() && !kota.isNullOrBlank() -> "$kecamatan, $kota"
                    !kecamatan.isNullOrBlank() -> "Kec. $kecamatan"
                    !kota.isNullOrBlank() -> kota
                    !addr.adminArea.isNullOrBlank() -> addr.adminArea
                    else -> "Lokasi Terdeteksi"
                }
            }
        } catch (e: Exception) {
            Log.saveError(e, "Geocoder")
            // Fallback nama berbasis koordinat atau default
            resolvedName = "Kec. %.3f, %.3f".format(lat, lng)
        }

        PrayerPreferences.setLocation(
            context = context,
            locationName = resolvedName,
            latitude = lat,
            longitude = lng,
            isGps = true
        )

        _isRefreshing.value = false

        withContext(Dispatchers.Main) {
            onResult?.invoke(true, resolvedName)
        }
    }
}
