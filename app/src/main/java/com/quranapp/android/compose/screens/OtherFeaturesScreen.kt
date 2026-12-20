package com.quranapp.android.compose.screens

import android.content.Context
import android.content.Intent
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.quranapp.android.R
import com.quranapp.android.activities.ActivityDoa
import com.quranapp.android.activities.ActivityDoaSetelahSholat
import com.quranapp.android.activities.ActivitySajdahVerses
import com.quranapp.android.activities.ActivityTahlil
import com.quranapp.android.activities.reference.ActivityExclusiveVerses
import com.quranapp.android.activities.reference.ActivityProphets
import com.quranapp.android.activities.reference.ActivityQuranScience
import com.quranapp.android.activities.reference.ActivityQuranicTopics
import com.quranapp.android.compose.screens.quranictopics.QuranicTopicsStart
import com.quranapp.android.compose.screens.reference.ExclusiveVersesScreenKind

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OtherFeaturesScreen(
    onBackClick: () -> Unit
) {
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Lain-lain",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                        Text(
                            text = "Doa, Dzikir & Koleksi Al-Qur'an",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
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
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // SEKSI 1: DOA & IBADAH
            item {
                Text(
                    text = "Doa & Dzikir",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(vertical = 4.dp)
                    ) {
                        FeatureRowItem(
                            title = "Doa Harian & Dzikir",
                            subtitle = "Kumpulan doa aktivitas sehari-hari bersumber shahih",
                            iconRes = R.drawable.dr_icon_rabbana,
                            iconBg = Color(0xFFE2F3ED),
                            iconTint = Color(0xFF095A46),
                            onClick = {
                                context.startActivity(Intent(context, ActivityDoa::class.java))
                            }
                        )

                        androidx.compose.material3.HorizontalDivider(
                            modifier = Modifier.padding(horizontal = 16.dp),
                            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)
                        )

                        FeatureRowItem(
                            title = "Doa Setelah Sholat",
                            subtitle = "Wirid, tasbih, dan doa ma'tsur sesudah sholat fardhu",
                            iconRes = R.drawable.dr_icon_read_quran,
                            iconBg = Color(0xFFFFF3D6),
                            iconTint = Color(0xFFB57C1E),
                            onClick = {
                                context.startActivity(Intent(context, ActivityDoaSetelahSholat::class.java))
                            }
                        )

                        androidx.compose.material3.HorizontalDivider(
                            modifier = Modifier.padding(horizontal = 16.dp),
                            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)
                        )

                        FeatureRowItem(
                            title = "Susunan Tahlil & Doa Arwah",
                            subtitle = "Rangkaian 17 bacaan tahlil lengkap dengan tasbih digital",
                            iconRes = R.drawable.ic_bookmark,
                            iconBg = Color(0xFFE1EFFB),
                            iconTint = Color(0xFF2E6B9E),
                            onClick = {
                                context.startActivity(Intent(context, ActivityTahlil::class.java))
                            }
                        )
                    }
                }
            }

            // SEKSI 2: KOLEKSI AYAT & REFERENSI QURANI (8 Fitur)
            item {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Khazanah & Koleksi Ayat Al-Qur'an",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(vertical = 4.dp)
                    ) {
                        FeatureRowItem(
                            title = "Doa Pilihan (Rabbana)",
                            subtitle = "Kumpulan doa para Nabi & orang shaleh dalam Al-Qur'an",
                            iconRes = R.drawable.dr_icon_rabbana,
                            iconBg = Color(0xFFE2F3ED),
                            iconTint = Color(0xFF095A46),
                            onClick = {
                                context.startActivity(
                                    ActivityExclusiveVerses.intent(
                                        context,
                                        ExclusiveVersesScreenKind.Dua
                                    )
                                )
                            }
                        )

                        androidx.compose.material3.HorizontalDivider(
                            modifier = Modifier.padding(horizontal = 16.dp),
                            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)
                        )

                        FeatureRowItem(
                            title = "Ayat Solusi Kehidupan",
                            subtitle = "Penyejuk hati dan bimbingan saat menghadapi ujian",
                            iconRes = R.drawable.dr_icon_read_quran,
                            iconBg = Color(0xFFFFF3D6),
                            iconTint = Color(0xFFB57C1E),
                            onClick = {
                                context.startActivity(
                                    ActivityExclusiveVerses.intent(
                                        context,
                                        ExclusiveVersesScreenKind.Solution
                                    )
                                )
                            }
                        )

                        androidx.compose.material3.HorizontalDivider(
                            modifier = Modifier.padding(horizontal = 16.dp),
                            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)
                        )

                        FeatureRowItem(
                            title = "Adab & Akhlak Islami",
                            subtitle = "Tuntunan adab sehari-hari berlandaskan ayat suci",
                            iconRes = R.drawable.icon_veiled_muslim,
                            iconBg = Color(0xFFFCE4EC),
                            iconTint = Color(0xFF9E3A5A),
                            tintIcon = false,
                            onClick = {
                                context.startActivity(
                                    ActivityExclusiveVerses.intent(
                                        context,
                                        ExclusiveVersesScreenKind.Etiquette
                                    )
                                )
                            }
                        )

                        androidx.compose.material3.HorizontalDivider(
                            modifier = Modifier.padding(horizontal = 16.dp),
                            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)
                        )

                        FeatureRowItem(
                            title = "Peringatan Dosa Besar (Kaba'ir)",
                            subtitle = "Ayat-ayat peringatan larangan besar dalam agama",
                            iconRes = R.drawable.icon_major_sins,
                            iconBg = Color(0xFFFFEBEE),
                            iconTint = Color(0xFFC62828),
                            tintIcon = false,
                            onClick = {
                                context.startActivity(
                                    ActivityExclusiveVerses.intent(
                                        context,
                                        ExclusiveVersesScreenKind.MajorSins
                                    )
                                )
                            }
                        )

                        androidx.compose.material3.HorizontalDivider(
                            modifier = Modifier.padding(horizontal = 16.dp),
                            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)
                        )

                        FeatureRowItem(
                            title = "Kisah 25 Nabi & Rasul",
                            subtitle = "Kisah teladan dan perjuangan para utusan Allah",
                            iconRes = R.drawable.prophets,
                            iconBg = Color(0xFFE8F5E9),
                            iconTint = Color(0xFF2E7D32),
                            tintIcon = false,
                            onClick = {
                                context.startActivity(Intent(context, ActivityProphets::class.java))
                            }
                        )

                        androidx.compose.material3.HorizontalDivider(
                            modifier = Modifier.padding(horizontal = 16.dp),
                            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)
                        )

                        FeatureRowItem(
                            title = "Sains dalam Al-Qur'an",
                            subtitle = "Kebenaran ilmiah dan fenomena alam dalam ayat-ayat Al-Qur'an",
                            iconRes = R.drawable.ic_science_general,
                            iconBg = Color(0xFFE0F7FA),
                            iconTint = Color(0xFF00838F),
                            onClick = {
                                context.startActivity(Intent(context, ActivityQuranScience::class.java))
                            }
                        )

                        androidx.compose.material3.HorizontalDivider(
                            modifier = Modifier.padding(horizontal = 16.dp),
                            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)
                        )

                        FeatureRowItem(
                            title = "Indeks Topik Al-Qur'an",
                            subtitle = "Pencarian ayat tematik berdasarkan topik dan tema kehidupan",
                            iconRes = R.drawable.dr_icon_search,
                            iconBg = Color(0xFFEDE7F6),
                            iconTint = Color(0xFF4527A0),
                            onClick = {
                                context.startActivity(
                                    Intent(context, ActivityQuranicTopics::class.java).apply {
                                        putExtra(ActivityQuranicTopics.KEY_SCREEN_TYPE, QuranicTopicsStart.Ontology.name)
                                    }
                                )
                            }
                        )

                        androidx.compose.material3.HorizontalDivider(
                            modifier = Modifier.padding(horizontal = 16.dp),
                            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)
                        )

                        FeatureRowItem(
                            title = "Ayat Sajdah (Sujud Tilawah)",
                            subtitle = "Daftar 15 ayat yang disunnahkan sujud tilawah dan bacaan doanya",
                            iconRes = R.drawable.dr_icon_read_quran,
                            iconBg = Color(0xFFFFF8E1),
                            iconTint = Color(0xFFF57F17),
                            onClick = {
                                context.startActivity(
                                    Intent(context, ActivitySajdahVerses::class.java)
                                )
                            }
                        )
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
private fun FeatureRowItem(
    title: String,
    subtitle: String,
    iconRes: Int,
    iconBg: Color,
    iconTint: Color,
    tintIcon: Boolean = true,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(iconTint.copy(alpha = 0.14f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(iconRes),
                contentDescription = title,
                tint = if (tintIcon) iconTint else Color.Unspecified,
                modifier = Modifier.size(24.dp)
            )
        }

        Spacer(modifier = Modifier.width(14.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
            )
        }

        Icon(
            painter = painterResource(R.drawable.dr_icon_chevron_right),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
            modifier = Modifier.size(20.dp)
        )
    }
}
