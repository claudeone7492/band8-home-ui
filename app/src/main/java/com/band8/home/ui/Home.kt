package com.band8.home.ui

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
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
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Track(
    val title: String,
    val artist: String,
    val duration: String,
    val genre: String,
)

data class HomePost(
    val author: String,
    val handle: String,
    val text: String,
    val likes: String,
    val comments: String,
    val track: Track,
    val liked: Boolean = false,
)

data class Story(
    val label: String,
    val from: Color,
    val to: Color,
)

val sampleStories = listOf(
    Story("You've just discovered your new favourite artist", Color(0xFF3A1C4F), Color(0xFFD14D6E)),
    Story("Covering Lens by Ocean", Color(0xFF1E3A5F), Color(0xFF4FA3A5)),
    Story("Studio session, take 7", Color(0xFF5F3A1C), Color(0xFFC98A3D)),
    Story("Open mic night recap", Color(0xFF1C4F38), Color(0xFF6BC46B)),
    Story("Backstage pass diary", Color(0xFF4F1C2A), Color(0xFFA55EEA)),
)

val samplePosts = listOf(
    HomePost(
        author = "Rue #hiatus #School",
        handle = "@rue_wav",
        text = "This is such a banger. And the lyrics are so meaningful to me. So thank you MIREI for this banger 🙏🌹. Hope u guys like ittt ❤️",
        likes = "8.07K",
        comments = "402",
        track = Track("Never In LA - MIREI", "Rue #hiatus #School", "3:10", "Pop"),
    ),
    HomePost(
        author = "Kaito Mori #newdrop",
        handle = "@kaitomori",
        text = "tracked the whole EP live in one room, no edits. it finally breathes 🌊",
        likes = "2.4K",
        comments = "118",
        track = Track("Tidewater - Kaito Mori", "Kaito Mori #newdrop", "4:02", "Indie"),
    ),
    HomePost(
        author = "Sana Okafor",
        handle = "@sanawaves",
        text = "ran the vocals through the tape deck twice and now everything sits exactly where it should.",
        likes = "967",
        comments = "64",
        track = Track("Second Pass - Sana Okafor", "Sana Okafor", "2:48", "Soul"),
    ),
)

private val Rainbow = listOf(
    Color(0xFFFF5F6D),
    Color(0xFFFFC371),
    Color(0xFF47E891),
    Color(0xFF3EC1F3),
    Color(0xFFA55EEA),
    Color(0xFFFF5F6D),
)

@Composable
fun HomeScreen(
    palette: Palette,
    current: SkinName,
    onSkin: (Palette) -> Unit,
) {
    Box(Modifier.fillMaxSize().background(palette.background)) {
        Column(Modifier.fillMaxSize()) {
            SkinStrip(palette, current, onSkin)
            TopBar(palette)
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(bottom = 12.dp),
            ) {
                item { StoriesRail(palette) }
                items(samplePosts) { PostCard(palette, it) }
            }
            BottomNav(palette)
        }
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
        Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp, top = 6.dp, bottom = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        BrandMark(palette)
        Spacer(Modifier.width(10.dp))
        Text("Home", color = palette.onSurface, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Icon(
            Icons.Filled.ArrowDropDown,
            contentDescription = null,
            tint = palette.onSurface,
            modifier = Modifier.size(26.dp),
        )
        Spacer(Modifier.weight(1f))
        MarqueePill(Modifier.padding(end = 10.dp))
        Icon(Icons.Filled.Star, contentDescription = null, tint = palette.onSurface, modifier = Modifier.size(24.dp))
        Spacer(Modifier.width(16.dp))
        BadgedBell(palette, count = 107)
    }
}

@Composable
private fun BrandMark(palette: Palette) {
    Box(
        Modifier
            .size(36.dp)
            .clip(CircleShape)
            .background(palette.onSurface)
            .border(1.dp, palette.outline, CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        Text("B8", color = palette.background, fontSize = 13.sp, fontWeight = FontWeight.Black)
    }
}

@Composable
private fun MarqueePill(modifier: Modifier = Modifier) {
    var segmentWidth by remember { mutableStateOf(0) }
    val transition = rememberInfiniteTransition(label = "marquee")
    val shift by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 9000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "shift",
    )
    Box(
        modifier
            .width(185.dp)
            .height(32.dp)
            .clip(RoundedCornerShape(50))
            .background(Brush.linearGradient(Rainbow)),
        contentAlignment = Alignment.CenterStart,
    ) {
        Row(
            Modifier
                .fillMaxHeight()
                .graphicsLayer { translationX = -shift * segmentWidth },
        ) {
            MarqueeSegment { segmentWidth = it }
            MarqueeSegment { }
        }
    }
}

@Composable
private fun MarqueeSegment(onWidth: (Int) -> Unit) {
    Text(
        "at lowest prices · at lowest prices · at lowest prices · ",
        color = Color.White,
        fontSize = 12.sp,
        fontWeight = FontWeight.SemiBold,
        maxLines = 1,
        softWrap = false,
        modifier = Modifier
            .fillMaxHeight()
            .wrapContentHeight(Alignment.CenterVertically)
            .onSizeChanged { onWidth(it.width) },
    )
}

