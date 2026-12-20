package com.quranapp.android.api

import com.quranapp.android.api.models.tafsir.ChapterInfoApiResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface QuranApi {
    @GET("chapters/{chapter}/info")
    suspend fun getChapterInfo(
        @Path("chapter") chapterNo: Int,
        @Query("language") language: String,
        @Query("id") id: Int?,
    ): ChapterInfoApiResponse
}

typealias AlfaazPlusApi = QuranApi
