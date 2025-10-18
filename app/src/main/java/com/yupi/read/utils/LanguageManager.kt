package com.yupi.read.utils

import android.app.Activity
import android.content.Context
import android.util.Log
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat

/**
 * Language Manager
 * Handles app localization and language switching
 * 
 * Uses AppCompatDelegate.setApplicationLocales() which automatically:
 * - Stores the locale preference (via autoStoreLocales in AndroidManifest)
 * - Recreates the activity to apply changes
 * - Works on Android 13+ (system settings) and Android 12 and lower (in-app)
 */
object LanguageManager {
    
    private const val TAG = "LanguageManager"
    
    const val LANGUAGE_ENGLISH = "en"
    const val LANGUAGE_INDONESIAN = "in"  // ISO 639-1: "in" for Indonesian (Android uses old code)
    
    /**
     * Get currently selected language
     * Returns the app's current locale or default to English
     */
    fun getLanguage(context: Context): String {
        val appLocales = AppCompatDelegate.getApplicationLocales()
        val language = if (appLocales.isEmpty) {
            LANGUAGE_ENGLISH
        } else {
            appLocales[0]?.language ?: LANGUAGE_ENGLISH
        }
        Log.d(TAG, "getLanguage() = $language, appLocales = $appLocales")
        return language
    }
    
    /**
     * Set app language
     * This will automatically recreate the activity and persist the preference
     */
    fun setLanguage(context: Context, languageCode: String) {
        Log.d(TAG, "setLanguage() called with: $languageCode")
        val localeList = LocaleListCompat.forLanguageTags(languageCode)
        Log.d(TAG, "Created LocaleList: $localeList")
        
        AppCompatDelegate.setApplicationLocales(localeList)
        Log.d(TAG, "AppCompatDelegate.setApplicationLocales() called")
        
        // Force recreate if context is Activity
        if (context is Activity) {
            Log.d(TAG, "Forcing activity recreate")
            context.recreate()
        }
    }
    
    /**
     * Get language display name
     */
    fun getLanguageName(languageCode: String): String {
        return when (languageCode) {
            LANGUAGE_ENGLISH -> "English"
            LANGUAGE_INDONESIAN -> "Indonesia"
            else -> "English"
        }
    }
    
    /**
     * Get available languages
     */
    fun getAvailableLanguages(): List<Language> {
        return listOf(
            Language(LANGUAGE_ENGLISH, "English", "🇬🇧"),
            Language(LANGUAGE_INDONESIAN, "Indonesia", "🇮🇩")
        )
    }
}

data class Language(
    val code: String,
    val name: String,
    val flag: String
)