@Composable
private fun BadgedBell(palette: Palette, count: Int) {
    Box {
        Icon(
            Icons.Filled.Notifications,
            contentDescription = null,
            tint = palette.onSurface,
            modifier = Modifier.size(24.dp),
        )
        Box(
            Modifier
                .align(Alignment.TopEnd)
                .offset(x = 7.dp, y = (-5).dp)
                .clip(RoundedCornerShape(6.dp))
                .background(palette.accent)
                .padding(horizontal = 4.dp, vertical = 1.dp),
        ) {
            Text(count.toString(), color = palette.onAccent, fontSize = 9.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun StoriesRail(palette: Palette) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(sampleStories) { story -> StoryCard(palette, story) }
    }
}

@Composable
private fun StoryCard(palette: Palette, story: Story) {
    Box(
        Modifier
            .width(140.dp)
            .height(196.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(Brush.linearGradient(listOf(story.from, story.to))),
    ) {
        if (story.label.isNotEmpty()) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .align(Alignment.TopStart)
                    .background(
                        Brush.verticalGradient(
                            listOf(Color.Black.copy(alpha = 0.55f), Color.Transparent),
                        ),
                    )
                    .padding(10.dp),
            ) {
                Text(
                    story.label,
                    color = Color.White,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 17.sp,
                )
            }
        }
        PlayRing(Modifier.align(Alignment.Center))
    }
}

@Composable
private fun PlayRing(modifier: Modifier = Modifier) {
    Box(
        modifier
            .size(44.dp)
            .clip(CircleShape)
            .background(Color.Black.copy(alpha = 0.35f))
            .border(2.dp, Color.White, CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        Icon(Icons.Filled.PlayArrow, contentDescription = null, tint = Color.White, modifier = Modifier.size(22.dp))
    }
}

@Composable
private fun PostCard(palette: Palette, post: HomePost) {
    Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp)) {
        PostHeader(palette, post)
        Spacer(Modifier.height(10.dp))
        Text(post.text, color = palette.onSurface, fontSize = 15.sp, lineHeight = 22.sp)
        Spacer(Modifier.height(12.dp))
        TrackCard(palette, post.track)
        Spacer(Modifier.height(12.dp))
        PostActions(palette, post)
        Spacer(Modifier.height(14.dp))
        CommentBar(palette)
    }
}

@Composable
private fun PostHeader(palette: Palette, post: HomePost) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            Modifier
                .size(42.dp)
                .clip(CircleShape)
                .background(palette.accent.copy(alpha = 0.20f))
                .border(2.dp, palette.accent, CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            Text(post.author.take(1), color = palette.accent, fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            TokenText(palette, post.author, fontSize = 15.sp, baseWeight = FontWeight.SemiBold)
            Text(post.handle, color = palette.muted, fontSize = 13.sp)
        }
        Box(
            Modifier
                .clip(RoundedCornerShape(50))
                .background(palette.pill)
                .clickable { }
                .padding(horizontal = 18.dp, vertical = 7.dp),
        ) {
            Text("Follow", color = palette.onSurface, fontSize = 14.sp, fontWeight = FontWeight.Medium)
        }
        Spacer(Modifier.width(6.dp))
        Icon(Icons.Filled.MoreVert, contentDescription = null, tint = palette.onSurface, modifier = Modifier.size(20.dp))
    }
}

/** Renders a display name; tokens starting with '#' are muted italics, the rest are bold. */
@Composable
private fun TokenText(
    palette: Palette,
    text: String,
    fontSize: androidx.compose.ui.unit.TextUnit,
    baseWeight: FontWeight,
) {
    val annotated = remember(text, palette) {
        buildAnnotatedString {
            text.split(" ").forEachIndexed { index, token ->
                if (index > 0) append(' ')
                if (token.startsWith("#")) {
                    withStyle(SpanStyle(color = palette.muted, fontStyle = FontStyle.Italic)) { append(token) }
                } else {
                    withStyle(SpanStyle(color = palette.onSurface, fontWeight = baseWeight)) { append(token) }
                }
            }
        }
    }
    Text(annotated, fontSize = fontSize, maxLines = 1, overflow = TextOverflow.Ellipsis)
}

