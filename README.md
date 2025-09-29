# Expo Brownfield App

Simple React Native app that switches between native Android activity and React Native screen.

## How it works

- App starts with native activity
- Click "Switch to React Native" → goes to React Native screen
- Click "Switch to Native Activity" → goes back to native activity

## Setup

```bash
yarn install
```

## Build & Run

```bash
# Start Metro bundler
yarn start

# Local build
cd android && ./gradlew installDebug

# EAS build
eas build --platform android --profile preview
```

## Project Structure

- `MainActivity.kt` - Entry point with routing logic
- `NativeActivity.kt` - Native activity with switch button
- `ActivitySwitcherModule.kt` - Native module for React Native switching
- `App.tsx` - React Native component with switch button

## EAS Build Profiles

- `development` - Internal distribution
- `preview` - APK for testing
- `production` - AAB for Play Store

---

**Project**: https://expo.dev/accounts/dawidmatyjasikswm/projects/expo-brownfield
