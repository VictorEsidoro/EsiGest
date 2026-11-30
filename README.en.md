# EsiGest

🇧🇷 [Português](README.md) · 🇺🇸 English

A **gesture navigation app for HyperOS (Xiaomi, Redmi and POCO)** that lets you use **the
launcher you actually like** (Nova, Niagara, Lawnchair...) without losing your gestures — and it
also opens **Circle to Search** with a long press on the navigation handle, just like the system
does. It works **without root, Shizuku, ADB or a computer**: it's a single app.

**[⬇️ Download the APK](https://github.com/VictorEsidoro/EsiGest/releases)** (the
`EsiGest-<version>.apk` file on the releases page) · [changelog](CHANGELOG.md)

> **EsiGest**, by **Victor Eduardo ([@victoresidoro](https://github.com/VictorEsidoro))**.
>
> **Were you using AnyGest?** To Android, EsiGest is a different app (new package name), so it
> **does not update over it**: turn AnyGest off or uninstall it before turning EsiGest on, so your
> gestures do not fire twice.

## The problem it solves

HyperOS ties gesture navigation to Xiaomi's own launcher. Switch to Nova, Niagara or Lawnchair
and full-screen gestures stop working: the phone drops back to the **three-button bar** with no
way to turn them on again. EsiGest gives you the gestures back.

## What the app does

| Gesture | Does |
|---|---|
| Swipe in from the **left or right edge** | Back |
| Swipe **up from the bottom** | Home |
| Swipe up from the bottom **and hold** | Recent apps |
| Swipe **sideways along the bottom edge** *(optional)* | Previous / next app |
| **Touch and hold the middle of the bottom edge** *(optional)* | **Circle to Search** |

Also:

- **Everything is adjustable**: edge width, swipe distance, hold times and vibration (light, normal or strong), with a settings backup.
- **In English and Portuguese**, with an in-app language picker.
- **Lightweight**: about 2.5 MB, no internet, no ads, no data collection.

## More features

- **Recents the way you choose**: the system's Recents, the system's Recents with quick switching
  (without the "app inside another app" frame HyperOS shows with a third-party launcher), or
  **EsiGest's own Recents**, as a list of icons or as stacked iPhone-style cards drawn from each
  app's icon. See [Recents](#recents-and-third-party-launchers).
- **Circle to Search on a long press of the navigation handle**, with no root and no other app.
- **Behaves exactly like the system's**: the long press uses the same values Android uses on the
  stock handle — the **Touch and hold delay** you chose in Accessibility, the same movement
  tolerance and the same area (only over the handle, in the middle). Long presses elsewhere on
  the edge still reach the app underneath.
- **Brazilian Portuguese**, using HyperOS's **exact** screen names, and a **language picker**
  (Automatic, Português (Brasil) or English).
- **First steps inside the app**: an ordered list with colours (red to do, green done, amber to
  check) that opens each system screen and unlocks the next step only once the previous one is
  done.
- **Control Center shortcut**: shows whether gestures are running and, if HyperOS stops the
  service while the button bar is hidden, takes you straight back to Accessibility — no restart.
- **Second Control Center shortcut, for navigation**: if the button bar ever comes back on its
  own, opens HyperOS's Gestures / Buttons screen in one tap.
- **Animation on the edges** *(optional, off by default)*: a shape that follows your finger and
  shows the gesture is about to fire — **Lens**, **Lens with arrow**, or a subtle light or dark
  **dot** hugging the edge.
- **Side edges made to measure**: length and position (top, centre or bottom).
- **Extra click when the gesture fires**, on top of the buzz when it arms.
- **Pause 10 min** straight from the notification, with the gestures coming back by themselves.
- **Copy log** in Diagnostics: one tap copies the service state to paste into a problem report.

The full list is in [CHANGELOG.md](CHANGELOG.md).

---

## Recents and third-party launchers

On HyperOS, with a third-party launcher (Nova, Niagara, Lawnchair...) as the Home screen,
switching apps by tapping a card in the system's Recents shows the old app and the new one
stacked for a moment. The cause is Xiaomi's own launcher, which deliberately picks a plain
transition in that case; it is documented in [`docs/hyperos-recents.md`](docs/hyperos-recents.md).
On the **Recents** card (under **Gestures**) you choose what swipe and hold opens:

| Option | What you get |
|---|---|
| **System Recents** | The phone's usual screen. |
| **System Recents, quick switch** | The same screen, with the system animations lowered (by as much as you choose) only while it is open, so the picked app appears without the stacked frame. Needs **ADB mode**. With Xiaomi's launcher as Home nothing changes. |
| **EsiGest app list** | The apps used in the last 12 hours, as icons. The picked app opens directly, with the normal animation. Needs **usage access**. |
| **EsiGest cards** | The same apps as stacked iPhone-style cards, each with the app's own colour and logo, with no screenshot taken. Swipe a card up to take it off the list. Needs **usage access**. |

> The square Recents key on the button bar belongs to the system: the choice above applies to
> EsiGest's **gesture**.

## Getting it running (step by step, no tech skills needed)

The app isn't on the Play Store, so you install the `.apk` file yourself. It only takes a few
steps, once.

### Step 1 — Download and install

1. On your phone, open the **[releases page](https://github.com/VictorEsidoro/EsiGest/releases)** and tap the `EsiGest-<version>.apk` file of the newest version.
2. Open the downloaded file and install it.

> ✅ **Got a Play Protect screen saying "This app looks safe", with an Install button?** Then
> everything is fine, just tap **Install**: Play Protect already scanned the APK and cleared it.
> This is the most common case.
>
> <img src="docs/images/play-protect-verify.jpg" alt="Google Play Protect: 'This app looks safe', showing EsiGest and an Install button" width="280">
>
> ⚠️ **Just "App not installed", with no reason given? Almost certainly Play Protect.** The
> **first time** a new app is installed from outside the store, Play Protect can block it and
> Android shows only that message, without the "looks safe" screen above. It is not a problem
> with the file or its signature, and it happens even with the APK downloaded straight from
> GitHub. To fix it:
>
> 1. Open the **Play Store**, tap your **profile picture** → **Play Protect** → gear ⚙️.
> 2. Turn off **Scan apps with Play Protect** *(names may vary a little by version)*.
> 3. Install EsiGest.
> 4. **Turn Play Protect back on.**
>
> Once installed, EsiGest updates do not hit this problem.
>
> **Had AnyGest installed?** Turn it off in Accessibility or uninstall it first. With both
> turned on, each gesture can fire twice.
>
> **Sent the file through WhatsApp?** It sometimes arrives altered and the install fails with
> "App not installed". Download it from the link above or move it through Google Drive.

### Step 2 — Follow the app's First steps

Open EsiGest. The **First steps** card at the top shows what is left, in order, and every
step has a button that opens the right system screen:

| Colour | Means |
|---|---|
| 🔴 Red | Required and not done yet |
| 🟢 Green | Done |
| 🟡 Amber | The app cannot check it on its own: check it and tap **I did it** |
| ⚪ Grey | Locked until the step before it |

The essential steps, in order:

1. **Allow restricted settings** — Settings → Apps → EsiGest → **App info** → **Advanced
   settings** section → turn on **Allow restricted settings**. Without it Android will not let
   you turn Accessibility on. **Skipping this is the most common reason the app seems to do
   nothing.** The option only appears until it has been allowed.
2. **Turn EsiGest on** — **Accessibility** → **EsiGest** → turn on **Use
   EsiGest**.
3. **Battery: no restrictions** — on the app's battery page, choose no restrictions.
4. **Autostart** — turn it on for EsiGest, so gestures come back by themselves after a
   restart.

HyperOS likes to stop background apps to save battery — and when that happens to an
Accessibility app, its permission is switched off too. Steps 3 and 4 prevent it. *(Optional)*
In the recent apps screen, hold EsiGest's card and tap the **lock**, so "Clear all" won't
close it.

The exact names of these HyperOS screens vary by language; the Portuguese README lists the
pt-BR ones exactly as HyperOS 3 shows them.

Once everything is green, the card folds to **All set**. If HyperOS stops the service later, it
opens again by itself, showing what to redo. Finished steps keep their button to the system
screen, and a step marked with **I did it** can be unmarked.

### Step 3 — Add the Control Center shortcut *(recommended)*

On the **Control Center shortcut** card, tap **Add to Control Center**.

Why it matters: if HyperOS stops the gesture service while the button bar is hidden, you are
left with no Back and no Home, and the only way out would be restarting the phone. The Control
Center still opens with a swipe from the top of the screen, and the shortcut shows whether
gestures are running. When they are stopped, one tap on it opens EsiGest's Accessibility
page so you can turn it back on.

If the button is missing or does nothing, edit the Control Center and add the EsiGest
shortcut by hand.

There is a second, optional shortcut on the **Control Center shortcut (navigation)** card: if
the button bar ever comes back on its own (see [Common problems](#common-problems)), it opens
HyperOS's navigation-mode screen in one tap. HyperOS devices only.

### Step 4 — Turn on Circle to Search *(optional)*

1. In the app's **Circle to Search** card, turn on **Bottom edge long press = Circle to
   Search**.
2. Google must be the **digital assistant app**. The card's button opens the right screen.
3. Done: touch and hold the middle of the bottom edge. The phone vibrates and Circle to Search
   opens.

### Step 5 — Hide the button bar *(optional)*

The **Button bar** card shows whether the bar is hidden and takes you to the system screen
where you can pick gesture navigation and hide the three-button bar to reclaim the space. It unlocks only once
EsiGest is on: a hidden bar with no gestures leaves you with no way to navigate. With a
third-party launcher, the gestures that work are still EsiGest's — it's only about screen
space.

### Step 6 — ADB mode *(fully optional — read before you touch it)*

**This is not needed to use EsiGest.** Steps 1–5 already give you the whole app: working
gestures, the Control Center shortcut, everything. ADB mode is an advanced extra for anyone
who also wants the app to:

- keep the button bar hidden by itself, if the system ever brings it back;
- switch its own gestures back on by itself after a restart;
- step aside for specific apps you pick, if one objects to an accessibility service being on —
  see the **Exception apps** card, which starts **empty** and carries its own warning about
  the risks.

If you don't know what `adb`, `pm grant` or "USB debugging" mean, you can skip this step and
lose nothing from normal use. Only go on if you understand what the command below does.

**How it was tested:** on the maintainer's own phone, a Poco F8 Ultra on HyperOS, using
[Shizuku](https://shizuku.rikka.app/) (Wi-Fi debugging) and aShell as the terminal. It should
work the same way from a computer's `adb shell`. Not tested on another manufacturer.

1. In **Developer options**, turn on debugging (Wi-Fi, via Shizuku, or USB). **On Xiaomi**, also
   turn on **USB debugging (Security settings)**: without it the command below is refused.
2. Run this **once**, from a computer (`adb shell`) or an app such as aShell with Shizuku:

   ```
   pm grant io.github.victoresidoro.esigest android.permission.WRITE_SECURE_SETTINGS
   ```

   The **ADB mode** card in the app shows and copies this command. It is the only permission
   ADB mode grants; EsiGest asks for nothing more, and the command gives nothing more.
3. Open EsiGest: the card turns **Active**. You can now turn debugging and Developer options
   off again (some apps demand it). The permission should stay; if the card goes back to "Not
   set up" after a restart, run the command again.
4. For exception apps to work, also grant **usage access** (the card tells you).

**Extra commands, also optional.** The **Shortcuts through adb** card shows, ready to copy,
commands that do through adb what you would do on the Android screens: take EsiGest and your
launcher out of battery optimisation, grant usage access and allow restricted settings. **None
is required**: each item shows the normal route through the screens. The app **does not run**
these commands (it has no permission to); it only shows them and, when you come back to it,
checks what is already done and shows ✓ or "Pending". When everything is done it shows an
"Everything checked" confirmation. Restricted settings is the one item the app cannot check.

With ADB mode on, the Control Center shortcut becomes a **switch for the gestures**: off brings
the button bar back at once; on brings the gestures and the hidden bar back.

With *Switch the gestures back on by itself* on, if the service is switched off other than by
the shortcut or a pause, Android tells EsiGest at once (even with the app closed, at no battery
cost) and it switches the gestures back on. So, to turn the gestures off on purpose, use the
**Control Center shortcut**: switching off on the Accessibility screen makes EsiGest switch them
back on. If you prefer to switch off there, turn *Switch the gestures back on by itself* off first.

To undo all of this, just revoke the permission: `adb shell pm revoke io.github.victoresidoro.esigest android.permission.WRITE_SECURE_SETTINGS`. The app goes back to behaving as in steps 1–5.

---

## Getting to know the app

The home screen fits on one screen: a **search box** at the top, then **First steps** (which folds to "All set" when done), then five sections that open the cards below.

| Section | What's inside |
|---|---|
| **Gestures** | Your gestures, App switching, Circle to Search, Exception apps and fine tuning |
| **Bar and shortcuts** | Button bar and the Control Center shortcuts |
| **Alerts and app** | Alerts, language, EsiGest in Recents and Keep gestures alive |
| **ADB mode** | The permission command, its switches and the adb shortcuts |
| **Diagnostics and credits** | The service log, the version and who helped |

> 🔎 **Can't find a feature?** Type it in the search box: it ignores accents, takes several words and knows synonyms (for example "bank" leads to Exception apps). Tapping a result opens the right section and highlights the card.

| Card | What you'll find |
|---|---|
| **First steps** | What is left for gestures to work, in order and colour-coded, with a button for each system screen. Folds to "All set" when done. |
| **Control Center shortcut** | Why the shortcut matters, whether it is added, and the button to add it. |
| **Button bar** | Whether the bar is hidden, and a shortcut to Navigation mode. Unlocks only with EsiGest on. |
| **ADB mode** | Shows the one-time command that lets EsiGest look after itself, and the switches to keep the bar hidden and to bring the gestures back by itself. |
| **Shortcuts through adb** | Optional commands to copy (battery, usage access, restricted settings), each with the normal route through the screens, and a check of what is already done. |
| **Exception apps** | The list of apps, empty by default, the gestures pause for while they are open. Needs ADB mode and usage access. See the warning in the card before adding an app. Each app on the list has a **Shortcut without gestures** button that puts an icon on the home screen which switches the gestures off *before* opening the app (for apps that check the moment they open). |
| **Recents** | What swipe and hold opens: the system's Recents, quick switching (ADB mode) with adjustable animation scales, or EsiGest's own Recents, as icons or cards. |
| **App switching** | Turns on the sideways swipe along the bottom edge. Needs **usage access**. |
| **Circle to Search** | Turns on the handle long press, with an optional manual hold time instead of the system's. |
| **Your gestures** | A reminder of what each gesture does. |
| **EsiGest in Recents** | Shows or hides the EsiGest card in Recents, so clearing Recents does not end it by accident. With **Keep gestures alive** on, the app is protected even while it shows there. |
| **Keep gestures alive** | Optional, off by default. Runs EsiGest as a foreground service, which HyperOS does not end when you swipe the card away in Recents. Android requires a notification for it: it is silent and has no status bar icon, and in ADB mode it has Pause, Pause 10 min (switches back on by itself) and Switch on buttons. To hide it use **Hide notification** on the card: only it goes away and the app keeps running; turning off *all* EsiGest notifications also works, but it silences the stopped-gestures alerts too. |
| **App language** | Automatic, Português (Brasil) or English (Android 13 or newer). |
| **Gesture settings** | Widths, distances, times and vibration (light, normal or strong, with an optional extra click on firing), the length and position of the side edges and the **Animation on the edges**. **Reset to defaults** puts back only these settings and leaves the rest of the app alone. Also exports and imports the settings to a file, to keep or move to another phone. Collapsed by default so a stray tap changes nothing. |
| **Diagnostics** | Device details, the last error and the record of what the service did (pauses, restarts, releases). The **Copy log** button, at the top, copies it all to paste into a problem report — nothing leaves the phone unless you paste it. |
| **Credits** | Who made the app and where each part comes from. |
| **The shortcut itself** (in the Control Center) | Outside the app: shows whether gestures are running and opens Accessibility if not. With ADB mode it switches the gestures on and off. |

---

## Privacy

- **No internet**: the app has no network permission. Nothing leaves your phone.
- **Accessibility used only to navigate**: the service watches for touches in thin strips along
  the screen edges. It **does not read** what's on screen, your text or your keystrokes.
- **Exception apps**: only once ADB mode is set up, the service is told when a window of a
  listed app opens — just the **app name**, never its content. No other app wakes the service.
- **Usage access** is only requested if you turn on app switching or use the exception list, to
  know which app is in front.
- **Circle to Search**: once it opens, the screen is read by the **Google app** — exactly as when
  you use the handle gesture on Xiaomi's launcher. EsiGest only asks it to open.

---

## What it can't do

- **It can't turn on HyperOS's own gestures.** Those depend on permissions only the system has.
  EsiGest does the gestures itself.
- **The app open/close animation** (the app shrinking back into its icon) belongs to the system
  and only works fully with Xiaomi's launcher. With another launcher you get Android's default
  transition.
- **Circle to Search depends on Google**: it needs the Google app as the digital assistant and
  the feature enabled for your device.

---

## Common problems

| Symptom | What to do |
|---|---|
| "App not installed" | First, **turn Play Protect off just for the install** (see the warning in Step 1): on the first install it often blocks and the message gives no reason. If it came through WhatsApp, download it again from the link or through Drive. If a **test (debug)** build is installed, uninstall it first — the signature is different. |
| The Accessibility switch won't turn on | You missed **Allow restricted settings** (the first item in First steps). |
| Gestures stop on their own / Accessibility turns off | Check the battery, autostart and Lock in Recents items in First steps. If you see "This service is malfunctioning", turn EsiGest off and on again in Accessibility. |
| Gestures stop for a moment and, in ADB mode, the button bar stays hidden | You probably **swiped the EsiGest card up in Recents**, which ends the app. After that nothing in the app can run, and Android may not restart the service by itself. Avoid swiping that card, hide EsiGest from Recents with the **EsiGest in Recents** card, or turn on **Keep gestures alive**, which prevents it from ending. If the gestures do not come back, open the app or pull down the tile panel: with ADB mode the bar returns and the gestures are switched back on. Diagnostics shows in its log what happened. |
| For a few seconds no edge responds to a swipe (sometimes while watching a video or scrolling a page) | Intermittent and hard to reproduce. The suspect is a finger or palm resting on an edge (the middle of the bottom edge, where the handle is, included), and that touch gives the other edges back after half a second. It is a hypothesis that is not yet confirmed. If it happens again, open **Diagnostics**, tap **Copy log** and send the text with your report: the `resting touch` and `stuck:` lines show whether the hypothesis was right. |
| I want to be told when the gestures stop or the bar comes back | Turn on the **Alerts** card in the app (it starts off). Android 13+ asks for the notification permission right then. The alert only takes you to the screen that fixes it; actually turning things back on is still a tap from you. |
| An app closes saying an accessibility service is on | Set up **ADB mode** (Step 6) and add the app to the **Exception apps** list: EsiGest switches itself off while it is open, the button bar shows up so you can navigate, and everything returns when you leave. It is experimental and works around that app's check on purpose; read the warning in the card and that app's own terms before using it. |
| Gestures stopped and the button bar is hidden | Swipe down from the top to open the Control Center and tap the EsiGest shortcut: it opens Accessibility so you can turn it back on. With **ADB mode** and **alerts** on, the gestures-stopped notification has a **Switch back on** button that does it directly. |
| The button bar came back on its own, but gestures are still on | HyperOS switched the navigation mode by itself (common with third-party launchers). With **ADB mode** and *Keep the button bar hidden* on, EsiGest puts gestures back by itself (to change the mode by hand, turn that switch off first). Without ADB mode, tap the second Control Center shortcut (navigation) to jump straight to that screen and pick gesture navigation again. |
| Circle to Search doesn't open | Check that Google is the **digital assistant app**. The reason appears under **Diagnostics → Last failure**. |
| Each gesture seems to fire twice | AnyGest is probably still turned on. Turn it off in Accessibility or uninstall it: EsiGest is a separate app and does not replace it by itself. |
| Switching apps from Recents shows one app inside another | It comes from Xiaomi's launcher with a third-party Home. Choose **System Recents, quick switch** or **EsiGest's Recents** on the **Recents** card (see [Recents](#recents-and-third-party-launchers)). |
| A long press on the edge opens Circle to Search by accident | It only counts in the middle, over the handle. If it still gets in the way, turn off **Use the system touch and hold delay** and raise the manual time. |
| Taps near the bottom edge feel slightly slow | Expected: the app has to briefly hold each edge touch to see whether it becomes a gesture. Lowering the **Edge activation width** shrinks the affected area. |
| A gesture fires by accident or won't fire | Adjust that edge's swipe distance in **Gesture settings**. |

---

## Credits

- **Victor Eduardo ([@victoresidoro](https://github.com/VictorEsidoro))** — designed and wrote
  EsiGest.
- **[MiCTS](https://github.com/parallelcc/MiCTS)** by **parallelcc** and
  **[CTSLauncher](https://github.com/chenxiaolong/CTSLauncher)** by **chenxiaolong** — showed how
  to open Circle to Search **without root** by talking directly to Android's assistant service.
  The technique used here is theirs.
- **[Material Symbols](https://fonts.google.com/icons)** by Google (Apache 2.0 licence) — the
  thin-line icons on the app's cards.

EsiGest is free software under the **GPL-3.0**, like MiCTS and CTSLauncher.

---

## For developers

An Android project in **Kotlin + Jetpack Compose**, with gesture recognition kept in plain
Kotlin (no Android types) so it can be tested on the JVM. Building, testing and on-device
debugging are covered in [`docs/development.md`](docs/development.md); what HyperOS does and
doesn't allow about the navigation bar is in
[`docs/hyperos-navigation.md`](docs/hyperos-navigation.md); and the cause of the wrong Recents
animation with a third-party launcher, found by Victor Eduardo (@victoresidoro), is in
[`docs/hyperos-recents.md`](docs/hyperos-recents.md).

The [`apk.yaml`](.github/workflows/apk.yaml) workflow runs the tests and lint and builds the
signed release APK. On `main` it publishes the version as a Release with the `.apk` whenever
`versionName` changes. On `dev/...` branches it publishes the test version (`1.0.0-test.N`) as a
**pre-release**, with an `EsiGest-<version>.apk` file to download directly. Signing uses the
`ANDROID_KEYSTORE_B64` and `KEYSTORE_PASSWORD` secrets.

---

## License

<!-- vale off -->

EsiGest is free software: you can redistribute it and/or modify it under the terms of the GNU
General Public License as published by the Free Software Foundation, either version 3 of the
License, or (at your option) any later version.

EsiGest is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without
even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the GNU
General Public License for more details.

You should have received a copy of the GNU General Public License along with EsiGest. If
not, see https://www.gnu.org/licenses/.

Copyright (C) 2026  Victor Eduardo (@victoresidoro).