@Composable
private fun TrackCard(palette: Palette, track: Track) {
    Row(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(palette.trackCard)
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            Modifier
                .size(74.dp)
                .clip(RoundedCornerShape(9.dp))
                .background(
                    Brush.linearGradient(
                        listOf(palette.accent.copy(alpha = 0.45f), palette.trackCard),
                    ),
                ),
        ) {
            Box(
                Modifier
                    .align(Alignment.Center)
                    .size(30.dp)
                    .clip(CircleShape)
                    .background(Color.Black.copy(alpha = 0.45f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(Icons.Filled.PlayArrow, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
            }
        }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(
                track.title,
                color = palette.onSurface,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            TokenText(palette, track.artist, fontSize = 13.sp, baseWeight = FontWeight.Normal)
            Text(track.duration, color = palette.muted, fontSize = 13.sp)
            Spacer(Modifier.height(6.dp))
            Box(
                Modifier
                    .clip(RoundedCornerShape(7.dp))
                    .background(palette.pill)
                    .padding(horizontal = 10.dp, vertical = 3.dp),
            ) {
                Text(track.genre, color = palette.onSurface.copy(alpha = 0.85f), fontSize = 12.sp)
            }
        }
    }
}

@Composable
private fun PostActions(palette: Palette, post: HomePost) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        ActionPill(palette) {
            Icon(
                if (post.liked) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                contentDescription = null,
                tint = if (post.liked) palette.accent else palette.onSurface,
                modifier = Modifier.size(16.dp),
            )
            Spacer(Modifier.width(6.dp))
            Text(post.likes, color = palette.onSurface, fontSize = 13.sp, fontWeight = FontWeight.Medium)
        }
        Spacer(Modifier.width(10.dp))
        ActionPill(palette) {
            CommentBubble(palette.onSurface, Modifier.size(16.dp))
            Spacer(Modifier.width(6.dp))
            Text(post.comments, color = palette.onSurface, fontSize = 13.sp, fontWeight = FontWeight.Medium)
        }
        Spacer(Modifier.weight(1f))
        Box(
            Modifier
                .size(36.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(palette.pill)
                .clickable { },
            contentAlignment = Alignment.Center,
        ) {
            Icon(Icons.Filled.Share, contentDescription = null, tint = palette.onSurface, modifier = Modifier.size(17.dp))
        }
    }
}

@Composable
private fun ActionPill(palette: Palette, content: @Composable RowScope.() -> Unit) {
    Row(
        Modifier
            .clip(RoundedCornerShape(50))
            .background(palette.pill)
            .clickable { }
            .padding(horizontal = 14.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        content = content,
    )
}

@Composable
private fun CommentBubble(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val stroke = Stroke(width = 1.8.dp.toPx(), join = StrokeJoin.Round)
        val r = size.minDimension * 0.30f
        drawRoundRect(
            color = color,
            topLeft = Offset(size.width * 0.06f, size.height * 0.04f),
            size = Size(size.width * 0.88f, size.height * 0.68f),
            cornerRadius = CornerRadius(r),
            style = stroke,
        )
        val tail = Path().apply {
            moveTo(size.width * 0.30f, size.height * 0.70f)
            lineTo(size.width * 0.22f, size.height * 0.96f)
            lineTo(size.width * 0.46f, size.height * 0.70f)
        }
        drawPath(tail, color, style = stroke)
    }
}

@Composable
private fun CommentBar(palette: Palette) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            Modifier
                .size(28.dp)
                .clip(CircleShape)
                .background(palette.accent.copy(alpha = 0.20f)),
        )
        Text(
            "Leave a comment...",
            color = palette.muted,
            fontSize = 14.sp,
            modifier = Modifier.weight(1f).padding(horizontal = 12.dp),
        )
        Row(
            Modifier
                .clip(RoundedCornerShape(50))
                .background(Color.White)
                .clickable { }
                .padding(horizontal = 16.dp, vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(Icons.Filled.Create, contentDescription = null, tint = Color.Black, modifier = Modifier.size(15.dp))
            Spacer(Modifier.width(6.dp))
            Text("New Post", color = Color.Black, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun BottomNav(palette: Palette) {
    Box(Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp)) {
        Row(
            Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(26.dp))
                .background(palette.navBar)
                .padding(horizontal = 8.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            NavItem(palette, Icons.Filled.Home, selected = true, modifier = Modifier.weight(1f))
            NavItem(palette, Icons.Filled.PlayArrow, selected = false, modifier = Modifier.weight(1f))
            Spacer(Modifier.weight(1f))
            NavItem(palette, Icons.Filled.Star, selected = false, modifier = Modifier.weight(1f))
            NavItem(palette, Icons.Filled.Person, selected = false, modifier = Modifier.weight(1f))
        }
        Box(
            Modifier
                .align(Alignment.TopCenter)
                .offset(y = (-14).dp)
                .size(50.dp)
                .clip(CircleShape)
                .background(palette.accent)
                .border(3.dp, palette.background, CircleShape)
                .clickable { },
            contentAlignment = Alignment.Center,
        ) {
            Icon(Icons.Filled.Add, contentDescription = "Create", tint = palette.onAccent, modifier = Modifier.size(28.dp))
        }
    }
}

@Composable
private fun NavItem(palette: Palette, icon: ImageVector, selected: Boolean, modifier: Modifier = Modifier) {
    Box(modifier, contentAlignment = Alignment.Center) {
        Icon(
            icon,
            contentDescription = null,
            tint = if (selected) palette.onSurface else palette.muted,
            modifier = Modifier.size(24.dp),
        )
    }
}
