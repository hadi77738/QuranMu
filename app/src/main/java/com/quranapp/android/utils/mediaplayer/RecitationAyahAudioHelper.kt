package com.quranapp.android.utils.mediaplayer

/**
 * Helper to resolve high-speed, direct per-ayat audio URLs (inspired by QuranMu & EveryAyah CDN).
 * Using direct per-ayat URLs prevents loading massive multi-megabyte files, eliminates
 * timing-desync issues, and ensures zero lag playback.
 */
object RecitationAyahAudioHelper {

    fun getAyahAudioUrl(reciterId: String?, chapterNo: Int, verseNo: Int): String {
        val c = String.format("%03d", chapterNo)
        val v = String.format("%03d", verseNo)
        val filename = "$c$v.mp3"

        return when (reciterId?.lowercase()) {
            "al_afasy", "alafasy", "mishari", "misyari" -> {
                // High-speed Indonesian CDN from EQuran.id (as used in QuranMu)
                "https://cdn.equran.id/audio-partial/Misyari-Rasyid-Al-Afasi/$filename"
            }
            "as_sudais", "sudais" -> {
                "https://everyayah.com/data/Abdurrahmaan_As-Sudais_192kbps/$filename"
            }
            "abdul_basit", "abdulbaset" -> {
                "https://everyayah.com/data/Abdul_Basit_Mujawwad_128kbps/$filename"
            }
            "al_shatri", "shatri" -> {
                "https://everyayah.com/data/Abu_Bakr_Ash-Shaatree_128kbps/$filename"
            }
            "al_ajmi", "ajmi" -> {
                "https://everyayah.com/data/Ahmed_ibn_Ali_al-Ajamy_128kbps_ketaballah.net/$filename"
            }
            "al_hudhaify", "hudhaify" -> {
                "https://everyayah.com/data/Hudhaify_128kbps/$filename"
            }
            "fares_abbad" -> {
                "https://everyayah.com/data/Fares_Abbad_64kbps/$filename"
            }
            "ar_rifai", "rifai" -> {
                "https://everyayah.com/data/Hani_Rifai_192kbps/$filename"
            }
            "al_tunaiji", "tunaiji" -> {
                "https://everyayah.com/data/khalefa_al_tunaiji_64kbps/$filename"
            }
            "al_qatami", "qatami" -> {
                "https://everyayah.com/data/Nasser_Alqatami_128kbps/$filename"
            }
            "husary", "al_husary" -> {
                "https://everyayah.com/data/Husary_128kbps/$filename"
            }
            "minshawi", "al_minshawi" -> {
                "https://everyayah.com/data/Minshawy_Mujawwad_192kbps/$filename"
            }
            else -> {
                // Default high-speed CDN fallback
                "https://cdn.equran.id/audio-partial/Misyari-Rasyid-Al-Afasi/$filename"
            }
        }
    }
}
