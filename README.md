# AppLock — book-QR app locker

Locks the apps you choose. Opening a locked app pops a camera screen that only
unlocks (for a duration you set, e.g. 7 minutes) when it scans a QR code you
stick inside a real book.

## How to build & install (one-time setup, ~10 minutes)

1. Install **Android Studio** (free, from developer.android.com) if you don't
   have it.
2. Open Android Studio → **Open** → select this `AppLock` folder.
3. Let it sync (first time it downloads Gradle/dependencies — needs internet,
   takes a few minutes).
4. Plug your Android phone into your computer via USB, enable
   **Developer Options → USB Debugging** on the phone (Settings → About
   phone → tap "Build number" 7 times, then Settings → Developer options →
   USB debugging).
5. In Android Studio, pick your phone from the device dropdown and hit
   **Run ▶**. The app installs directly onto your phone.

   (Alternative: Build → Build Bundle(s)/APK(s) → Build APK(s), then copy the
   generated `app-debug.apk` to your phone and install it manually if you'd
   rather not use a USB cable each time.)

## How to set it up on your phone

1. Open **AppLock**.
2. Tap **Enable Accessibility Permission** → find "AppLock" in the list →
   turn it on. (This is what lets it detect when a locked app opens. It only
   reads which app is in the foreground — nothing else.)
3. Tap **Save Secret / Generate QR** (leave the text box blank to
   auto-generate a random code, or type your own). A QR image appears.
4. Screenshot that QR code, print it (or just keep the screenshot somewhere
   you can pull up quickly), and stick/tape it inside your chosen book.
5. Set your **unlock duration** in minutes (5–10, or whatever you like) and
   tap Save.
6. Scroll down, check the boxes for the apps you want locked, tap
   **Save Locked Apps**.

Done. Now opening any of those apps shows the lock screen until you scan the
QR in your book.

## Notes / limitations

- Needs Accessibility permission — Android will show a generic warning about
  this being a powerful permission; that's normal for any app-locker, it's
  just how Android lets an app see which app is in the foreground.
- Works fully offline after install — no servers, no accounts, your secret
  never leaves the phone.
- If you ever lose the QR, just open AppLock and generate a new one (this
  immediately replaces the old code).
- The camera only needs a clear, well-lit shot of the QR — doesn't need to be
  perfectly framed.
