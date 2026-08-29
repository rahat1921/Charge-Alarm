# Charge Alarm

A small Android app that watches your battery level in the background and
fires a loud, high-priority notification (sound + vibration) once the phone
reaches your chosen charge threshold while plugged in — default 90%.

**What it does NOT do:** stop charging. No regular Android app can do that on
a stock, non-rooted MIUI phone — only a root-level tool (or an OEM-provided
toggle, which the Poco X3 NFC's stock ROM doesn't have) can control the
charging circuit itself. This app is the "alarm," not the "cutoff."

## How to build the APK (takes ~5 minutes)

1. Install [Android Studio](https://developer.android.com/studio) if you
   don't have it (free, official Google download).
2. Open Android Studio → **Open** → select this `ChargeAlarm` folder.
3. Let Gradle sync finish (progress bar at the bottom; first sync can take a
   few minutes as it downloads build tools).
4. Go to **Build → Build App Bundle(s) / APK(s) → Build APK(s)**.
5. When it finishes, click **locate** in the notification popup, or find the
   APK at `app/build/outputs/apk/debug/app-debug.apk`.
6. Copy that file to your phone (USB, or upload to Drive and download on
   phone) and tap it to install. MIUI will ask you to allow "install from
   this source" once — that's normal for any non-Play-Store APK, including
   this one.

## After installing

1. Open the app, drag the slider to your preferred percentage (default 90),
   tap **Start monitoring**.
2. Go to **Settings → Apps → Manage apps → Charge Alarm** and:
   - Set **Battery saver → No restrictions**
   - Enable **Autostart**
   This is required — MIUI kills background services aggressively by
   default, and without this the alarm won't fire while your screen is off.
3. Plug in your charger. When the battery hits your threshold, you'll get a
   loud notification telling you to unplug.

## Why this is safe to build and install

- You can read every line of source in `app/src/main/java/com/rahat/chargealarm/`
  before building — there are only two Kotlin files
  (`MainActivity.kt`, `BatteryMonitorService.kt`).
- It only uses standard Android permissions: posting a notification, running
  a foreground service, and reading battery broadcasts (a public system
  broadcast, not a special/private API).
- It does not request internet access, storage, contacts, location, or any
  other sensitive permission — check `AndroidManifest.xml`, the permission
  list is short and matches exactly what's described above.
- Because you build it yourself in Android Studio, the APK is signed with
  your own local debug key — there's no third-party binary to trust.
