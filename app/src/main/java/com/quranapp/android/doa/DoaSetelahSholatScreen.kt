package com.quranapp.android.doa

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.quranapp.android.R
import com.quranapp.android.compose.theme.fontArabic

data class SholatStepItem(
    val nomor: Int,
    val judul: String,
    val targetHitungan: Int = 1,
    val teksArab: String,
    val teksLatin: String,
    val arti: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DoaSetelahSholatScreen(
    onBackClick: () -> Unit
) {
    val context = LocalContext.current

    val steps = remember {
        listOf(
            SholatStepItem(
                nomor = 1,
                judul = "Membaca Istighfar (3x)",
                targetHitungan = 3,
                teksArab = "أَسْتَغْفِرُ اللّٰهَ الْعَظِيْمَ (٣×)",
                teksLatin = "Astaghfirullaahal-'azhiim. (3x)",
                arti = "Aku memohon ampun kepada Allah Yang Maha Agung."
            ),
            SholatStepItem(
                nomor = 2,
                judul = "Pujian Keselamatan (Allahumma Antas-Salam)",
                targetHitungan = 1,
                teksArab = "اَللّٰهُمَّ أَنْتَ السَّلَامُ وَمِنْكَ السَّلَامُ تَبَارَكْتَ يَا ذَا الْجَلَالِ وَالْإِكْرَامِ",
                teksLatin = "Allaahumma antas-salaamu wa minkas-salaamu tabaarakta yaa dzal-jalaali wal-ikraam.",
                arti = "Ya Allah, Engkau adalah Dzat yang memberi keselamatan, dan dari-Mu keselamatan itu berasal. Maha Suci Engkau wahai Dzat yang memiliki keagungan dan kemuliaan."
            ),
            SholatStepItem(
                nomor = 3,
                judul = "Tahlil & Ketetapan Takdir",
                targetHitungan = 1,
                teksArab = "لَا إِلٰهَ إِلَّا اللّٰهُ وَحْدَهُ لَا شَرِيْكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيْرٌ. اَللّٰهُمَّ لَا مَانِعَ لِمَا أَعْطَيْتَ وَلَا مُعْطِيَ لِمَا مَنَعْتَ وَلَا يَنْفَعُ ذَا الْجَدِّ مِنْكَ الْجَدُّ",
                teksLatin = "Laa ilaaha illallaahu wahdahuu laa syariika lah, lahul-mulku wa lahul-hamdu wa huwa 'alaa kulli syai-in qadiir. Allaahumma laa maani'a limaa a'thaita wa laa mu'thiya limaa mana'ta wa laa yanfa'u dzal-jaddi minkal-jadd.",
                arti = "Tidak ada Tuhan selain Allah semata, tiada sekutu bagi-Nya. Milik-Nya segenap kerajaan dan puji-pujian, dan Dia Maha Kuasa atas segala sesuatu. Ya Allah, tidak ada yang dapat mencegah apa yang Engkau beri, dan tidak ada yang dapat memberi apa yang Engkau cegah, dan tiada berguna kemuliaan orang yang mulia dari siksa-Mu."
            ),
            SholatStepItem(
                nomor = 4,
                judul = "Membaca Ayat Kursi",
                targetHitungan = 1,
                teksArab = "اَللّٰهُ لَآ اِلٰهَ اِلَّا هُوَ الْحَيُّ الْقَيُّوْمُۚ لَا تَأْخُذُهٗ سِنَةٌ وَّلَا نَوْمٌۗ لَهٗ مَا فِى السَّمٰوٰتِ وَمَا فِى الْاَرْضِۗ مَنْ ذَا الَّذِيْ يَشْفَعُ عِنْدَهٗٓ اِلَّا بِاِذْنِهٖۗ يَعْلَمُ مَا بَيْنَ اَيْدِيْهِمْ وَمَا خَلْفَهُمْۚ وَلَا يُحِيْطُوْنَ بِشَيْءٍ مِّنْ عِلْمِهٖٓ اِلَّا بِمَا شَاۤءَۚ وَسِعَ كُرْسِيُّهُ السَّمٰوٰتِ وَالْاَرْضَۚ وَلَا يَـُٔوْدُهٗ حِفْظُهُمَاۚ وَهُوَ الْعَلِيُّ الْعَظِيْمُ",
                teksLatin = "Allâhu lâ ilâha illâ huwal-hayyul-qayyûm, lâ ta'khudzuhû sinatuw wa lâ na'ûm, lahû mâ fis-samâwâti wa mâ fil-ardh, man dzalladzî yasyfa'u 'indahû illâ bi'idznih, ya'lamu mâ baina aidîhim wa mâ khalfahum, wa lâ yuhîthûna bisyai'im min 'ilmihî illâ bimâ syâ', wasi'a kursiyyuhus-samâwâti wal-ardh, wa lâ ya'ûduhû hifzhuhumâ, wa huwal-'aliyyul-'azhîm.",
                arti = "Allah, tidak ada tuhan selain Dia. Yang Mahahidup, Yang terus-menerus mengurus (makhluk-Nya), tidak mengantuk dan tidak tidur. Milik-Nya apa yang ada di langit dan apa yang ada di bumi. Tidak ada yang dapat memberi syafaat di sisi-Nya tanpa izin-Nya. Dia mengetahui apa yang di hadapan mereka dan apa yang di belakang mereka, dan mereka tidak mengetahui sesuatu apa pun tentang ilmu-Nya melainkan apa yang Dia kehendaki. Kursi-Nya meliputi langit dan bumi. Dan Dia tidak merasa berat memelihara keduanya, dan Dia Mahatinggi, Mahabesar."
            ),
            SholatStepItem(
                nomor = 5,
                judul = "Tasbih, Tahmid, & Takbir (33x)",
                targetHitungan = 33,
                teksArab = "سُبْحَانَ اللّٰهِ (٣٣×) ، اَلْحَمْدُ لِلّٰهِ (٣٣×) ، اَللّٰهُ اَكْبَرُ (٣٣×)",
                teksLatin = "Subhaanallaah (33x), Alhamdulillaah (33x), Allaahu Akbar (33x).",
                arti = "Maha Suci Allah (33x), Segala puji bagi Allah (33x), Allah Maha Besar (33x)."
            ),
            SholatStepItem(
                nomor = 6,
                judul = "Doa Lengkap Sesudah Sholat Fardhu",
                targetHitungan = 1,
                teksArab = "بِسْمِ اللَّهِ الرَّحْمَنِ الرَّحِيمِ\n\nاَلْحَمْدُ لِلَّهِ رَبِّ الْعَالَمِيْنَ. حَمْدًا شَاكِرِيْنَ، حَمْدًا نَاعِمِيْنَ، حَمْدًا يُوَافِيْ نِعَمَهُ وَيُكَافِئُ مَزِيْدَهُ.\n\nيَا رَبَّنَا لَكَ الْحَمْدُ كَمَا يَنْبَغِيْ لِجَلَالِ وَجْهِكَ وَعَظِيْمِ سُلْطَانِكَ.\n\nاَللَّهُمَّ صَلِّ وَسَلِّمْ عَلَى سَيِّدِنَا مُحَمَّدٍ وَعَلَى آلِ سَيِّدِنَا مُحَمَّدٍ.\n\nاَللَّهُمَّ إِنَّا نَسْأَلُكَ سَلَامَةً فِى الدِّيْنِ، وَعَافِيَةً فِى الْجَسَدِ، وَزِيَادَةً فِى الْعِلْمِ، وَبَرَكَةً فِى الرِّزْقِ، وَتَوْبَةً قَبْلَ الْمَوْتِ، وَرَحْمَةً عِنْدَ الْمَوْتِ، وَمَغْفِرَةً بَعْدَ الْمَوْتِ.\n\nاَللَّهُمَّ هَوِّنْ عَلَيْنَا فِيْ سَكَرَاتِ الْمَوْتِ، وَالنَّجَاةَ مِنَ النَّارِ، وَالْعَفْوَ عِنْدَ الْحِسَابِ.\n\nرَبَّنَا ظَلَمْنَا أَنْفُسَنَا وَإِنْ لَمْ تَغْفِرْ لَنَا وَتَرْحَمْنَا لَنَكُوْنَنَّ مِنَ الْخَاسِرِيْنَ.\n\nرَبَّنَا لَا تُزِغْ قُلُوْبَنَا بَعْدَ إِذْ هَدَيْتَنَا وَهَبْ لَنَا مِنْ لَدُنْكَ رَحْمَةً إِنَّكَ أَنْتَ الْوَهَّابُ.\n\nرَبَّنَا هَبْ لَنَا مِنْ أَزْوَاجِنَا وَذُرِّيَّاتِنَا قُرَّةَ أَعْيُنٍ وَاجْعَلْنَا لِلْمُتَّقِيْنَ إِمَامًا.\n\nرَبَّنَا آتِنَا فِي الدُّنْيَا حَسَنَةً وَفِي الْآخِرَةِ حَسَنَةً وَقِنَا عَذَابَ النَّارِ.\n\nوَصَلَّى اللَّهُ عَلَى سَيِّدِنَا مُحَمَّدٍ وَعَلَى آلِهِ وَأَصْحَابِهِ وَسَلَّمَ.\n\nسُبْحَانَ رَبِّكَ رَبِّ الْعِزَّةِ عَمَّا يَصِفُوْنَ، وَسَلَامٌ عَلَى الْمُرْسَلِيْنَ، وَالْحَمْدُ لِلَّهِ رَبِّ الْعَالَمِيْنَ.",
                teksLatin = "Bismillaahir-rahmaanir-rahiim.\nAl-hamdu lillaahi rabbil-'aalamiin. Hamdasy-syaakiriin, hamdan-naa'imiin, hamday-yuwaafii ni'amahuu wa yukaafi-u maziidah.\nYaa rabbanaa lakal-hamdu kamaa yambaghii lijalaali wajhika wa 'azhiimi sulthaanik.\nAllaahumma shalli wa sallim 'alaa sayyidinaa Muhammadin wa 'alaa aali sayyidinaa Muhammad.\nAllaahumma innaa nas-aluka salaamatan fid-diin, wa 'aafiyatan fil-jasad, wa ziyaadatan fil-'ilm, wa barakatan fir-rizq, wa taubatan qablal-maut, wa rahmatan 'indal-maut, wa maghfiratam ba'dal-maut.\nAllaahumma hawwin 'alainaa fii sakaraatil-maut, wan-najaata minan-naar, wal-'afwa 'indal-hisaab.\nRabbanaa zhalamnaa anfusanaa wa illam taghfir lanaa wa tarhamnaa lanakuunanna minal-khaasiriin.\nRabbanaa laa tuzigh quluubanaa ba'da idz hadaitanaa wa hab lanaa mil-ladunka rahmah, innaka antal-wahhaab.\nRabbanaa hab lanaa min azwaajinaa wa dzurriyyaatinaa qurrata a'yun, waj'alnaa lil-muttaqiina imaamaa.\nRabbanaa aatinaa fid-dunyaa hasanah, wa fil-aakhirati hasanah, wa qinaa 'adzaaban-naar.\nWa shallallaahu 'alaa sayyidinaa Muhammadin wa 'alaa aalihii wa ash-haabihii wa sallam.\nSubhaana rabbika rabbil-'izzati 'ammaa yashifuun, wa salaamun 'alal-mursaliin, wal-hamdu lillaahi rabbil-'aalamiin.",
                arti = "Dengan menyebut nama Allah Yang Maha Pengasih lagi Maha Penyayang. Segala puji bagi Allah Tuhan semesta alam, pujian orang-orang yang bersyukur, pujian yang memadai nikmat-Nya dan menyamai tambahannya. Wahai Tuhan kami, bagi-Mu segala puji sebagaimana layaknya bagi keagungan Dzat-Mu dan kebesaran kekuasaan-Mu. Ya Allah limpahkanlah rahmat dan keselamatan kepada junjungan kami Nabi Muhammad beserta keluarga dan sahabatnya. Ya Allah kami memohon kepada-Mu keselamatan dalam agama, kesehatan dalam tubuh, bertambahnya ilmu, keberkahan dalam rezeki, taubat sebelum mati, rahmat ketika mati, dan ampunan setelah mati. Ya Allah ringankanlah kami dalam menghadapi sakaratul maut, selamatkanlah dari api neraka, dan berilah ampunan pada saat hisab. Ya Tuhan kami, kami telah menzalimi diri kami sendiri, jika Engkau tidak mengampuni kami dan merahmati kami, tentulah kami termasuk orang-orang yang merugi. Ya Tuhan kami berilah kami kebaikan di dunia dan kebaikan di akhirat serta lindungilah kami dari siksa neraka. Maha Suci Tuhanmu Tuhan Pemilik Kemuliaan dari apa yang mereka sifatkan, dan keselamatan semoga tercurah atas para rasul, dan segala puji bagi Allah Tuhan semesta alam."
            )
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Doa Setelah Sholat",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            painter = painterResource(R.drawable.dr_icon_arrow_left),
                            contentDescription = "Kembali",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                },
                actions = {
                    IconButton(onClick = {
                        val allText = buildString {
                            appendLine("=== RANGKAIAN DOA & DZIKIR SETELAH SHOLAT ===")
                            steps.forEach { step ->
                                appendLine("\n${step.nomor}. ${step.judul}")
                                appendLine(step.teksArab)
                                appendLine(step.teksLatin)
                                appendLine("Artinya: ${step.arti}")
                            }
                        }
                        val shareIntent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_SUBJECT, "Doa & Dzikir Setelah Sholat")
                            putExtra(Intent.EXTRA_TEXT, allText)
                        }
                        context.startActivity(Intent.createChooser(shareIntent, "Bagikan Doa"))
                    }) {
                        Icon(
                            painter = painterResource(R.drawable.dr_icon_share),
                            contentDescription = "Bagikan Seluruh Doa",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(4.dp))
                // Info Card Pengantar Sholat
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f))
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.dr_icon_read_quran),
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = "Rangkaian wirid, tasbih, dan doa ma'tsur yang disunnahkan dibaca sesudah selesai sholat fardhu.",
                            fontSize = 12.5.sp,
                            lineHeight = 17.sp,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
            }

            items(steps, key = { it.nomor }) { step ->
                DoaSetelahSholatCard(step = step)
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
private fun DoaSetelahSholatCard(step: SholatStepItem) {
    val context = LocalContext.current
    var hitungan by remember { mutableIntStateOf(0) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Header Baris: Badge Nomor & Judul
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .background(MaterialTheme.colorScheme.primaryContainer, RoundedCornerShape(10.dp))
                            .border(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f), RoundedCornerShape(10.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${step.nomor}",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = step.judul,
                        fontSize = 14.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                // Tombol Salin
                IconButton(
                    onClick = {
                        val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                        val clip = ClipData.newPlainText(
                            step.judul,
                            "${step.judul}\n\n${step.teksArab}\n\n${step.teksLatin}\n\nArtinya:\n${step.arti}"
                        )
                        cm.setPrimaryClip(clip)
                        Toast.makeText(context, "Doa disalin ke clipboard", Toast.LENGTH_SHORT).show()
                    },
                    modifier = Modifier.size(32.dp)
                ) {
                    Icon(
                        painter = painterResource(R.drawable.icon_copy),
                        contentDescription = "Salin",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(17.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Teks Arab
            Text(
                text = step.teksArab,
                fontFamily = fontArabic,
                fontSize = 23.sp,
                lineHeight = 42.sp,
                textAlign = TextAlign.Right,
                fontWeight = FontWeight.Normal,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Teks Latin
            Text(
                text = step.teksLatin,
                fontSize = 13.sp,
                lineHeight = 18.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Terjemahan Arti
            Text(
                text = step.arti,
                fontSize = 13.sp,
                lineHeight = 19.sp,
                color = MaterialTheme.colorScheme.onSurface
            )

            // Counter Tasbih jika target hitungan > 1
            if (step.targetHitungan > 1) {
                Spacer(modifier = Modifier.height(14.dp))
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            if (hitungan < step.targetHitungan) hitungan++
                            else hitungan = 0
                        },
                    shape = RoundedCornerShape(12.dp),
                    color = if (hitungan >= step.targetHitungan) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainerLow,
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        if (hitungan >= step.targetHitungan) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = if (hitungan >= step.targetHitungan) "Selesai dibaca ${step.targetHitungan}x ✓" else "Ketuk untuk menghitung zikir",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = if (hitungan >= step.targetHitungan) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "$hitungan / ${step.targetHitungan}",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = if (hitungan >= step.targetHitungan) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary
                        )
                    }
                }
            }
        }
    }
}
