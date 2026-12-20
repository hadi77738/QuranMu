package com.quranapp.android.compose.components.homepage

import android.content.Intent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.quranapp.android.R
import com.quranapp.android.activities.ActivityQibla
import com.quranapp.android.activities.ActivityReaderIndexPage
import com.quranapp.android.compose.theme.extendedColors

@Composable
fun QuranMuQuickGrid(
    onMurottalClick: () -> Unit
) {
    val context = LocalContext.current
    val colorScheme = MaterialTheme.colorScheme
    val extColors = MaterialTheme.extendedColors

    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Fitur Pilihan",
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            color = colorScheme.onSurface
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            QuickGridItem(
                title = "Arah Kiblat",
                iconRes = R.drawable.ic_qibla_compass,
                iconColor = colorScheme.primary,
                bgColor = colorScheme.primaryContainer.copy(alpha = 0.65f),
                borderColor = extColors.cardBorder,
                modifier = Modifier.weight(1f),
                onClick = {
                    context.startActivity(Intent(context, ActivityQibla::class.java))
                }
            )

            QuickGridItem(
                title = "Al-Qur'an",
                iconRes = R.drawable.dr_icon_read_quran,
                iconColor = colorScheme.secondary,
                bgColor = colorScheme.secondaryContainer.copy(alpha = 0.85f),
                borderColor = extColors.cardBorder,
                modifier = Modifier.weight(1f),
                onClick = {
                    context.startActivity(Intent(context, ActivityReaderIndexPage::class.java))
                }
            )

            QuickGridItem(
                title = "Tahlil",
                iconRes = R.drawable.ic_bookmark,
                iconColor = colorScheme.primary,
                bgColor = colorScheme.primaryContainer.copy(alpha = 0.65f),
                borderColor = extColors.cardBorder,
                modifier = Modifier.weight(1f),
                onClick = {
                    context.startActivity(Intent(context, com.quranapp.android.activities.ActivityTahlil::class.java))
                }
            )

            QuickGridItem(
                title = "Lain-lain",
                iconRes = R.drawable.dr_icon_rabbana,
                iconColor = colorScheme.primary,
                bgColor = colorScheme.primaryContainer.copy(alpha = 0.65f),
                borderColor = extColors.cardBorder,
                modifier = Modifier.weight(1f),
                onClick = {
                    context.startActivity(Intent(context, com.quranapp.android.activities.ActivityOtherFeatures::class.java))
                }
            )
        }
    }
}

@Composable
private fun QuickGridItem(
    title: String,
    iconRes: Int,
    iconColor: Color,
    bgColor: Color,
    borderColor: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val cardShape = RoundedCornerShape(16.dp)

    Column(
        modifier = modifier
            .clip(cardShape)
            .background(MaterialTheme.colorScheme.surface)
            .border(BorderStroke(1.dp, borderColor), cardShape)
            .clickable { onClick() }
            .padding(vertical = 12.dp, horizontal = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(bgColor),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(iconRes),
                contentDescription = title,
                tint = iconColor,
                modifier = Modifier.size(24.dp)
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = title,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
