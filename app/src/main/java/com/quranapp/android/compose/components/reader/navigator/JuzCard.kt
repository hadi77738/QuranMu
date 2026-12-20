package com.quranapp.android.compose.components.reader.navigator

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.quranapp.android.R
import com.quranapp.android.compose.components.JuzIcon
import com.quranapp.android.compose.theme.alpha
import com.quranapp.android.compose.utils.LocalAppLocale
import com.quranapp.android.compose.utils.formattedStringResource
import com.quranapp.android.db.relations.NavigationUnit


@Composable
fun JuzCard(
    juz: NavigationUnit,
    onClick: () -> Unit,
    isCurrent: Boolean = false,
    isFavourite: Boolean = false,
    onToggleFavourite: (() -> Unit)? = null,
) {
    val appLocale = LocalAppLocale.current
    val showFavouriteIcon = onToggleFavourite != null
    val firstSurah = juz.ranges.firstOrNull()
    val lastSurah = juz.ranges.lastOrNull()

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        border = BorderStroke(
            width = if (isCurrent) 1.5.dp else 1.dp,
            color = if (isCurrent) Color(0xFFD69E3D) else colorScheme.outlineVariant.copy(alpha = 0.25f)
        )
    ) {
        Row(
            modifier = Modifier
                .clickable(onClick = onClick)
                .padding(
                    start = 12.dp,
                    top = 10.dp,
                    bottom = 10.dp,
                    end = if (showFavouriteIcon) 4.dp else 12.dp
                ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(
                        color = Color(0xFFE2F3ED),
                        shape = RoundedCornerShape(12.dp)
                    )
                    .border(
                        1.dp,
                        Color(0xFF095A46).copy(alpha = 0.2f),
                        RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = String.format(appLocale.platformLocale, "%d", juz.unitNo),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF095A46)
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                Text(
                    text = formattedStringResource(R.string.strLabelJuzNo, juz.unitNo),
                    style = MaterialTheme.typography.titleSmall,
                    color = colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = String.format(
                        appLocale.platformLocale,
                        $$"%1$d:%2$d - %3$d:%4$d",
                        firstSurah?.surah?.surah?.surahNo ?: 0,
                        firstSurah?.startAyah ?: 0,
                        lastSurah?.surah?.surah?.surahNo ?: 0,
                        lastSurah?.endAyah ?: 0
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    color = colorScheme.onSurface.alpha(0.7f),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            JuzIcon(
                juzNo = juz.unitNo,
                fontSize = 18.sp,
            )

            if (showFavouriteIcon) {
                IconButton(onClick = onToggleFavourite) {
                    Icon(
                        painter = painterResource(
                            if (isFavourite) R.drawable.icon_star_filled
                            else R.drawable.icon_star_outlined
                        ),
                        contentDescription = null,
                        tint = if (isFavourite) colorScheme.primary
                        else colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
