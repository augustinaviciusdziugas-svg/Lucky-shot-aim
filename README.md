# Lucky Shot Aim

Android prototype: transparent aiming guide overlay for billiards games.

## Build
GitHub Actions builds a debug APK. Open Actions → Build Lucky Shot Aim APK → Run workflow (or push a commit), then download the `LuckyShotAim-debug-apk` artifact.

## Current limitations
The overlay draws six fixed guide rays and a center marker. It does not detect the table, pockets, cue ball, or calculate a real shot trajectory. Positioning is a first prototype and may need calibration for the game/device.