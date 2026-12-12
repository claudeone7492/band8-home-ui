package com.band8.home.ui

/**
 * Every destination the Home page can reach. One entry per control on the screen, so the wiring
 * has a name to point at instead of an empty lambda.
 */
sealed interface Route {
    val title: String

    data object Home : Route {
        override val title = "Home"
    }

    data object Promo : Route {
        override val title = "Promo"
    }

    data object Trending : Route {
        override val title = "Trending"
    }

    data object Notifications : Route {
        override val title = "Notifications"
    }

    data object Search : Route {
        override val title = "Search"
    }

    data object Share : Route {
        override val title = "Share"
    }

    data object Composer : Route {
        override val title = "New Post"
    }

    data object Studio : Route {
        override val title = "Studio"
    }

    data object Library : Route {
        override val title = "Library"
    }

    data object ProfileTab : Route {
        override val title = "Profile"
    }

    data class Story(val id: String) : Route {
        override val title = "Story"
    }

    data class Profile(val id: String) : Route {
        override val title = "Profile"
    }

    data class Thread(val postId: String) : Route {
        override val title = "Comments"
    }

    data class Player(val postId: String) : Route {
        override val title = "Player"
    }

    data class PostMenu(val postId: String) : Route {
        override val title = "Post options"
    }
}

/**
 * One lambda per control on Home. The screen takes this instead of calling navigation directly, so
 * the same layout can be dropped into the app and wired to its own routes.
 */
data class HomeActions(
    val openBrand: () -> Unit = {},
    val openPromo: () -> Unit = {},
    val openTrending: () -> Unit = {},
    val openNotifications: () -> Unit = {},
    val openSearch: () -> Unit = {},
    val openStory: (String) -> Unit = {},
    val openProfile: (String) -> Unit = {},
    val openThread: (String) -> Unit = {},
    val openPlayer: (String) -> Unit = {},
    val openPostMenu: (String) -> Unit = {},
    val openComposer: () -> Unit = {},
    val openStudio: () -> Unit = {},
    val openLibrary: () -> Unit = {},
    val openProfileTab: () -> Unit = {},
    val follow: (String) -> Unit = {},
    val like: (String) -> Unit = {},
    val share: (String) -> Unit = {},
)
