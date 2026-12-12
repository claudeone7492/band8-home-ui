package com.band8.home.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class HomePost(
    val author: String,
    val handle: String,
    val when_: String,
    val text: String,
    val likes: Int,
    val comments: Int,
    val mediaLabel: String,
    val liked: Boolean = false,
)

val samplePosts = listOf(
    HomePost("Ada Nwosu", "@adanwosu", "2h", "late night loop, 84 bpm, everything through the tape deck", 312, 18, "3:12"),
    HomePost("Tunde B.", "@tunz", "5h", "reamped the bass through the little valve amp and it finally sits right", 1_204, 96, "0:48"),
    HomePost("mira", "@mirawav", "9h", "vocal chain: 1176 into the opto, then just a touch of plate", 87, 6, "1:26"),
    HomePost("Kofi Mensah", "@kofi", "1d", "drums tracked in one room, one pair of mics, no fixing afterwards", 640, 51, "2:04"),
)

@Composable
fun HomeScreen(
    palette: Palette,
    current: SkinName,
    onSkin: (Palette) -> Unit,
) {
    var tab by remember { mutableStateOf(0) }
    Box(Modifier.fillMaxSize().background(palette.background)) {
        Column(Modifier.fillMaxSize()) {
            SkinStrip(palette, current, onSkin)
            TopBar(palette)
            FeedTabs(palette, tab) { tab = it }
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(bottom = 88.dp),
            ) {
                item { ReelsRail(palette) }
                items(samplePosts) { PostCard(palette, it) }
            }
            BottomNav(palette)
        }
        ComposeButton(palette, Modifier.align(Alignment.BottomEnd).padding(end = 20.dp, bottom = 92.dp))
    }
}

@Composable
private fun SkinStrip(palette: Palette, current: SkinName, onSkin: (Palette) -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .background(palette.surface)
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 12.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Skins.forEach { candidate ->
            val selected = candidate.skin == current
            Box(
                Modifier
                    .clip(RoundedCornerShape(50))
                    .background(if (selected) palette.accent else palette.background)
                    .border(1.dp, if (selected) palette.accent else palette.outline, RoundedCornerShape(50))
                    .clickable { onSkin(candidate) }
                    .padding(horizontal = 12.dp, vertical = 6.dp),
            ) {
                Text(
                    candidate.label,
                    color = if (selected) palette.onAccent else palette.muted,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                )
            }
        }
    }
}

@Composable
private fun TopBar(palette: Palette) {
    Row(
        Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            "BandLab",
            color = palette.onSurface,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
        )
        Spacer(Modifier.weight(1f))
        IconButton(palette, Icons.Filled.Search)
        Box {
            IconButton(palette, Icons.Filled.Notifications)
            Box(
                Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 6.dp, end = 6.dp)
                    .size(7.dp)
                    .clip(CircleShape)
                    .background(palette.accent),
            )
        }
        Spacer(Modifier.width(8.dp))
        Avatar(palette, "AN", 32.dp)
    }
}

@Composable
private fun IconButton(palette: Palette, icon: ImageVector) {
    Icon(
        icon,
        contentDescription = null,
        tint = palette.onSurface,
        modifier = Modifier.padding(horizontal = 8.dp).size(22.dp),
    )
}

@Composable
private fun Avatar(palette: Palette, initials: String, size: androidx.compose.ui.unit.Dp) {
    Box(
        Modifier.size(size).clip(CircleShape).background(palette.accent.copy(alpha = 0.14f)),
        contentAlignment = Alignment.Center,
    ) {
        Text(initials, color = palette.accent, fontSize = (size.value / 2.6f).sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun FeedTabs(palette: Palette, selected: Int, onSelect: (Int) -> Unit) {
    val labels = listOf("Featured", "Following")
    Row(
        Modifier.fillMaxWidth().padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(24.dp),
    ) {
        labels.forEachIndexed { index, label ->
            val active = index == selected
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    if (palette.uppercaseTabs) label.uppercase() else label,
                    color = if (active) palette.onSurface else palette.muted,
                    fontSize = 14.sp,
                    fontWeight = if (active) FontWeight.SemiBold else FontWeight.Normal,
                    modifier = Modifier.clickable { onSelect(index) }.padding(vertical = 10.dp),
                )
                Box(
                    Modifier
                        .width(if (active) 28.dp else 0.dp)
                        .height(2.dp)
                        .background(if (active) palette.accent else palette.background),
                )
            }
        }
    }
}

@Composable
private fun ReelsRail(palette: Palette) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        items((1..5).toList()) { index ->
            Box(
                Modifier
                    .width(104.dp)
                    .height(168.dp)
                    .clip(RoundedCornerShape(palette.mediaRadius))
                    .background(
                        Brush.verticalGradient(
                            listOf(palette.accent.copy(alpha = 0.32f), palette.surface),
                        ),
                    ),
            ) {
                Icon(
                    Icons.Filled.PlayArrow,
                    contentDescription = null,
                    tint = palette.onSurface.copy(alpha = 0.75f),
                    modifier = Modifier.align(Alignment.Center).size(28.dp),
                )
                Text(
                    "Reel $index",
                    color = palette.onSurface,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.align(Alignment.BottomStart).padding(8.dp),
                )
            }
        }
    }
}

