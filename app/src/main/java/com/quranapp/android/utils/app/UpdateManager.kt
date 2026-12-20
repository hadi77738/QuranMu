package com.quranapp.android.utils.app

import android.content.Context
import com.quranapp.android.utils.univ.FileUtils
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * Triggers background resource updates (translations, recitations, tafsirs, WBW)
 * and removes any stale upstream app_updates cache file.
 */
class UpdateManager private constructor(private val ctx: Context) {
    companion object {
        @Volatile
        private var INSTANCE: UpdateManager? = null

        fun getInstance(context: Context): UpdateManager {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: UpdateManager(context.applicationContext).also { INSTANCE = it }
            }
        }
    }

    init {
        refreshResourceUpdates()
    }

    fun refreshResourceUpdates() {
        CoroutineScope(Dispatchers.IO).launch {
            withContext(Dispatchers.IO) {
                try {
                    val updatesFile = FileUtils.newInstance(ctx).appUpdatesFile
                    if (updatesFile.exists()) {
                        updatesFile.delete()
                    }
                } catch (_: Exception) {
                }
            }

            ResourceUpdateManager.getInstance(ctx).checkAndPerformUpdates()
        }
    }
}
