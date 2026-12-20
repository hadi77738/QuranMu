package com.quranapp.android.compose.components

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.quranapp.android.R
import com.quranapp.android.activities.ActivityReaderIndexPage
import com.quranapp.android.activities.ActivitySearch
import com.quranapp.android.compose.theme.extendedColors

val MainBottomNavBarHeight = 72.dp

@Composable
fun mainBottomNavigationOuterHeight(): Dp {
    val navBarBottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
    return MainBottomNavBarHeight + navBarBottom
}

@Composable
fun MainBottomNavigationBar() {
    val context = LocalContext.current
    val extColors = MaterialTheme.extendedColors

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(colorScheme.surfaceContainer)
            .windowInsetsPadding(WindowInsets.navigationBars)
    ) {
        // Thin top divider hairline
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(colorScheme.outlineVariant.copy(alpha = 0.45f))
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(MainBottomNavBarHeight)
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            BottomItem("Beranda", R.drawable.dr_icon_nav_home, true) {
                // noop
            }

            // Central Al-Qur'an primary action
            Box(
                modifier = Modifier
                    .height(48.dp)
                    .width(140.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .shadow(elevation = 4.dp, shape = RoundedCornerShape(24.dp), spotColor = extColors.heroGradientStart.copy(alpha = 0.35f))
                    .background(
                        Brush.horizontalGradient(
                            listOf(
                                extColors.heroGradientStart,
                                extColors.heroGradientEnd
                            )
                        )
                    )
                    .border(1.dp, extColors.heroAccent.copy(alpha = 0.35f), RoundedCornerShape(24.dp))
                    .clickable {
                        context.startActivity(Intent(context, ActivityReaderIndexPage::class.java))
                    }
                    .padding(horizontal = 16.dp),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        painter = painterResource(R.drawable.dr_icon_nav_quran),
                        contentDescription = "Al-Qur'an",
                        tint = extColors.heroAccent,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Al-Qur'an",
                        style = typography.labelMedium.copy(fontWeight = FontWeight.Bold, fontSize = 14.sp),
                        color = androidx.compose.ui.graphics.Color.White
                    )
                }
            }

            BottomItem("Cari", R.drawable.dr_icon_nav_search, false) {
                context.startActivity(Intent(context, ActivitySearch::class.java))
            }
        }
    }
}

@Composable
private fun RowScope.BottomItem(
    title: String,
    icon: Int,
    isActive: Boolean,
    onClick: () -> Unit
) {
    val activeColor = colorScheme.primary
    val inactiveColor = colorScheme.onSurfaceVariant

    Column(
        modifier = Modifier
            .weight(1f)
            .fillMaxHeight()
            .clip(RoundedCornerShape(16.dp))
            .clickable { onClick() }
            .padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .height(28.dp)
                .width(48.dp)
                .clip(CircleShape)
                .background(if (isActive) colorScheme.primaryContainer else androidx.compose.ui.graphics.Color.Transparent),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(icon),
                contentDescription = title,
                tint = if (isActive) activeColor else inactiveColor,
                modifier = Modifier.size(20.dp)
            )
        }
        Spacer(modifier = Modifier.height(3.dp))
        Text(
            text = title,
            style = typography.labelSmall.copy(
                fontWeight = if (isActive) FontWeight.SemiBold else FontWeight.Medium,
                fontSize = 11.sp
            ),
            color = if (isActive) activeColor else inactiveColor
        )
    }
}
