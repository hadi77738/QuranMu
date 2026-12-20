package com.quranapp.android.compose.screens

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.quranapp.android.BuildConfig
import com.quranapp.android.R
import com.quranapp.android.compose.components.common.AppBar
import com.quranapp.android.compose.components.common.ListItem
import com.quranapp.android.compose.components.dialogs.AlertDialog
import com.quranapp.android.compose.components.dialogs.AlertDialogAction
import com.quranapp.android.utils.extensions.copyToClipboard
import com.quranapp.android.utils.univ.MessageUtils

@Composable
fun AboutScreen() {
    val context = LocalContext.current
    var dialogTitle by remember { mutableStateOf<String?>(null) }
    var dialogMessage by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = { AppBar(stringResource(R.string.strTitleAboutUs)) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = colorScheme.primaryContainer.copy(alpha = 0.5f)
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        painter = painterResource(R.drawable.dr_logo),
                        contentDescription = null,
                        modifier = Modifier.size(56.dp),
                        tint = Color.Unspecified
                    )
                    Text(
                        text = "QuranMu",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = colorScheme.primary,
                        modifier = Modifier.padding(top = 10.dp)
                    )
                    Text(
                        text = "Al-Qur'an & Ibadah Harian Terpadu",
                        style = MaterialTheme.typography.bodyMedium,
                        color = colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }

            VersionCard()

            // Tentang QuranMu
            ListItem(
                titleStr = "Tentang QuranMu",
                subtitleStr = "Informasi visi dan fitur aplikasi",
                leading = {
                    Icon(
                        painter = painterResource(R.drawable.dr_icon_info),
                        contentDescription = null,
                        modifier = Modifier.size(24.dp),
                        tint = colorScheme.primary
                    )
                },
                trailing = {
                    Icon(
                        painter = painterResource(R.drawable.dr_icon_chevron_right),
                        contentDescription = null,
                        modifier = Modifier.size(24.dp)
                    )
                }
            ) {
                dialogTitle = "Tentang QuranMu"
                dialogMessage = "QuranMu adalah aplikasi Al-Qur'an modern dan ringan yang dirancang untuk memudahkan ibadah harian umat Muslim.\n\nFitur Unggulan:\n• Teks Al-Qur'an Lengkap dengan Multi Skrip & Font Indah\n• Terjemahan & Tafsir Lengkap Kemenag RI\n• Audio Murottal Per-Ayat & Per-Surah dari Qari Ternama\n• Jadwal Sholat 5 Waktu & Countdown Akurat Sesuai Lokasi\n• Notifikasi Suara Azan (Makkah & Madinah)\n• Kompas Arah Kiblat Berpresisi Tinggi\n• Kumpulan Doa Harian Terlengkap\n• Widget Layar Utama Interaktif"
            }

            // Sumber Data & Kredit
            ListItem(
                titleStr = "Sumber Data & Kredit",
                subtitleStr = "Kemenag RI, EQuran.id, EveryAyah",
                leading = {
                    Icon(
                        painter = painterResource(R.drawable.dr_icon_quran_script),
                        contentDescription = null,
                        modifier = Modifier.size(24.dp),
                        tint = colorScheme.primary
                    )
                },
                trailing = {
                    Icon(
                        painter = painterResource(R.drawable.dr_icon_chevron_right),
                        contentDescription = null,
                        modifier = Modifier.size(24.dp)
                    )
                }
            ) {
                dialogTitle = "Sumber Data & Kredit"
                dialogMessage = "Aplikasi QuranMu menggunakan data terpercaya dan terbuka:\n\n1. Mushaf & Terjemahan: Kementerian Agama Republik Indonesia (Kemenag RI) & King Fahd Glorious Quran Printing Complex (KFQPC).\n2. Tafsir: Tafsir Kemenag RI disediakan melalui API terbuka EQuran.id.\n3. Audio Murottal: EveryAyah Project & EQuran Audio CDN.\n4. Algoritma Sholat: Hisab astronomis posisi matahari dengan sudut standar Kemenag RI (+2 menit ikhtiyat)."
            }

            // Kebijakan Privasi
            ListItem(
                title = R.string.strTitlePrivacyPolicy,
                subtitleStr = "Keamanan & privasi pengguna tanpa pelacakan",
                leading = {
                    Icon(
                        painter = painterResource(R.drawable.dr_icon_privacy_policy),
                        contentDescription = null,
                        modifier = Modifier.size(24.dp),
                        tint = colorScheme.primary
                    )
                },
                trailing = {
                    Icon(
                        painter = painterResource(R.drawable.dr_icon_chevron_right),
                        contentDescription = null,
                        modifier = Modifier.size(24.dp)
                    )
                }
            ) {
                dialogTitle = "Kebijakan Privasi"
                dialogMessage = "Aplikasi QuranMu sangat menghormati privasi Anda:\n\n• Tidak ada pengumpulan data pribadi atau akun pengguna.\n• Data riwayat baca, penanda (bookmark), dan catatan disimpan 100% secara lokal di perangkat Anda.\n• Izin lokasi hanya digunakan di perangkat untuk menghitung jadwal sholat dan kompas arah kiblat tanpa dikirim ke server mana pun.\n• Bebas pelacak iklan pihak ketiga."
            }


            // Bagikan Aplikasi
            ListItem(
                title = R.string.strTitleShareApp,
                subtitleStr = "Sebarkan kebaikan kepada keluarga dan kerabat",
                leading = {
                    Icon(
                        painter = painterResource(R.drawable.dr_icon_share),
                        contentDescription = null,
                        modifier = Modifier.size(24.dp),
                        tint = colorScheme.primary
                    )
                },
                trailing = {
                    Icon(
                        painter = painterResource(R.drawable.dr_icon_chevron_right),
                        contentDescription = null,
                        modifier = Modifier.size(24.dp)
                    )
                }
            ) {
                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(
                        Intent.EXTRA_TEXT,
                        context.getString(R.string.strMsgShareApp)
                    )
                }
                context.startActivity(Intent.createChooser(shareIntent, "Bagikan QuranMu"))
            }
        }
    }

    if (dialogTitle != null && dialogMessage != null) {
        AlertDialog(
            isOpen = true,
            onClose = {
                dialogTitle = null
                dialogMessage = null
            },
            title = dialogTitle!!,
            actions = listOf(
                AlertDialogAction(
                    text = stringResource(R.string.strLabelClose),
                    onClick = {
                        dialogTitle = null
                        dialogMessage = null
                    }
                )
            )
        ) {
            Text(
                text = dialogMessage!!,
                style = MaterialTheme.typography.bodyMedium,
                lineHeight = MaterialTheme.typography.bodyMedium.lineHeight * 1.3f
            )
        }
    }
}

@Composable
private fun VersionCard() {
    val context = LocalContext.current

    ListItem(
        title = R.string.strTitleAppVersion,
        subtitleStr = BuildConfig.VERSION_NAME,
        leading = {
            Icon(
                painter = painterResource(R.drawable.dr_logo),
                contentDescription = null,
                modifier = Modifier.size(24.dp),
                tint = Color.Unspecified
            )
        },
        trailing = {
            Icon(
                painter = painterResource(R.drawable.icon_copy),
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )
        }
    ) {
        context.copyToClipboard(BuildConfig.VERSION_NAME)
        MessageUtils.showClipboardMessage(
            context,
            "Versi disalin ke papan klip",
        )
    }
}