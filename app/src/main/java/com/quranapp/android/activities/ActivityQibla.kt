package com.quranapp.android.activities

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.ui.platform.LocalContext
import com.quranapp.android.activities.base.BaseActivity
import com.quranapp.android.compose.theme.QuranAppTheme
import com.quranapp.android.prayer.AutoLocationManager
import com.quranapp.android.qibla.QiblaScreen

class ActivityQibla : BaseActivity() {
    override fun getLayoutResource() = 0

    override fun onActivityInflated(activityView: View, savedInstanceState: Bundle?) {
        setContent {
            QuranAppTheme {
                val context = LocalContext.current

                val permissionLauncher = rememberLauncherForActivityResult(
                    contract = ActivityResultContracts.RequestMultiplePermissions()
                ) { permissions ->
                    val granted = permissions.values.any { it }
                    if (granted) {
                        AutoLocationManager.refreshLocation(context) { success, name ->
                            if (success) {
                                Toast.makeText(context, "Lokasi diperbarui: $name", Toast.LENGTH_SHORT).show()
                            }
                        }
                    } else {
                        Toast.makeText(context, "Izin lokasi diperlukan", Toast.LENGTH_SHORT).show()
                    }
                }

                QiblaScreen(
                    onBackClick = { finish() },
                    onChangeCityClick = {
                        if (AutoLocationManager.hasLocationPermission(context)) {
                            AutoLocationManager.refreshLocation(context) { success, name ->
                                if (success) {
                                    Toast.makeText(context, "Lokasi diperbarui: $name", Toast.LENGTH_SHORT).show()
                                } else {
                                    Toast.makeText(context, "Gagal memperbarui: $name", Toast.LENGTH_SHORT).show()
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
                )
            }
        }
    }
}
