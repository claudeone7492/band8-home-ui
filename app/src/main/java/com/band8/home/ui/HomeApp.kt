package com.band8.home.ui

import androidx.activity.compose.BackHandler
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

val Feeds = listOf("Featured", "Discover", "Following")

/**
 * Owns the back stack, the selected feed and the per-post state (follow, like).
 * Everything that changes a screen lives here; Home.kt only draws and calls back.
 */
@Composable
fun HomeApp() {
    var palette by remember { mutableStateOf(Skins.first()) }
    var stack by remember { mutableStateOf(listOf<Route>(Route.Home)) }
    var feed by remember { mutableStateOf(Feeds.first()) }
    var following by remember { mutableStateOf(setOf<String>()) }
    var liked by remember { mutableStateOf(setOf<String>()) }

    fun push(route: Route) {
        stack = stack + route
    }

    fun pop() {
        if (stack.size > 1) stack = stack.dropLast(1)
    }

    BackHandler(enabled = stack.size > 1) { pop() }

    val actions = HomeActions(
        openBrand = { push(Route.ProfileTab) },
        openPromo = { push(Route.Promo) },
        openTrending = { push(Route.Trending) },
        openNotifications = { push(Route.Notifications) },
        openSearch = { push(Route.Search) },
        openStory = { push(Route.Story(it)) },
        openProfile = { push(Route.Profile(it)) },
        openThread = { push(Route.Thread(it)) },
        openPlayer = { push(Route.Player(it)) },
        openPostMenu = { push(Route.PostMenu(it)) },
        openComposer = { push(Route.Composer) },
        openStudio = { push(Route.Studio) },
        openLibrary = { push(Route.Library) },
        openProfileTab = { push(Route.ProfileTab) },
        follow = { id -> following = if (id in following) following - id else following + id },
        like = { id -> liked = if (id in liked) liked - id else liked + id },
        share = { push(Route.Share) },
    )

    val scheme = if (palette.dark) {
        darkColorScheme(primary = palette.accent, background = palette.background, surface = palette.surface)
    } else {
        lightColorScheme(primary = palette.accent, background = palette.background, surface = palette.surface)
    }

    MaterialTheme(colorScheme = scheme) {
        when (val top = stack.last()) {
            Route.Home -> HomeScreen(
                palette = palette,
                current = palette.skin,
                onSkin = { palette = it },
                feed = feed,
                feeds = Feeds,
                onFeed = { feed = it },
                following = following,
                liked = liked,
                actions = actions,
            )
            else -> StubScreen(palette, top, onBack = ::pop)
        }
    }
}
