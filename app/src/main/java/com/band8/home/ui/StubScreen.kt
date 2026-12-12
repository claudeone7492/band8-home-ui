package com.band8.home.ui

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * A destination waiting for its design. Every route lands here until the real screen is drawn, so
 * the navigation is complete before the layouts are.
 */
@Composable
fun StubScreen(palette: Palette, route: Route, onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().background(palette.background)) {
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .border(1.dp, palette.outline, CircleShape)
                    .clickable(onClick = onBack),
                contentAlignment = Alignment.Center,
            ) {
                Icon(Icons.Filled.ArrowBack, contentDescription = "Back", tint = palette.onSurface, modifier = Modifier.size(18.dp))
            }
            Spacer(Modifier.width(12.dp))
            Text(route.title, color = palette.onSurface, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
        Column(
            Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .clip(RoundedCornerShape(palette.cardRadius))
                .background(palette.surface)
                .border(1.dp, palette.outline, RoundedCornerShape(palette.cardRadius))
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(route.javaClass.simpleName, color = palette.accent, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
            Text(
                "This screen is a scaffold. Draw it here and it will be ported into the app " +
                    "with its route already wired.",
                color = palette.muted,
                fontSize = 14.sp,
            )
            Spacer(Modifier.height(8.dp))
            Text("Route: $route", color = palette.onSurface, fontSize = 12.sp)
        }
    }
}
