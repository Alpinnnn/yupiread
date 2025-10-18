# Build and Run Guide

Complete instructions for building and running the Yupiread application.

## Prerequisites

### Required Software

1. **Android Studio** - Hedgehog (2023.1.1) or later
   - Download from: https://developer.android.com/studio

2. **Java Development Kit (JDK)** - Version 11 or later
   - Included with Android Studio

3. **Android SDK**
   - Minimum SDK: 24 (Android 7.0)
   - Target SDK: 36
   - Compile SDK: 36

### System Requirements

- **Windows:** 64-bit Windows 10/11
- **RAM:** Minimum 8GB (16GB recommended)
- **Disk Space:** 4GB minimum for Android Studio + SDK
- **Display:** 1280 x 800 minimum resolution

## Step-by-Step Setup

### 1. Open Project in Android Studio

```bash
# Navigate to project directory
cd C:\Users\argaa\Documents\Projects\Software\Android\Yupiread

# Open Android Studio and select "Open an Existing Project"
# Navigate to the Yupiread folder and click OK
```

### 2. Sync Gradle Dependencies

Android Studio will automatically start syncing Gradle. If not:

1. Click **File** → **Sync Project with Gradle Files**
2. Wait for sync to complete (may take 2-5 minutes on first run)
3. Check the **Build** output window for any errors

### 3. Configure Android SDK

1. Go to **File** → **Project Structure** → **SDK Location**
2. Ensure Android SDK is properly configured
3. Verify SDK Platform 36 is installed:
   - Go to **Tools** → **SDK Manager**
   - Check **Android 14.0 (API 36)** is installed
   - If not, select it and click **Apply**

### 4. Install Required SDK Components

In SDK Manager, ensure these are installed:

**SDK Platforms:**
- ✅ Android 14.0 (API 36)
- ✅ Android 7.0 (API 24) - for minimum SDK

**SDK Tools:**
- ✅ Android SDK Build-Tools
- ✅ Android Emulator
- ✅ Android SDK Platform-Tools

## Running the Application

### Option 1: Run on Emulator

#### Create an Emulator

1. Click **Tools** → **Device Manager**
2. Click **Create Device**
3. Select a device (recommended: Pixel 6)
4. Select system image: **API 36** (download if needed)
5. Click **Finish**

#### Run the App

1. Select the emulator from the device dropdown
2. Click the **Run** button (green play icon) or press `Shift + F10`
3. Wait for the emulator to start and app to install
4. App will launch automatically

### Option 2: Run on Physical Device

#### Enable Developer Options

1. On your Android device:
   - Go to **Settings** → **About Phone**
   - Tap **Build Number** 7 times
   - Developer options will be enabled

2. Enable USB Debugging:
   - Go to **Settings** → **Developer Options**
   - Enable **USB Debugging**

#### Connect and Run

1. Connect device via USB cable
2. Accept USB debugging prompt on device
3. Select your device from the device dropdown in Android Studio
4. Click **Run** button
5. App will install and launch on your device

## Build Variants

### Debug Build (Default)

```bash
# Command line build
./gradlew assembleDebug

# Output location:
# app/build/outputs/apk/debug/app-debug.apk
```

### Release Build

```bash
# Command line build
./gradlew assembleRelease

# Output location:
# app/build/outputs/apk/release/app-release-unsigned.apk
```

## Gradle Commands

### Clean Build

```bash
./gradlew clean
```

### Build Project

```bash
./gradlew build
```

### Run Tests

```bash
./gradlew test
```

### Check Dependencies

```bash
./gradlew dependencies
```

## Troubleshooting

### Issue: Gradle Sync Failed

**Error:** `Could not resolve dependencies`

**Solution:**
1. Check internet connection
2. Click **File** → **Invalidate Caches** → **Invalidate and Restart**
3. Delete `.gradle` folder in project root
4. Sync again

### Issue: Compose Compiler Error

**Error:** `Incompatible Compose versions`

**Solution:**
1. Verify `libs.versions.toml` has correct versions
2. Ensure using Compose BOM: `2024.12.01`
3. Clean and rebuild project

### Issue: SDK Not Found

**Error:** `SDK location not found`

**Solution:**
1. Create `local.properties` file in project root
2. Add: `sdk.dir=C\:\\Users\\YOUR_USERNAME\\AppData\\Local\\Android\\Sdk`
3. Replace `YOUR_USERNAME` with your actual username
4. Sync project

### Issue: Emulator Won't Start

**Solution:**
1. Check BIOS virtualization is enabled (VT-x/AMD-V)
2. Disable Hyper-V on Windows if using Intel HAXM
3. Allocate more RAM to emulator (4GB recommended)
4. Try creating a new emulator with different API level

### Issue: App Crashes on Launch

