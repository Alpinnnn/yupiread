package com.yupi.read.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yupi.read.data.models.DashboardStats
import com.yupi.read.data.models.Ebook
import com.yupi.read.data.models.UiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel for Dashboard screen
 */
class DashboardViewModel : ViewModel() {
    
    private val _statsState = MutableStateFlow<UiState<DashboardStats>>(UiState.Loading)
    val statsState: StateFlow<UiState<DashboardStats>> = _statsState.asStateFlow()
    
    private val _recentBooks = MutableStateFlow<List<Ebook>>(emptyList())
    val recentBooks: StateFlow<List<Ebook>> = _recentBooks.asStateFlow()
    
    init {
        loadDashboardData()
    }
    
    private fun loadDashboardData() {
        viewModelScope.launch {
            _statsState.value = UiState.Loading
            
            // Simulate data loading
            delay(500)
            
            // Mock data
            val stats = DashboardStats(
                totalPhotos = 247,
                totalEbooks = 18,
                readingTimeMinutes = 342,
                currentReadingStreak = 7,
                completedBooks = 12,
                favoritePhotos = 45
            )
            
            val recentEbooks = listOf(
                Ebook(
                    id = "1",
                    title = "The Art of Reading",
                    author = "Jane Smith",
                    filePath = "/storage/books/art_of_reading.epub",
                    totalPages = 320,
                    currentPage = 145,
                    readingProgress = 0.45f,
                    genre = "Self-Help",
                    description = "A comprehensive guide to mindful reading"
                ),
                Ebook(
                    id = "2",
                    title = "Digital Minimalism",
                    author = "Cal Newport",
                    filePath = "/storage/books/digital_minimalism.epub",
                    totalPages = 280,
                    currentPage = 89,
                    readingProgress = 0.32f,
                    genre = "Technology",
                    description = "Choosing a focused life in a noisy world"
                ),
                Ebook(
                    id = "3",
                    title = "Atomic Habits",
                    author = "James Clear",
                    filePath = "/storage/books/atomic_habits.epub",
                    totalPages = 320,
                    currentPage = 256,
                    readingProgress = 0.80f,
                    genre = "Self-Help",
                    description = "An easy & proven way to build good habits"
                )
            )
            
            _statsState.value = UiState.Success(stats)
            _recentBooks.value = recentEbooks
        }
    }
    
    fun refreshDashboard() {
        loadDashboardData()
    }
}
