# Localization Guide

## Overview

Yupiread mendukung multi-bahasa dengan sistem localization lengkap. Pengguna dapat mengubah bahasa aplikasi antara **English** dan **Indonesian**.

## Bahasa yang Didukung

- 🇬🇧 **English** (Default)
- 🇮🇩 **Indonesian**

## Struktur File

```
app/src/main/res/
├── values/
│   └── strings.xml          # English (default)
└── values-id/
    └── strings.xml          # Indonesian
```

## Cara Menggunakan

### 1. Mengubah Bahasa dari Aplikasi

1. Buka aplikasi Yupiread
2. Navigasi ke **Profile** tab
3. Pilih **Language** / **Bahasa**
4. Pilih bahasa yang diinginkan:
   - English 🇬🇧
   - Indonesia 🇮🇩
5. Aplikasi akan otomatis menerapkan bahasa baru

### 2. Menggunakan String Resources di Code

```kotlin
// Di Composable
Text(text = stringResource(R.string.dashboard_title))

// Di Activity/Fragment
getString(R.string.dashboard_title)
```

### 3. String dengan Parameter

```kotlin
// Definisi di strings.xml
<string name="ebook_page_of">Page %1$d of %2$d</string>

// Penggunaan
stringResource(R.string.ebook_page_of, currentPage, totalPages)
```

## Language Manager

### API

```kotlin
// Get current language
val currentLang = LanguageManager.getLanguage(context)

// Set language
LanguageManager.setLanguage(context, LanguageManager.LANGUAGE_ENGLISH)
LanguageManager.setLanguage(context, LanguageManager.LANGUAGE_INDONESIAN)

// Get language display name
val name = LanguageManager.getLanguageName(languageCode)

// Get available languages
val languages = LanguageManager.getAvailableLanguages()
```

## String Resources Categories

### Navigation (nav_*)
- Dashboard, Gallery, Books, Profile

### Dashboard (dashboard_*)
- Welcome messages, statistics, actions

### Gallery (gallery_*)
- Photo management, filters

### Ebook (ebook_*)
- Book library, reading progress

### Profile (profile_*)
- User settings, statistics, preferences

### Language (language_*)
- Language selection

### Common (common strings)
- Buttons, actions, states

### Accessibility (cd_*)
- Content descriptions for screen readers

## Menambahkan Bahasa Baru

### 1. Buat Folder Resource

```bash
app/src/main/res/values-[language_code]/
```

Contoh:
- `values-es` untuk Spanish
- `values-fr` untuk French
- `values-ja` untuk Japanese

### 2. Copy strings.xml

Copy file `values/strings.xml` ke folder baru dan terjemahkan semua string.

### 3. Update LanguageManager

```kotlin
// Tambahkan konstanta
const val LANGUAGE_SPANISH = "es"

// Update getLanguageName()
fun getLanguageName(languageCode: String): String {
    return when (languageCode) {
        LANGUAGE_ENGLISH -> "English"
        LANGUAGE_INDONESIAN -> "Indonesia"
        LANGUAGE_SPANISH -> "Español"  // Tambahkan ini
        else -> "English"
    }
}

// Update getAvailableLanguages()
fun getAvailableLanguages(): List<Language> {
    return listOf(
        Language(LANGUAGE_ENGLISH, "English", "🇬🇧"),
        Language(LANGUAGE_INDONESIAN, "Indonesia", "🇮🇩"),
        Language(LANGUAGE_SPANISH, "Español", "🇪🇸")  // Tambahkan ini
    )
}
```

## Best Practices

### 1. Selalu Gunakan String Resources

❌ **Jangan:**
```kotlin
Text("Dashboard")
```

✅ **Lakukan:**
```kotlin
Text(stringResource(R.string.dashboard_title))
```

### 2. Gunakan Placeholder untuk Dynamic Content

```xml
<!-- English -->
<string name="profile_minutes_per_day">%d minutes per day</string>

<!-- Indonesian -->
<string name="profile_minutes_per_day">%d menit per hari</string>
```

### 3. Perhatikan Panjang Text

Beberapa bahasa memiliki text yang lebih panjang. Pastikan UI dapat menampung variasi panjang text.

### 4. Test Semua Bahasa

Selalu test aplikasi di semua bahasa yang didukung untuk memastikan:
- Layout tidak rusak
- Text tidak terpotong
- Semua string sudah diterjemahkan

## Accessibility

Semua content descriptions (cd_*) juga diterjemahkan untuk mendukung screen readers dalam berbagai bahasa.

```kotlin
YupiIconButton(
    onClick = onBack,
    contentDescription = stringResource(R.string.cd_back)
) {
    Icon(Icons.Default.ArrowBack, null)
}
```

## Persistence

Pilihan bahasa disimpan menggunakan SharedPreferences dan akan bertahan setelah aplikasi ditutup.

```kotlin
// Lokasi: LanguageManager
private const val PREF_NAME = "language_prefs"
private const val KEY_LANGUAGE = "selected_language"
```

## Technical Implementation

### Hybrid Approach

Menggunakan kombinasi `AppCompatDelegate` dan `attachBaseContext()`:

```kotlin
// In MainActivity
override fun attachBaseContext(newBase: Context) {
    val context = LanguageManager.applyLocale(newBase)
    super.attachBaseContext(context)
}

// In LanguageManager
fun setLanguage(context: Context, languageCode: String) {
    val localeList = LocaleListCompat.forLanguageTags(languageCode)
    AppCompatDelegate.setApplicationLocales(localeList)
    if (context is Activity) {
        context.recreate()
    }
}
```

Ini memastikan:
- Bahasa diterapkan ke seluruh aplikasi secara konsisten
- Locale diterapkan sebelum Activity dibuat
- Activity di-recreate untuk menerapkan perubahan
- Bahasa persisten across app restarts

---

**Version:** 1.0.0  
**Last Updated:** 2025-10-08  
**Supported Languages:** 2 (English, Indonesian)
