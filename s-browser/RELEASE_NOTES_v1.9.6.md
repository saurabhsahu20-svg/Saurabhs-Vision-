# Grifly v1.9.6 — Student Reading & Browser Reliability

This update is based on the most recent v1.9.5-beta code. **No browser feature removed**.

### New features
- Reading text zoom from 80% to 200%, remembered across tabs and future sessions. Some pages override browser text sizes.
- Recently closed tabs: saves up to eight valid HTTP(S) links locally, lets a user reopen them, and clears them when clearing browsing data. It respects Study Focus and the eight-open-tab limit.
- Bookmarks and History search locally by webpage title or URL (no search history sent to another app); renders up to 60 results for responsiveness.
- Print / Save webpage as PDF via Android's standard Print UI (requires a loaded webpage and a compatible Android print destination).
- Copy current link and Reload page shortcuts.

### Retained
- 140 Class 10/12 offline model paper library and native PDF reader.
- Chhattisgarh, India, and world map downloads.
- News, daily assembly, dictionary, jobs, city updates, focus mode, user-choice update checks, bookmarks and tabs.
- Rainbow Grifly branding and existing Android application ID for update compatibility.

### Build
Workflow produces `Grifly_v1.9.6_Reading_Tabs_PDF_Upgrade.apk` in the `Grifly-v1.9.6-APK` artifact. The signing identity must match the APK currently installed on the phone for Android to update in place; CI may produce a different debug certificate when stable signing credentials are unavailable.
