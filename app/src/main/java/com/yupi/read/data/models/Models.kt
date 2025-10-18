package com.yupi.read.data.models

/**
 * Data models for Yupiread application
 */

data class DashboardStats(
    val totalPhotos: Int = 0,
    val totalEbooks: Int = 0,
    val readingTimeMinutes: Int = 0,
    val currentReadingStreak: Int = 0,
    val completedBooks: Int = 0,
    val favoritePhotos: Int = 0
)

data class Photo(
    val id: String,
    val uri: String,
    val title: String = "",
    val dateAdded: Long = System.currentTimeMillis(),
    val isFavorite: Boolean = false,
    val tags: List<String> = emptyList()
)

data class Ebook(
    val id: String,
    val title: String,
    val author: String = "Unknown Author",
    val coverUri: String? = null,
    val filePath: String,
    val currentPage: Int = 0,
    val totalPages: Int = 0,
    val readingProgress: Float = 0f,
    val lastReadTime: Long = 0,
    val isFavorite: Boolean = false,
    val genre: String = "General",
    val description: String = ""
)

data class UserProfile(
    val name: String = "Reader",
    val email: String = "",
    val avatarUri: String? = null,
    val memberSince: Long = System.currentTimeMillis(),
    val readingGoalMinutes: Int = 30,
    val preferences: UserPreferences = UserPreferences()
)

data class UserPreferences(
    val darkMode: Boolean = false,
    val fontSize: Int = 16,
    val lineSpacing: Float = 1.5f,
    val autoBackup: Boolean = true,
    val notificationsEnabled: Boolean = true
)

data class ReadingSession(
    val ebookId: String,
    val startTime: Long,
    val endTime: Long,
    val pagesRead: Int,
    val durationMinutes: Int
)

sealed class UiState<out T> {
    object Loading : UiState<Nothing>()
    data class Success<T>(val data: T) : UiState<T>()
    data class Error(val message: String) : UiState<Nothing>()
}
