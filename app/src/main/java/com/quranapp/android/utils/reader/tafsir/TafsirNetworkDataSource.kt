package com.quranapp.android.utils.reader.tafsir

import com.quranapp.android.api.RetrofitInstance
import com.quranapp.android.api.models.tafsir.TafsirModel
import com.quranapp.android.utils.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject

object TafsirNetworkDataSource {
    private val client: OkHttpClient by lazy { RetrofitInstance.okHttpClient }

    private val QURAN_COM_TAFSIR_IDS = mapOf(
        "ar_tafsir-ibn-kathir" to 14,
        "ar_tafsir-muyassar" to 16,
        "en_tafsir-ibn-kathir" to 169,
        "ru_tafsir-al-sadi" to 170,
        "ur_tafsir-ibn-kathir" to 160,
        "ur_tafsir-bayan-ul-quran" to 159,
        "ku-tafsir-rebar" to 804,
        "bn_tafsir-ibn-kathir" to 164
    )

    suspend fun fetchTafsirForSurah(tafsirKey: String, chapterNo: Int): List<TafsirModel> =
        withContext(Dispatchers.IO) {
            if (tafsirKey.startsWith("id") || tafsirKey.contains("kemenag") || tafsirKey.contains("jalalayn")) {
                fetchEquranSurahTafsir(tafsirKey, chapterNo)
            } else {
                fetchQuranComSurahTafsir(tafsirKey, chapterNo)
            }
        }

    suspend fun fetchTafsirForVerse(tafsirKey: String, chapterNo: Int, verseNo: Int): TafsirModel? =
        withContext(Dispatchers.IO) {
            if (tafsirKey.startsWith("id") || tafsirKey.contains("kemenag") || tafsirKey.contains("jalalayn")) {
                val surahTafsirs = fetchEquranSurahTafsir(tafsirKey, chapterNo)
                val vKey = "$chapterNo:$verseNo"
                surahTafsirs.firstOrNull { it.verseKey == vKey || it.verses.contains(vKey) }
            } else {
                fetchQuranComVerseTafsir(tafsirKey, chapterNo, verseNo)
            }
        }

    fun fetchEquranSurahTafsir(tafsirKey: String, chapterNo: Int): List<TafsirModel> {
        val url = "https://equran.id/api/v2/tafsir/$chapterNo"
        val request = Request.Builder()
            .url(url)
            .header("User-Agent", "QuranMu/1.0")
            .build()

        return try {
            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) return emptyList()
                val body = response.body?.string() ?: return emptyList()
                val root = JSONObject(body)
                val data = root.optJSONObject("data") ?: return emptyList()
                val tafsirArray = data.optJSONArray("tafsir") ?: return emptyList()

                val result = ArrayList<TafsirModel>(tafsirArray.length())
                for (i in 0 until tafsirArray.length()) {
                    val item = tafsirArray.getJSONObject(i)
                    val ayatNo = item.getInt("ayat")
                    val teks = item.getString("teks")
                    val vKey = "$chapterNo:$ayatNo"
                    result.add(
                        TafsirModel(
                            key = tafsirKey,
                            verseKey = vKey,
                            verses = listOf(vKey),
                            text = teks
                        )
                    )
                }
                result
            }
        } catch (e: Exception) {
            Log.saveError(e, "fetchEquranSurahTafsir")
            emptyList()
        }
    }

    private fun fetchQuranComSurahTafsir(tafsirKey: String, chapterNo: Int): List<TafsirModel> {
        val firstVerse = fetchQuranComVerseTafsir(tafsirKey, chapterNo, 1)
        return if (firstVerse != null) listOf(firstVerse) else emptyList()
    }

    fun fetchQuranComVerseTafsir(tafsirKey: String, chapterNo: Int, verseNo: Int): TafsirModel? {
        val resourceId = QURAN_COM_TAFSIR_IDS[tafsirKey] ?: 169
        val url = "https://api.quran.com/api/v4/tafsirs/$resourceId/by_ayah/$chapterNo:$verseNo"
        val request = Request.Builder()
            .url(url)
            .header("User-Agent", "QuranMu/1.0")
            .build()

        return try {
            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) return null
                val body = response.body?.string() ?: return null
                val root = JSONObject(body)
                val tafsirObj = root.optJSONObject("tafsir") ?: return null
                val text = tafsirObj.optString("text", "")
                val vKey = "$chapterNo:$verseNo"
                TafsirModel(
                    key = tafsirKey,
                    verseKey = vKey,
                    verses = listOf(vKey),
                    text = text
                )
            }
        } catch (e: Exception) {
            Log.saveError(e, "fetchQuranComVerseTafsir")
            null
        }
    }
}
