# Suyziss Network

Android network diagnostics application built with Kotlin and Jetpack Compose.

## Initial foundation

- Android application module with release application ID: com.suyziss.network.
- Kotlin, Compose, Material 3 and Gradle Version Catalog.
- Hilt dependency injection.
- Domain, data, presentation and design-system separation.
- Five-section navigation: Home, Test, Network, Statistics and Settings.
- AMOLED and light color schemes.
- Live active-network state from Android ConnectivityManager.
- Minimal network permissions only.

The initial dashboard reads actual system connectivity state. It does not fabricate speed, latency or signal measurements.

## Development status

The initial project foundation and live connectivity overview are committed. The Speed Test engine, Wi-Fi radio metrics, mobile radio details, DNS tools, diagnostics, Room history, export and settings are not yet complete. They must be implemented and tested as real features before this application can be considered production-ready.

## Requirements

- JDK 17
- Android SDK 36
- Android Gradle Plugin 8.13.1

## Build

After a Gradle 8.13 wrapper is added or Gradle 8.13 is installed locally, run:

    gradle :app:assembleDebug

Debug application ID: com.suyziss.network.debug
Release application ID: com.suyziss.network

## Permissions

The current manifest requests INTERNET, ACCESS_NETWORK_STATE and ACCESS_WIFI_STATE only. Runtime location and phone-state permissions are intentionally not requested at this stage.
