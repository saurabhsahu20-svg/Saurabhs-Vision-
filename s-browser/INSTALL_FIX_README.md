# Grifly 1.9.6 Fresh Install Fix

An APK with the same application ID but a different signing certificate cannot update the installed Android application. APK files from 1.8.0, 1.8.4 and 1.9.6 had different APK v2 signing certificate fingerprints. No arbitrary rebuild can make a new certificate match the missing older private key.

This repository includes a separate `installFix` Gradle build type whose applicationId is `com.saurabhsvision.sbrowser.fresh`, while regular Grifly keeps `com.saurabhsvision.sbrowser`. The home screen labels are different so both icons are distinguishable. No changes to original browser features or maps, offline PDF reader, saved data, or app behavior. The Fresh edition can be installed next to the original **without uninstalling or deleting its data**.

**Data note:** Android isolates application storage by package name. Existing bookmarks, history, notes, and locally imported PDF files stay in the original app and do not automatically appear in Fresh.

**Future signing:** To update Fresh over itself reliably, configure an owner-controlled persistent signing key using GitHub Actions secrets named `GRIFLY_SIGNING_KEYSTORE_BASE64`, `GRIFLY_SIGNING_STORE_PASSWORD`, `GRIFLY_SIGNING_KEY_ALIAS`, `GRIFLY_SIGNING_KEY_PASSWORD` **before the first installation of that signing identity**. Otherwise CI generates different debug keys on different runners and future upgrades may fail. Do not publish signing keys in this public repository.

Install from GitHub release `grifly-v1.9.6-fresh-install-fix`. Android may require enabling "Install unknown apps" for the app used to download/open the APK. An Android device test is not available in GitHub CI.
