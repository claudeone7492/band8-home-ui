# Band 8 — Home UI scaffold

A single-screen Compose app for reworking the Home page of Band 8 (the private DAW fork of
SoundCraft). It exists so the Home layout can be edited quickly, in isolation, and then ported
back into the real app without dragging the whole module along.

## What is here

| File | What it decides |
| --- | --- |
| `app/src/main/java/com/band8/home/ui/Home.kt` | The whole Home page: top bar (brand mark, title + chevron, marquee pill, star, badged bell), stories rail, post cards with embedded track cards, floating bottom nav with raised create button. |
| `app/src/main/java/com/band8/home/ui/Skins.kt` | The six skins as data — colour, corner radius, tab treatment, plus the `trackCard` / `pill` / `navBar` tokens the feed chrome uses. |
| `app/src/main/java/com/band8/home/ui/Routes.kt` | Every destination Home can reach, plus `HomeActions`, the one lambda per control. |
| `app/src/main/java/com/band8/home/ui/HomeApp.kt` | Owns the back stack, the selected feed and the per-post follow/like state. |
| `app/src/main/java/com/band8/home/ui/StubScreen.kt` | Placeholder page every route lands on until it is designed. |
| `app/src/main/java/com/band8/home/MainActivity.kt` | Hosts `HomeApp()`. |

The layout follows the reference BandLab home feed: a dark page with a stories rail up top,
post cards that lead with the author row (ring avatar, `#tag` display names, Follow pill,
overflow), an attached track card with thumbnail / title / duration / genre chip, pill-shaped
like and comment actions with a share button, an inline "Leave a comment... / New Post" bar,
and a floating rounded bottom navigation bar whose centre item is a raised red create button.
The compose FAB from the previous scaffold moved into that centre slot.

The skin strip at the top is a development affordance: tap a chip to see the page in that skin.
It is not part of the product design.

## The six skins

BandLab, Oktalith, openDAW, SoundCraft, Paper, YADAW. Each one changes the palette, the corner
radii, whether tabs carry an underline, and whether tab labels are uppercase — the same axes the
real `object Skins` in the app's `ui/Theme.kt` controls. The BandLab skin now carries the dark
red-accented reference look; the other five keep their identities and gained `trackCard`, `pill`
and `navBar` tokens so they follow the same layout.

## Building

Requires JDK 17 and the Android SDK (compileSdk 35).

```sh
./gradlew :app:assembleDebug
```

There is no Gradle wrapper committed; use your own Gradle 8.11.1, or run
`gradle wrapper --gradle-version 8.11.1` once.

## Data

`samplePosts` and `sampleStories` in `Home.kt` are fake, so the page renders without a token or
a network. The real `FeedScreen` in the app is driven by `BandlabApi`; only the layout is meant
to travel back.

## Porting back

The composables are written to depend on nothing but `Palette`, `HomePost`, `Track` and `Story`,
which is what makes them portable. When a change here is agreed, the layout is lifted into
`android/app/src/main/java/com/bosstudios/app/ui/Feed.kt` and the palette fields are mapped onto
the existing skin tokens rather than added as new ones.

## Routes

Every control on Home now goes somewhere. Unbuilt destinations land on `StubScreen`, so the
navigation is complete before the layouts are. Back works (system back and the arrow).

| Control | Route | Payload | Lane that will wire it in the app |
| --- | --- | --- | --- |
| Brand mark `B8` | `ProfileTab` | — | L5-auth-settings |
| `Home` chevron | feed menu | Featured / Discover / Following | lane6-admin |
| Marquee pill | `Promo` | — | L3-growth |
| Star | `Trending` | — | L3-growth |
| Bell | `Notifications` | — | L2-social |
| Story card | `Story` | story id | L2-social |
| Avatar / name / handle | `Profile` | handle | L2-social |
| Follow pill | inline toggle | post id | L2-social |
| Overflow `⋮` | `PostMenu` | post id | L2-social |
| Track card | `Player` | post id | L4-studio |
| Like pill | inline toggle | post id | L2-social |
| Comment pill / comment bar | `Thread` | post id | L2-social |
| Share | `Share` | post id | L2-social |
| `New Post` | `Composer` | — | L2-social |
| Nav `Play` | `Studio` | — | L4-studio |
| Nav `Star` | `Library` | — | L4-devices |
| Nav `Person` | `ProfileTab` | — | L5-auth-settings |
| Nav raised create | `Composer` | — | L2-social |

The design lives in `Home.kt`; the routing lives in `HomeApp.kt`. Adding a destination means one
entry in `Route`, one lambda in `HomeActions`, and one `when` branch in `HomeApp`.
