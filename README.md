# Band 8 — Home UI scaffold

A single-screen Compose app for reworking the Home page of Band 8 (the private DAW fork of
SoundCraft). It exists so the Home layout can be edited quickly, in isolation, and then ported
back into the real app without dragging the whole module along.

## What is here

| File | What it decides |
| --- | --- |
| `app/src/main/java/com/band8/home/ui/Home.kt` | The whole Home page: top bar, feed tabs, reels rail, post cards, bottom nav, compose button. |
| `app/src/main/java/com/band8/home/ui/Skins.kt` | The six skins as data — colour, corner radius, tab treatment. |
| `app/src/main/java/com/band8/home/MainActivity.kt` | Hosts the screen and owns the skin switch. |

The skin strip at the top is a development affordance: tap a chip to see the page in that skin.
It is not part of the product design.

## The six skins

BandLab, Oktalith, openDAW, SoundCraft, Paper, YADAW. Each one changes the palette, the corner
radii, whether tabs carry an underline, and whether tab labels are uppercase — the same axes the
real `object Skins` in the app's `ui/Theme.kt` controls.

## Building

Requires JDK 17 and the Android SDK (compileSdk 35).

```sh
./gradlew :app:assembleDebug
```

There is no Gradle wrapper committed; use your own Gradle 8.11.1, or run
`gradle wrapper --gradle-version 8.11.1` once.

## Data

`samplePosts` in `Home.kt` is fake, so the page renders without a token or a network. The real
`FeedScreen` in the app is driven by `BandlabApi`; only the layout is meant to travel back.

## Porting back

The composables are written to depend on nothing but `Palette` and `HomePost`, which is what makes
them portable. When a change here is agreed, the layout is lifted into
`android/app/src/main/java/com/bosstudios/app/ui/Feed.kt` and the palette fields are mapped onto
the existing skin tokens rather than added as new ones.
