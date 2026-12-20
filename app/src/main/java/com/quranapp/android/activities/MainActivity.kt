package com.quranapp.android.activities

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.view.View
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import com.quranapp.android.activities.base.BaseActivity
import com.quranapp.android.compose.screens.MainScreen
import com.quranapp.android.compose.theme.QuranAppTheme
import com.quranapp.android.prayer.AutoLocationManager
import com.quranapp.android.prayer.updateAllPrayerWidgets
import com.quranapp.android.utils.app.AppActions.checkForCrashLogs
import com.quranapp.android.utils.app.AppActions.scheduleActions
import com.quranapp.android.utils.app.UpdateManager
import com.quranapp.android.utils.sharedPrefs.SPAppActions
import com.quranapp.android.views.reader.updateAllVotdWidgets

class MainActivity : BaseActivity() {

    private val permissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val locationGranted = permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
                permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        if (locationGranted) {
            AutoLocationManager.refreshLocation(this)
        }
        com.quranapp.android.prayer.PrayerAlarmScheduler.schedulePrayerNotifications(this)
        if (!com.quranapp.android.prayer.BatteryOptimizationUtils.isIgnoringBatteryOptimizations(this)) {
            com.quranapp.android.prayer.BatteryOptimizationUtils.requestIgnoreBatteryOptimizations(this)
        }
    }

    override fun getLayoutResource() = 0

    override fun onResume() {
        super.onResume()

        updateAllVotdWidgets(this)
        updateAllPrayerWidgets(this)
    }

    override fun initCreate(savedInstanceState: Bundle?) {
        // Trigger background resource (translation/recitation) update checks without checking upstream app updates
        UpdateManager.getInstance(this)

        if (this.isOnboardingRequired) {
            initOnboarding()
            return
        }

        super.initCreate(savedInstanceState)
    }

    override fun onActivityInflated(activityView: View, savedInstanceState: Bundle?) {
        if (this.isOnboardingRequired) {
            return
        }

        initActions()
        checkAndRequestInitialPermissions()

        setContent {
            QuranAppTheme {
                MainScreen()
            }
        }
    }

    private fun checkAndRequestInitialPermissions() {
        val prefs = getSharedPreferences("quranmu_permissions_prefs", Context.MODE_PRIVATE)
        val hasRequested = prefs.getBoolean("has_requested_initial_permissions", false)
        if (!hasRequested) {
            prefs.edit().putBoolean("has_requested_initial_permissions", true).apply()

            val permissionsToRequest = mutableListOf<String>()

            if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
                ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                permissionsToRequest.add(Manifest.permission.ACCESS_FINE_LOCATION)
                permissionsToRequest.add(Manifest.permission.ACCESS_COARSE_LOCATION)
            }

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                    permissionsToRequest.add(Manifest.permission.POST_NOTIFICATIONS)
                }
            }

            if (permissionsToRequest.isNotEmpty()) {
                permissionLauncher.launch(permissionsToRequest.toTypedArray())
            } else {
                if (!com.quranapp.android.prayer.BatteryOptimizationUtils.isIgnoringBatteryOptimizations(this)) {
                    com.quranapp.android.prayer.BatteryOptimizationUtils.requestIgnoreBatteryOptimizations(this)
                }
            }
        }
        com.quranapp.android.prayer.PrayerAlarmScheduler.schedulePrayerNotifications(this)
    }

    private fun initActions() {
        scheduleActions(this)
        checkForCrashLogs(this)
    }

    private val isOnboardingRequired get() = SPAppActions.getRequireOnboarding(this)

    private fun initOnboarding() {
        startActivity(Intent(this, ActivityOnboarding::class.java))
        finish()
    }
}
