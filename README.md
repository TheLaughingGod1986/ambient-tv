<div align="center">

# Ambient TV

### Your photos. Your apps. A calmer TV.

A photo-first home screen and screensaver for Android TV, with optional Synology Photos, Plex and weather.

[Download releases](https://github.com/TheLaughingGod1986/ambient-tv/releases) · [Get started](docs/SETUP.md) · [Copy a setup prompt](prompts/README.md) · [Troubleshooting](docs/TROUBLESHOOTING.md) · [Privacy](docs/PRIVACY.md)

![Ambient TV Home with generated lake, coast and forest demo scenery](docs/images/home.png)

</div>

**Try it without an account.** Ambient TV opens with three bundled scenery photos.
Connect your own services when you are ready. No subscription to Ambient TV, cloud
photo upload or API key is required. Your existing services may have their own terms.

> **Early preview:** this is a community project, not a store-ready replacement for
> every TV. Build and try the demo before changing your default Home app. Android
> versions, manufacturer Home buttons and media integrations behave differently.

## What you get

- **Photos above your apps.** A simple sidebar, photo collection, favourites and quick app shortcuts.
- **A photo screensaver.** A large image, matching backdrop, clock and small previews; classic multi-photo layouts are available too.
- **Old memories and new pictures.** For a chosen person in Synology Photos Personal Space, a bounded pool mixes recent photos with older memories. Cached photos stay available offline.
- **Continue Watching.** Read eligible Android TV records and optionally connect Plex for real progress and server-provided next episodes. Hold OK on a card to hide it locally.
- **A living sky.** The scene behind Home follows the time of day (sunrise, morning, afternoon, sunset, dusk and night) and, with weather on, the weather: drifting clouds, rain, snow, fog or a gentle thunderstorm. It gives way for a frame or two whenever the remote is used, without looking paused. Choose a still sky or the original sunrise picture in Settings.
- **Optional weather.** Choose a place yourself. Weather starts switched off; the clock uses your TV's time zone.
- **Optional Projectivy integration.** Use the photos as a wallpaper provider instead of making Ambient TV your Home app.

![Ambient TV hero screensaver rendered with generated scenery](docs/images/screensaver.png)

*These images are generated-scene demo renders from the Android app's production
views on an emulator. They contain no personal photos or account history. Weather
and media accounts are not connected. They are not photographs of a household TV.*

## New in 0.2.13

- Sign in from your phone. The photo sign-in screen shows a one-time address; open it on a phone on the same Wi-Fi and type the NAS username and password there instead of with the remote.
- Photos keep updating after the NAS restarts. The sign-in screen has a **Stay signed in on this TV** box; when ticked, Home signs in again by itself when the NAS ends the session. The sign-in is kept encrypted on the TV and erased if the NAS ever refuses it.
- With the optional button helper switched on, pressing Home during a video in an app that keeps the TV's video decoder behind Home now closes that video first (one Back press, made for you), so the next app's video can start. Home arrives up to two seconds later in that one case.
- Continue Watching puts a video first when its saved place has just moved, even if the app that published it left an old "last watched" time on it.

## New in 0.2.12

- Home says when the photo sign-in has ended. A NAS sign-in is a session, so it stops working when the NAS restarts; the saved photos kept showing and nothing said that new ones had stopped arriving. Now the Featured memory tile, the Photos page and Photo connection settings read "Photos not updating · sign in again", and the Photos page offers Photo connection settings, until a new sign-in succeeds.
- A Continue Watching card no longer shows the app logo when the media server lists an episode picture it does not have (common for episodes without matched details). Home then uses the series artwork, or the poster, instead.

## New in 0.2.11

- Home no longer stutters for a second or two when it comes to the front after a while (switching the TV on, pressing Home after an app) or when the weather arrives. A new sky used to cross-fade in by redrawing the whole background in every frame, which a TV with 2 GB of memory cannot do smoothly. Now a new sky appears at once when Home has just come to the front, and otherwise changes in five quiet steps that give way to remote presses.

## New in 0.2.10

- After standby, the weather and the Continue Watching pictures appear as soon as the TV's network is back. A TV shows Home several seconds before its network returns, so Home's first requests fail; they are now repeated after a few seconds and at once when Android reports the network. Before, the weather waited fifteen minutes and a picture was tried twice and then left until the row changed.
- Continue Watching pictures are kept on the TV (at most 24 small copies in the app's private cache), so the row is complete straight away, also before the network is back. Disconnecting Plex erases them.
- Plex cards stay in the row through a short outage instead of disappearing and coming back.
- With nothing recent to show, the weather header says "Checking the weather…" while a reading is on its way. "Weather unavailable" appears only after repeated failures.
- The moving sky no longer stands still for most of a second after each remote press. It drops the one frame that would share time with the focus change and carries on from where it was.

## New in 0.2.9

- When the screensaver ends, the moving sky starts again straight away instead of waiting for a remote press, and it holds still while the screensaver is showing. Android 9 TVs show the screensaver over Home without pausing it, so Home now follows the screensaver itself.
- One app at a time: when Home opens an app, it asks Android to close the different app it opened before, if that app is only waiting in the background. A film left paused in one app can otherwise keep the TV's video decoder, so the next app's video will not start or freezes. Status & backup has a switch for it. Android 14 and later do not allow this, so nothing changes there.

## New in 0.2.8

- Home's background is a living sky drawn on the TV: the light changes from sunrise through morning, afternoon, sunset and dusk to a starry night with the real phase of the moon. With weather on, it shows the conditions outside: clouds drift, and rain, snow, fog or a thunderstorm move across the mountains.
- The moving layer is small, runs at a low frame rate and stops whenever the remote is pressed, when an app or the screensaver is in front, and when Android's animations or battery saver are off. The scene itself is redrawn in the background only when the light or weather visibly changes.
- With weather on, the sky also follows the wind, cloud cover and recent rainfall: clouds drift faster on windy days and the way the wind blows, rain slants with it, a few clouds means a few clouds, and drizzle and downpours look different.
- After ten minutes without a remote press the sky holds still; the next press starts it again.
- The photo screensaver shows the same sky, still, at the top of the margins beside upright photos. Photos that fill the screen are unchanged.
- Settings → TV & devices → Home background switches between the moving sky, a still sky and the original sunrise picture (which also leaves the screensaver as it was).

## New in 0.2.7

- TV Shows, Movies and Anime start with a Continue watching row for that library: the series or film poster, how far through it is, the season and episode, the time left, or "Next episode" when Plex offers one. One row of latest additions follows; with nothing in progress the page shows two rows as before.
- Faster page changes: the side menu, header and Home's photo tiles are built once and reused, and Home no longer asks the TV for its inputs unless one is pinned.

## New in 0.2.6

- Ages in the first year include weeks, such as "2 months, 1 week old", so photos a few weeks apart no longer show the same age.

## New in 0.2.5

- Pin up to two TV inputs, such as a games console, beside the app shortcuts on Home. Choose the input and a name in Settings → TV & inputs; each press steps to the next choice, so nothing is typed. Selecting the tile switches the TV to that input.
- Photo thumbnails on the Photos page fill more of their tiles.
- When the featured photo is upright, the wide Home tile shows two upright photos side by side.
- Optional birthday for the chosen person: captions then show the age at the time, such as "3 weeks old". A photo taken on this day in an earlier year leads Home as "2 years ago today".
- Movies, TV Shows and Anime show 16 poster-shaped tiles a page instead of 10.
- Weather shows the day's chance of rain.
- Hero screensaver fills the screen: a landscape photo on its own, upright photos two or three side by side. Each photo shows its own date and age in place of the fixed slogan, with weather top-left and the clock top-right as on Home. A small strip shows the next photos, with a bar that fills until they arrive.
- Phone screenshots (PNG files) are left out of the photo feed.
- Favourites stay on the TV through photo refreshes (up to 16), instead of rotating out with the other memories.
- Optional evening dimming of Home and the screensaver from 21:00 to 07:00, in Photo connection settings.

## New in 0.2.4

- The fill beside Plex posters and photos is now a smooth blur instead of coarse blocks.
- Home photo tiles fill more of their frame: a picture with one clear face is enlarged around it and keeps that face whole; other pictures are enlarged by a limited amount.
- The featured memory and the photo viewer show when the picture was taken.
- With no favourites yet, the third Home tile shows another memory instead of an empty box.
- Weather shows today's high and low, with more room above the page heading.
- Optional earliest photo date in Photo connection settings: ignore pictures of the chosen person taken before a day you pick, for when the NAS has filed older photos of other people under the same name.
- A poster whose stored artwork is very large or in a format the TV cannot read now loads as a resized copy from your own Plex server instead of staying blank.

## New in 0.2.3

- The expanded compact sidebar now sits on a solid panel that fades out to the right, so page headings and cards no longer show through the menu.
- One focus style on every Home page and in the photo viewer: a white ring, plus a pale fill on text buttons. The current page is marked quietly in the sidebar.
- Plex library tiles show the whole poster over a soft fill of itself. Paging buttons line up from the left edge.
- The photo viewer keeps the picture visible: a caption bottom-left and two compact buttons bottom-right.
- Faster page changes: decoded thumbnails, artwork and app icons are reused, the Apps list loads off the UI thread, and a library page opened in the last five minutes appears at once.
- The Home clock follows the TV's own time zone.

## New in 0.2.2

Compact mode now gives the content the space beside the narrow rail. Navigation expands over it with a translucent navy panel and a short transition; photos and controls stay fixed. Android’s disabled-animation preference is respected.

## New in 0.2.1

- More breathing room between the sidebar and content.
- Optional compact sidebar: labels appear on focus, with no content reflow. Enable it in Settings → Status & backup. Labelled navigation remains the default.

## New in 0.2

- Source status distinguishes a successful Home refresh from stale YouTube-published records.
- Choose full-photo or cinematic framing, with optional saved per-photo adjustments.
- Export and restore a credential-free preferences file.
- Signed releases and automated TV navigation checks. See [updates and recovery](docs/RELEASES.md).

## Start here

![Four steps: build, try the demo, connect your services, choose Home or screensaver](docs/images/setup-map.svg)

1. **Build the app.** Open this folder in Android Studio, use JDK 17 and install Android SDK 35. Or run `./gradlew :app:assembleDebug` in a terminal. On Windows use `gradlew.bat`.
2. **Install and try the demo.** Connect your TV with ADB, then run `adb -s YOUR_TV_SERIAL install -r app/build/outputs/apk/debug/app-debug.apk`. Open **Ambient TV Photos** in the TV's app list, then choose **Preview Ambient TV**.
3. **Make it yours.** Optionally connect Synology Photos and Plex. Choose Ambient TV in your TV's Home or screensaver settings when you are happy with the demo.

New to Android tools? The [illustrated setup guide](docs/SETUP.md) explains each step,
including how to go back. Prefer help from a coding assistant? Use the
[plain-language prompts](prompts/README.md).

## What you need

| To use… | You need… |
| --- | --- |
| Demo Home and screensaver | An Android TV device, remote, and a computer to build/install the app |
| Your own photo collection | Synology Photos Personal Space with a named person under People, and a NAS account allowed to view those photos |
| Plex progress and next episodes | Plex on the TV, an accessible Plex server, and a separate authorization for Ambient TV |
| YouTube Continue Watching | The native YouTube TV app publishing eligible records to Android TV |
| Wallpaper provider | A compatible Projectivy installation; check its current feature availability |
| Weather | Internet access and a place label plus coordinates you choose |

The app's minimum SDK is 23. The Android Watch Next integration requires API 26+.
The generic build is checked on an API 35 emulator; physical-TV compatibility
is still being collected. YouTube may publish old or incomplete records even
when in-app History is current. Ambient TV cannot turn unpublished history into
resume cards. Plex only uses the profile authorized for Ambient TV; it does not
automatically follow a profile switch in the native player.

## For people who want to tinker

```sh
./gradlew :app:assembleDebug :app:assembleDebugAndroidTest :app:testDebugUnitTest :app:lintDebug
python3 scripts/check-public.py
```

[How the code fits together](docs/DEVELOPMENT.md) · [Current verification](docs/VERIFICATION.md)
· [Asset provenance](docs/ASSETS.md) · [Contributing](CONTRIBUTING.md)

Licensed under [Apache 2.0](LICENSE). Third-party credits are in [NOTICE](NOTICE).
Ambient TV is independent of Android, Google, Synology, Plex and Projectivy.
