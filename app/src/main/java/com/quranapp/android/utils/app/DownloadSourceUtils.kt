package com.quranapp.android.utils.app

import android.content.Context
import androidx.compose.runtime.Composable
import com.quranapp.android.api.ApiConfig
import com.quranapp.android.api.RetrofitInstance
import com.quranapp.android.compose.utils.preferences.AppPreferences
import com.quranapp.android.utils.sharedPrefs.SPAppConfigs

enum class ResourceDownloadProxy(val value: String) {
    ALFAAZ_PLUS("alfaazplus"),
    GITHUB("github"),
    JSDELIVR("jsdelivr");

    companion object {
        val DEFAULT = JSDELIVR

        fun fromValue(value: String): ResourceDownloadProxy {
            if (value == "alfaazplus") return JSDELIVR
            return ResourceDownloadProxy.entries.firstOrNull { it.value == value } ?: JSDELIVR
        }
    }
}

object DownloadSourceUtils {
    @Composable
    fun observeCurrentSourceName(): String {
        return getDownloadSourceName(AppPreferences.observeResourceDownloadProxy())
    }

    fun getDownloadSourceName(src: ResourceDownloadProxy): String {
        return when (src) {
            ResourceDownloadProxy.ALFAAZ_PLUS,
            ResourceDownloadProxy.JSDELIVR -> "cdn.jsdelivr.net"
            ResourceDownloadProxy.GITHUB -> "raw.githubusercontent.com"
        }
    }

    fun getDownloadSourceRoot(): String {
        return when (AppPreferences.getResourceDownloadProxy()) {
            ResourceDownloadProxy.ALFAAZ_PLUS,
            ResourceDownloadProxy.JSDELIVR -> ApiConfig.JS_DELIVR_ROOT
            ResourceDownloadProxy.GITHUB -> ApiConfig.GH_RAW_ROOT
        }
    }

    fun getDownloadSourceBaseUrl(): String {
        return when (AppPreferences.getResourceDownloadProxy()) {
            ResourceDownloadProxy.ALFAAZ_PLUS -> ApiConfig.GH_PROXY_BASE_URL
            ResourceDownloadProxy.GITHUB -> ApiConfig.GH_RAW_BASE_URL
            ResourceDownloadProxy.JSDELIVR -> ApiConfig.JS_DELIVR_BASE_URL
        }
    }

    suspend fun setDownloadSource(downloadSrc: ResourceDownloadProxy) {
        AppPreferences.setResourceDownloadProxy(downloadSrc)
        resetDownloadSourceBaseUrl()
    }

    @JvmStatic
    fun resetDownloadSourceBaseUrl() {
        RetrofitInstance.githubProxyBaseUrl = getDownloadSourceBaseUrl()
        RetrofitInstance.githubLikeProxyBaseUrl = getDownloadSourceRoot()
        RetrofitInstance.resetGithubApi()
    }
}