@Composable
private fun PostCard(palette: Palette, post: HomePost) {
    Column(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .clip(RoundedCornerShape(palette.cardRadius))
            .background(palette.surface)
            .border(1.dp, palette.outline, RoundedCornerShape(palette.cardRadius))
            .padding(12.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Avatar(palette, post.author.take(2).uppercase(), 36.dp)
            Spacer(Modifier.width(10.dp))
            Column(Modifier.weight(1f)) {
                Text(post.author, color = palette.onSurface, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                Text("${post.handle} · ${post.when_}", color = palette.muted, fontSize = 12.sp)
            }
            Icon(Icons.Filled.MoreVert, contentDescription = null, tint = palette.muted, modifier = Modifier.size(18.dp))
        }
        Spacer(Modifier.height(10.dp))
        Text(post.text, color = palette.onSurface, fontSize = 14.sp, maxLines = 3, overflow = TextOverflow.Ellipsis)
        Spacer(Modifier.height(10.dp))
        Box(
            Modifier
                .fillMaxWidth()
                .height(196.dp)
                .clip(RoundedCornerShape(palette.mediaRadius))
                .background(Brush.linearGradient(listOf(palette.accent.copy(alpha = 0.22f), palette.surface))),
        ) {
            Box(
                Modifier.align(Alignment.Center).size(52.dp).clip(CircleShape)
                    .background(palette.onSurface.copy(alpha = 0.08f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(Icons.Filled.PlayArrow, contentDescription = null, tint = palette.onSurface, modifier = Modifier.size(26.dp))
            }
            Text(
                post.mediaLabel,
                color = palette.onSurface,
                fontSize = 11.sp,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(8.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(palette.background.copy(alpha = 0.85f))
                    .padding(horizontal = 6.dp, vertical = 2.dp),
            )
        }
        Spacer(Modifier.height(10.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                if (post.liked) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                contentDescription = null,
                tint = if (post.liked) palette.accent else palette.muted,
                modifier = Modifier.size(18.dp),
            )
            Spacer(Modifier.width(6.dp))
            Text(post.likes.toString(), color = palette.muted, fontSize = 12.sp)
            Spacer(Modifier.width(18.dp))
            Icon(Icons.Filled.MailOutline, contentDescription = null, tint = palette.muted, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(6.dp))
            Text(post.comments.toString(), color = palette.muted, fontSize = 12.sp)
            Spacer(Modifier.weight(1f))
            Icon(Icons.Filled.Share, contentDescription = null, tint = palette.muted, modifier = Modifier.size(18.dp))
        }
    }
}

@Composable
private fun BottomNav(palette: Palette) {
    Row(
        Modifier
            .fillMaxWidth()
            .background(palette.surface)
            .padding(vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
    ) {
        NavItem(palette, Icons.Filled.Home, "Home", true)
        NavItem(palette, Icons.Filled.List, "Library", false)
        NavItem(palette, Icons.Filled.PlayArrow, "Studio", false)
        NavItem(palette, Icons.Filled.MailOutline, "Chat", false)
        NavItem(palette, Icons.Filled.Person, "Profile", false)
    }
}

@Composable
private fun NavItem(palette: Palette, icon: ImageVector, label: String, selected: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(
            icon,
            contentDescription = label,
            tint = if (selected) palette.accent else palette.muted,
            modifier = Modifier.size(22.dp),
        )
        Text(label, color = if (selected) palette.accent else palette.muted, fontSize = 10.sp)
    }
}

@Composable
private fun ComposeButton(palette: Palette, modifier: Modifier) {
    Box(
        modifier
            .size(52.dp)
            .clip(CircleShape)
            .background(palette.accent),
        contentAlignment = Alignment.Center,
    ) {
        Icon(Icons.Filled.Add, contentDescription = "Compose", tint = palette.onAccent, modifier = Modifier.size(26.dp))
    }
}
