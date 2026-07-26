# AppLock

AppLock is an Android app that lets you protect selected apps with a QR-code-based unlock system. Instead of using a standard password or PIN, you place a secret QR code inside a book or notebook and scan it from the phone camera when you want to open a locked app.

## What the app does

When you enable AppLock and choose apps to protect, the app watches for those apps to be opened. If a locked app is launched, AppLock intercepts it and shows a lock screen that requires a QR scan to continue.

The flow is:

1. You generate or enter a secret value.
2. AppLock turns that secret into a QR code.
3. You print or save that QR code and place it somewhere physical, such as inside a book.
4. When a protected app is launched, AppLock opens a camera view.
5. Scanning the correct QR code unlocks that app for a set amount of time.

## Main features

- Lock selected apps from a list of installed apps
- Generate a custom or random secret and display it as a QR code
- Use the phone camera to scan the QR code and unlock temporarily
- Set an unlock duration in minutes
- Keep everything local on the device with no server or account required

## How it works internally

The app combines three pieces:

- An Accessibility Service that detects when a chosen app is opened
- A lock screen activity that opens the camera and scans for a QR code
- Shared preferences that store the secret, lock list, unlock duration, and temporary unlock timers

## Requirements

- Android device with a camera
- Accessibility permission enabled for AppLock
- Camera permission granted
- Android 8.0+ (minimum SDK 26)

## Build and install

1. Install Android Studio from the official Android developer site.
2. Open Android Studio and choose Open, then select the AppLock project folder.
3. Let Gradle sync complete.
4. Connect an Android phone via USB and enable USB debugging.
5. Select the device in Android Studio and click Run.

You can also build an APK from Build → Build Bundle(s)/APK(s) → Build APK(s) if you want to install it manually.

## Setup on your phone

1. Open AppLock.
2. Tap Enable Accessibility Permission and turn on AppLock in the Accessibility settings.
3. Generate a secret or enter your own text. AppLock will show it as a QR code.
4. Save a screenshot or printout of the QR code and place it in a book or notebook.
5. Set an unlock duration in minutes.
6. Select the apps you want to lock and save the list.

After that, opening any protected app will bring up the lock screen until the QR code is scanned successfully.

## Notes and limitations

- The app needs Accessibility permission because it must detect when a protected app is opened.
- Android will show a warning about this permission; that is normal for an app locker.
- The QR code is only checked locally on the phone.
- If you lose the QR code, generate a new one from the app.
- The camera scan works best with a clear, bright image of the QR code.

## Project structure

- app/src/main/java/com/personal/applock: core app logic for the main screen, lock screen, accessibility service, and preferences
- app/src/main/res/layout: the main UI and lock-screen layouts
- app/src/main/AndroidManifest.xml: app permissions, activities, and accessibility service registration
