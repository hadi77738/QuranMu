package com.quranapp.android.api

import com.quranapp.android.utils.app.DownloadSourceUtils
import okhttp3.ResponseBody
import retrofit2.Response

fun convertGhRawPathForMirror(rawPath: String, isJsDelivr: Boolean): String {
    if (!isJsDelivr) return rawPath
    // JsDelivr requires owner/repo@branch/file, whereas ghraw is owner/repo/branch/file
    // Example: AlfaazPlus/QuranAppInventory/master/... -> AlfaazPlus/QuranAppInventory@master/...
    val parts = rawPath.split('/', limit = 4)
    return if (parts.size >= 3 && !parts[1].contains('@')) {
        val owner = parts[0]
        val repo = parts[1]
        val branch = parts[2]
        val rest = parts.getOrNull(3)
        if (rest != null) "$owner/$repo@$branch/$rest" else "$owner/$repo@$branch"
    } else {
        rawPath
    }
}

/**
 * Resolves inventory URLs based on current download source preference.
 *
 * - `ghraw://relative/path` - converted into a fully qualified URL with the
 *   active mirror root from [DownloadSourceUtils.getDownloadSourceRoot].
 * - Any other string - returned as-is.
 */
fun resolveInventoryUrl(url: String): String {
    return if (url.startsWith("ghraw://")) {
        val rawPath = url.removePrefix("ghraw://").trimStart('/')
        val root = DownloadSourceUtils.getDownloadSourceRoot()
        val path = convertGhRawPathForMirror(rawPath, root.contains("jsdelivr.net"))
        root + path
    } else {
        url
    }
}

/**
 * Resolves inventory URLs for streaming download.
 *
 * - `ghraw://relative/path` - relative path after the scheme is fetched via [RetrofitInstance.githubLike]
 *   (mirror root from user settings).
 * - Any other string - treated as a full URL and fetched via [RetrofitInstance.any].
 */
suspend fun fetchInventoryStreamingResponse(url: String): Response<ResponseBody> {
    return if (url.startsWith("ghraw://")) {
        val rawPath = url.removePrefix("ghraw://").trimStart('/')
        val root = DownloadSourceUtils.getDownloadSourceRoot()
        val isJsDelivr = root.contains("jsdelivr.net")
        val path = convertGhRawPathForMirror(rawPath, isJsDelivr)

        var response: Response<ResponseBody>? = try {
            RetrofitInstance.githubLike.getRawContent(path)
        } catch (_: Exception) {
            null
        }

        // If primary mirror response fails or returns 404, fallback to direct GitHub raw
        if (response == null || !response.isSuccessful) {
            val fallbackUrl = ApiConfig.GH_RAW_ROOT + rawPath
            try {
                val fallbackResponse = RetrofitInstance.any.downloadStreaming(fallbackUrl)
                if (fallbackResponse.isSuccessful) {
                    response = fallbackResponse
                }
            } catch (_: Exception) {}
        }

        response ?: RetrofitInstance.githubLike.getRawContent(path)
    } else {
        RetrofitInstance.any.downloadStreaming(url)
    }
}
