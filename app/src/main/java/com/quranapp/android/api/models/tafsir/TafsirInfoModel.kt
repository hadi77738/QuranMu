package com.quranapp.android.api.models.tafsir

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TafsirInfoModel(
    val key: String = "",
    val name: String = "",
    val author: String = "",
    @SerialName("lang_code")
    val lang_code_snake: String? = null,
    val langCode: String = lang_code_snake ?: "id",
    @SerialName("lang_name")
    val lang_name_snake: String? = null,
    val langName: String = lang_name_snake ?: "Bahasa Indonesia",
    val slug: String? = null
) {
    var isChecked = false
    var isDownloaded = false


    override fun equals(other: Any?): Boolean {
        if (other !is TafsirInfoModel) {
            return false
        }
        return other.key == key
    }

    override fun hashCode(): Int {
        return key.hashCode()
    }
}