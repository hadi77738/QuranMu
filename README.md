<div align="center">

# 🕌 QuranMu

**Aplikasi Al-Qur'an & Pendamping Ibadah Harian Terpadu untuk Android**

[![Platform](https://img.shields.io/badge/Platform-Android%20(API%2024%2B)-0B5D47?style=flat-square&logo=android&logoColor=white)](https://github.com/hadi77738/QuranMu/releases)
[![Tech](https://img.shields.io/badge/Built%20With-Kotlin%20%26%20Jetpack%20Compose-1B5E20?style=flat-square&logo=kotlin&logoColor=white)](https://developer.android.com/compose)
[![Release](https://img.shields.io/github/v/release/hadi77738/QuranMu?color=D69E3D&style=flat-square)](https://github.com/hadi77738/QuranMu/releases/latest)
[![License](https://img.shields.io/badge/License-GPLv3-095A46?style=flat-square)](LICENSE)

*Bebas iklan • Fokus privasi • Offline-first • Tema Modern Light & Dark Mode*

</div>

---

## ✨ Fitur Utama

### 📖 Al-Qur'an Lengkap & Multi-Skrip
- **Mushaf & Mode Baca Fleksibel:** Dukungan skrip Utsmani (KFQPC / Madinah) & IndoPak, tampilan per-ayat maupun mushaf, serta pengaturan ukuran font yang presisi.
- **Terjemahan & Tafsir:** Terjemahan multi-bahasa (termasuk Kemenag RI), tafsir lengkap, dan tampilan **Kata per Kata (WBW)** yang dapat diperbarui secara berkala.
- **Pencarian Cepat & Indeks Lengkap:** Pencarian ayat, daftar Surah, Juz, Ayat Sajdah, Kisah Para Nabi, Topik Al-Qur'an, dan Doa-doa Al-Qur'an.
- **Riwayat Baca & Penanda (Bookmark):** Lanjutkan bacaan terakhir langsung dari Beranda, lengkap dengan fitur ekspor/impor data lokal.

### 🎧 Audio Murottal Interaktif
- Pemutar audio berbasis **Media3 ExoPlayer** untuk murottal per-ayat maupun per-surah dari berbagai Qari ternama.
- Mini player persisten di bagian bawah layar dengan kontrol putar, jeda, dan navigasi ayat.

### 🕌 Jadwal Sholat, Adzan & Kompas Kiblat
- **Hisab Otomatis Berbasis GPS:** Jadwal sholat 5 waktu (Subuh, Dzuhur, Ashar, Maghrib, Isya) dengan hitung mundur (*countdown*) real-time dan tanggal Hijriyah.
- **Notifikasi Suara Adzan:** Penjadwalan alarm sholat otomatis hingga 7 hari ke depan dengan pilihan suara **Azan Makkah** dan **Azan Madinah** (termasuk pratinjau audio & uji coba notifikasi).
- **Kompas Arah Kiblat:** Kompas real-time berbasis sensor magnetometer dengan perhitungan jarak ke Ka'bah, getaran haptic saat selaras, serta indikator ketersediaan & kalibrasi sensor.

### 🤲 Doa Harian, Tahlil & Widget Layar Utama
- **Susunan Tahlil & Doa Arwah:** Tersedia mode *Langkah Demi Langkah* (dengan penghitung dzikir & haptic feedback) dan mode *Daftar Lengkap*.
- **Doa Harian & Doa Setelah Sholat:** Koleksi doa lengkap dengan teks Arab (`fontArabic`), transliterasi Latin, terjemahan Indonesia, pencarian, dan filter kategori.
- **Widget Layar Utama (Homescreen Widgets):**
  - **Widget Jadwal Sholat (Jetpack Glance):** Otomatis mengikuti tema warna aplikasi dan sinkron saat pergantian waktu sholat, tanggal, atau lokasi.
  - **Widget Ayat Hari Ini:** Rotasi otomatis setiap 8 jam yang sinkron dengan kartu Ayat Hari Ini di Beranda.

### 🎨 Desain Editorial Islami & Multi-Tema
- Dibangun dengan **Jetpack Compose + Material 3** dan sistem warna semantik (`ExtendedColors`).
- Mendukung **Light Mode**, **Dark Mode**, dan beragam pilihan palet warna tema yang konsisten di seluruh layar.

---

## 🛠️ Teknologi & Arsitektur

| Komponen | Teknologi |
| :--- | :--- |
| **Bahasa** | Kotlin (JVM 17) |
| **UI Framework** | Jetpack Compose + Material 3 |
| **Widget Homescreen** | Jetpack Glance (`androidx.glance`) |
| **Audio Engine** | AndroidX Media3 ExoPlayer |
| **Database Lokal** | Room & SQLite |
| **Networking** | Retrofit + Kotlinx Serialization |
| **Minimum SDK** | Android 7.0 (API 24) — Target API 36 |

---

## 📦 Instalasi & Build Lokal

### Unduh APK Siap Pakai
Unduh file APK rilis terbaru langsung dari halaman **[GitHub Releases](https://github.com/hadi77738/QuranMu/releases/latest)**.

### Build dari Source Code
```bash
git clone https://github.com/hadi77738/QuranMu.git
cd QuranMu
./gradlew :app:assembleRelease
```
File APK hasil build akan tersimpan di `app/build/outputs/apk/release/app-release.apk`.

---

## 📜 Riwayat Versi & Arsip
- **v2.0.0+ (Branch `main`):** Rombak total ke **Native Android (Kotlin & Jetpack Compose)** untuk performa lebih cepat, audio Media3, widget Glance, dan manajemen mushaf/terjemahan yang lebih lengkap.
- **v1.x (Branch [`archive/flutter-v1`](https://github.com/hadi77738/QuranMu/tree/archive/flutter-v1)):** Versi awal QuranMu berbasis Flutter (diarsipkan sebagai referensi).

---

## 🙏 Kredit & Sumber Data
- **Mushaf & Terjemahan:** Kementerian Agama Republik Indonesia (Kemenag RI) & King Fahd Glorious Quran Printing Complex (KFQPC).
- **Audio Murottal & Inventaris Data Terbuka:** EveryAyah, Quran.com API, dan sumber inventaris terbuka komunitas Al-Qur'an.
- Sebagian fondasi engine pembacaan Al-Qur'an diadaptasi dari proyek sumber terbuka berlisensi GPLv3 ([AlfaazPlus/QuranApp](https://github.com/AlfaazPlus/QuranApp)) dan dikembangkan lebih lanjut menjadi **QuranMu**.
