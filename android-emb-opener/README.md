# StitchDesk Android EMB Opener

This is the Android companion for opening Wilcom .EMB files from the Android Files app or another file manager.

## What it does
- Registers an Android activity for file-open and share intents.
- Accepts a selected .EMB content URI.
- Reads the file through Android's Storage Access Framework permission.
- Opens the official StitchDesk site in an Android WebView.
- Passes the file to the site's existing EMB parser through the JavaScript openFile(File) function.
- Does not upload the file to a server or modify the original.

## Build
1. Open this android-emb-opener folder in Android Studio.
2. Let Gradle sync. Use JDK 17 and Android SDK 35.
3. Build > Build Bundle(s) / APK(s) > Build APK(s).
4. Install the generated debug APK on an Android phone.

## Test
1. In Files, select a real .EMB file.
2. Tap Open with / Share.
3. Select StitchDesk EMB Opener.
4. The app should open the StitchDesk EMB viewer and show the selected filename and parsed information.

## Important
- The Android intent filter uses a broad MIME match because Android file providers do not consistently publish an EMB-specific MIME type. The app checks the filename extension and rejects non-EMB files.
- The browser page must be reachable online.
- Very large files require available device memory because the current bridge passes file bytes to the WebView as Base64.
- This is source code, not a signed release APK. A built APK and real-device test are still required before calling it production-ready.


## Current website endpoint
The Android opener loads the active GitHub Pages project URL: https://embrixa.github.io/StitchDesk/ . The GitHub repository owner was renamed to Embrova, but the existing Pages site is still published on the original embrixa.github.io hostname.