**Solution:**
1. Check Logcat for error messages
2. Verify minimum SDK version (24) is met
3. Clear app data and reinstall
4. Check for missing permissions in AndroidManifest.xml

## Project Structure Verification

Ensure these files exist:

```
Yupiread/
├── app/
│   ├── build.gradle.kts ✅
│   └── src/
│       └── main/
│           ├── AndroidManifest.xml ✅
│           └── java/com/yupi/read/
│               ├── MainActivity.kt ✅
│               ├── data/
│               │   └── models/Models.kt ✅
│               └── ui/
│                   ├── components/ ✅
│                   ├── navigation/ ✅
│                   ├── screens/ ✅
│                   ├── theme/ ✅
│                   └── viewmodels/ ✅
├── build.gradle.kts ✅
├── settings.gradle.kts ✅
├── gradle/
│   └── libs.versions.toml ✅
└── local.properties ✅
```

## Performance Tips

### For Faster Builds

1. **Enable Gradle Daemon**
   - Add to `gradle.properties`:
     ```properties
     org.gradle.daemon=true
     org.gradle.parallel=true
     org.gradle.caching=true
     ```

2. **Increase Heap Size**
   - Add to `gradle.properties`:
     ```properties
     org.gradle.jvmargs=-Xmx4096m -XX:MaxMetaspaceSize=512m
     ```

3. **Use Build Cache**
   - Already enabled in project configuration

### For Smoother Emulator

1. Use **x86_64** system images (faster than ARM)
2. Allocate **4GB RAM** to emulator
3. Enable **Hardware Acceleration** (HAXM/Hyper-V)
4. Use **Cold Boot** instead of snapshot for first launch

## Testing the Application

### Manual Testing Checklist

- [ ] Dashboard screen loads with statistics
- [ ] Navigation between all 4 screens works
- [ ] Bottom navigation highlights current screen
- [ ] Cards have smooth hover/press animations
- [ ] Buttons respond to clicks
- [ ] Progress indicators animate smoothly
- [ ] All text is readable
- [ ] No crashes or errors in Logcat

### Visual Verification

1. **Dashboard:**
   - Statistics cards display
   - Reading progress circle animates
   - Recent books carousel scrolls
   - Quick action buttons work

2. **Gallery:**
   - Photo grid displays
   - Filter chips work
   - Favorite toggle functions
   - FAB is visible

3. **Ebooks:**
   - Book list displays
   - Progress bars show correctly
   - Sections are organized
   - Favorite toggle works

4. **Profile:**
   - User info displays
   - Statistics show correctly
   - Settings items are clickable
   - Sign out button visible

## Development Workflow

### Recommended Setup

1. **Enable Auto-Import**
   - Settings → Editor → General → Auto Import
   - Check "Add unambiguous imports on the fly"

2. **Format on Save**
   - Settings → Tools → Actions on Save
   - Enable "Reformat code"

3. **Live Edit**
   - Enable Compose Live Edit for instant preview updates

### Hot Reload

Compose supports hot reload for most changes:
1. Make code changes
2. Press `Ctrl + S` to save
3. Changes appear instantly in running app

## Build Configuration

### Current Configuration

```kotlin
android {
    compileSdk = 36
    
    defaultConfig {
        applicationId = "com.yupi.read"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }
    
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    
    kotlinOptions {
        jvmTarget = "11"
    }
}
```

### Dependencies

All dependencies are managed through version catalog:
- Compose BOM: 2024.12.01
- Kotlin: 2.0.21
- Navigation: 2.8.5
- Lifecycle: 2.8.7

## Next Steps After Running

1. **Explore the App**
   - Navigate through all screens
   - Interact with components
   - Observe animations

2. **Review the Code**
   - Check design system implementation
   - Study component patterns
   - Understand navigation flow

3. **Customize**
   - Modify colors in PrimitiveTokens
   - Adjust spacing values
   - Add new features

4. **Extend**
   - Add data persistence
   - Implement image loading
   - Create new screens

## Support

### Resources

- **Documentation:** See README.md, DESIGN_SYSTEM.md, COMPONENTS.md
- **Android Docs:** https://developer.android.com/jetpack/compose
- **Material 3:** https://m3.material.io/

### Common Questions

**Q: Can I change the color scheme?**  
A: Yes! Modify colors in `PrimitiveTokens.kt`

**Q: How do I add a new screen?**  
A: Follow the guide in `IMPLEMENTATION_GUIDE.md`

**Q: Is dark mode supported?**  
A: Currently light mode only, but can be extended

**Q: Can I use this in production?**  
A: Yes! The code is production-ready. Add data persistence and backend integration.

---

**Ready to Build!** 🚀

Follow these steps and you'll have Yupiread running in minutes.

**Build Status:** ✅ Ready  
**Last Verified:** 2025-10-08  
**Platform:** Android 7.0+ (API 24+)
