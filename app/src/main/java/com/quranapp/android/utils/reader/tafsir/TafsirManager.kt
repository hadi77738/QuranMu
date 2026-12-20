package com.quranapp.android.utils.reader.tafsir

import android.content.Context
import com.quranapp.android.api.JsonHelper
import com.quranapp.android.api.RetrofitInstance
import com.quranapp.android.api.models.tafsir.AvailableTafsirsModel
import com.quranapp.android.api.models.tafsir.TafsirInfoModel
import com.quranapp.android.compose.utils.preferences.ReaderPreferences
import com.quranapp.android.utils.Log
import com.quranapp.android.utils.sharedPrefs.SPAppActions
import com.quranapp.android.utils.univ.FileUtils
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.IOException

object TafsirManager {
    private var availableTafsirsModel: AvailableTafsirsModel? = null

    @JvmStatic
    fun ensureInitialized(ctx: Context): AvailableTafsirsModel? {
        if (availableTafsirsModel == null) {
            try {
                val assetData = ctx.assets.open("inventory/tafsirs/available_tafsirs_info.json")
                    .use { it.bufferedReader(Charsets.UTF_8).readText() }
                val model = JsonHelper.json.decodeFromString<AvailableTafsirsModel>(assetData)
                val savedKey = "id_kemenag"
                model.tafsirs.values.forEach { list ->
                    list.forEach { it.isChecked = it.key == savedKey }
                }
                availableTafsirsModel = model
            } catch (e: Exception) {
                Log.saveError(e, "ensureInitialized")
            }
        }
        return availableTafsirsModel
    }

    @JvmStatic
    fun prepare(
        ctx: Context,
        force: Boolean,
        readyCallback: () -> Unit
    ) {
        ensureInitialized(ctx)

        if (!force && availableTafsirsModel != null) {
            readyCallback()
            return
        }

        loadTafsirs(ctx, force) { model ->
            if (model != null) {
                availableTafsirsModel = model
            }
            readyCallback()
        }
    }


    private fun loadTafsirs(
        ctx: Context,
        force: Boolean,
        callback: (AvailableTafsirsModel?) -> Unit
    ) {
        val fileUtils = FileUtils.newInstance(ctx)
        val tafsirsFile = fileUtils.tafsirsManifestFile

        CoroutineScope(Dispatchers.IO).launch {
            try {
                var stringData: String? = null
                if (!force && tafsirsFile.exists()) {
                    val content = tafsirsFile.readText()
                    if (content.isNotEmpty() && content.contains("id_kemenag")) {
                        stringData = content
                    }
                }

                if (stringData == null) {
                    val assetData = ctx.assets.open("inventory/tafsirs/available_tafsirs_info.json")
                        .use { it.bufferedReader(Charsets.UTF_8).readText() }
                    try {
                        fileUtils.createFile(tafsirsFile)
                        tafsirsFile.writeText(assetData)
                    } catch (e: Exception) {
                        Log.saveError(e, "saveTafsirsManifest")
                    }
                    stringData = assetData
                }

                withContext(Dispatchers.Main) {
                    postTafsirsLoad(ctx, stringData, callback)
                }
            } catch (e: Exception) {
                Log.saveError(e, "loadTafsirs")
                e.printStackTrace()
                withContext(Dispatchers.Main) {
                    callback(null)
                }
            }
        }
    }

    private suspend fun postTafsirsLoad(
        ctx: Context,
        stringData: String,
        callback: (AvailableTafsirsModel?) -> Unit
    ) {
        SPAppActions.setFetchTafsirsForce(ctx, false)
        var savedTafsirKey = ReaderPreferences.getTafsirId()
        if (savedTafsirKey == null) {
            savedTafsirKey = "id_kemenag"
            ReaderPreferences.setTafsirId(savedTafsirKey)
        }

        try {
            val availableTafsirsModel = JsonHelper.json.decodeFromString<AvailableTafsirsModel>(
                stringData
            )

            availableTafsirsModel.tafsirs.values.forEach { tafsirModels ->
                tafsirModels.forEach { tafsirModel ->
                    tafsirModel.isChecked = tafsirModel.key == savedTafsirKey
                }
            }

            callback(availableTafsirsModel)
        } catch (e: Exception) {
            Log.saveError(e, "postTafsirsLoad")
            e.printStackTrace()
            try {
                val assetData = ctx.assets.open("inventory/tafsirs/available_tafsirs_info.json")
                    .use { it.bufferedReader(Charsets.UTF_8).readText() }
                val fallbackModel = JsonHelper.json.decodeFromString<AvailableTafsirsModel>(assetData)
                fallbackModel.tafsirs.values.forEach { list ->
                    list.forEach { it.isChecked = it.key == savedTafsirKey }
                }
                callback(fallbackModel)
            } catch (e2: Exception) {
                callback(null)
            }
        }
    }

    @JvmStatic
    fun getModel(key: String): TafsirInfoModel? {
        val tafsirListForLangCodes = availableTafsirsModel?.tafsirs?.values ?: return null

        for (tafsirList in tafsirListForLangCodes) {
            val tafsir = tafsirList.firstOrNull { it.key == key }
            if (tafsir != null) return tafsir
        }

        return null
    }

    @JvmStatic
    fun getModels(): Map<String, List<TafsirInfoModel>>? {
        return availableTafsirsModel?.tafsirs
    }


    @JvmStatic
    fun getModels(lang: String?): List<TafsirInfoModel>? {
        return availableTafsirsModel?.tafsirs?.get(lang!!)
    }


    @JvmStatic
    fun setSavedTafsirKey(key: String) {
        availableTafsirsModel?.tafsirs?.values?.forEach { tafsirModels ->
            tafsirModels.forEach { tafsirModel ->
                tafsirModel.isChecked = tafsirModel.key == key
            }
        }
    }


    fun emptyModel(
        key: String = "",
        name: String = "",
        author: String = "",
        langCode: String = "",
        langName: String = "",
        slug: String = "",
    ): TafsirInfoModel {
        return TafsirInfoModel(
            key = key,
            name = name,
            author = author,
            langCode = langCode,
            langName = langName,
        )
    }
}