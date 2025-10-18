package com.yupi.read.utils

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Theme Manager
 * Handles dark/light theme preferences using DataStore
 */

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "theme_preferences")

object ThemeManager {
    
    private val DARK_MODE_KEY = booleanPreferencesKey("dark_mode")
    
    /**
     * Get dark mode preference as Flow
     */
    fun isDarkMode(context: Context): Flow<Boolean> {
        return context.dataStore.data.map { preferences ->
            preferences[DARK_MODE_KEY] ?: false // Default to light mode
        }
    }
    
    /**
     * Toggle dark mode
     */
    suspend fun toggleDarkMode(context: Context) {
        context.dataStore.edit { preferences ->
            val currentMode = preferences[DARK_MODE_KEY] ?: false
            preferences[DARK_MODE_KEY] = !currentMode
        }
    }
    
    /**
     * Set dark mode explicitly
     */
    suspend fun setDarkMode(context: Context, enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[DARK_MODE_KEY] = enabled
        }
    }
}
