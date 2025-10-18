package com.yupi.read.ui.viewmodels

import android.app.Activity
import android.net.Uri
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.IntentSenderRequest
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.yupi.read.data.models.Photo
import com.yupi.read.data.repository.PhotoRepository
import com.yupi.read.utils.DocumentScannerManager
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

/**
 * GalleryViewModel
 * 
 * Manages gallery state and document scanning operations.
 * 
 * Features:
 * - Photo list management with filtering
 * - Document scanner integration
 * - Favorite management
 * - Error handling
 * - Loading states
 */
class GalleryViewModel(
    private val photoRepository: PhotoRepository,
    private val documentScannerManager: DocumentScannerManager
) : ViewModel() {
    
    // UI State
    private val _uiState = MutableStateFlow<GalleryUiState>(GalleryUiState.Loading)
    val uiState: StateFlow<GalleryUiState> = _uiState.asStateFlow()
    
    // Photos from repository
    private val _photos = MutableStateFlow<List<Photo>>(emptyList())
    val photos: StateFlow<List<Photo>> = _photos.asStateFlow()
    
    // Selected filter
    private val _selectedFilter = MutableStateFlow(PhotoFilter.All)
    val selectedFilter: StateFlow<PhotoFilter> = _selectedFilter.asStateFlow()
    
    // Filtered photos based on selected filter
    val filteredPhotos: StateFlow<List<Photo>> = combine(
        _photos,
        _selectedFilter
    ) { photos, filter ->
        when (filter) {
            PhotoFilter.All -> photos
            PhotoFilter.Favorites -> photos.filter { it.isFavorite }
            PhotoFilter.Recent -> photoRepository.getRecentPhotos()
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )
    
    // Scanning state
    private val _isScanning = MutableStateFlow(false)
    val isScanning: StateFlow<Boolean> = _isScanning.asStateFlow()
    
    // Error message
    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()
    
    init {
        loadPhotos()
    }
    
    /**
     * Load photos from repository
     */
    private fun loadPhotos() {
        viewModelScope.launch {
            try {
                _uiState.value = GalleryUiState.Loading
                
                photoRepository.photos.collect { photoList ->
                    _photos.value = photoList
                    _uiState.value = if (photoList.isEmpty()) {
                        GalleryUiState.Empty
                    } else {
                        GalleryUiState.Success(photoList)
                    }
                }
            } catch (e: Exception) {
                _uiState.value = GalleryUiState.Error(e.message ?: "Failed to load photos")
            }
        }
    }
    
    /**
     * Start document scanning
     */
    fun startDocumentScanning(
        activity: Activity,
        launcher: ActivityResultLauncher<IntentSenderRequest>
    ) {
        if (!documentScannerManager.isDeviceSupported()) {
            _errorMessage.value = "Document scanning is not supported on this device"
            return
        }
        
        _isScanning.value = true
        
        documentScannerManager.startScanning(
            activity = activity,
            launcher = launcher,
            onError = { exception ->
                _isScanning.value = false
                _errorMessage.value = exception.message ?: "Failed to start scanner"
            }
        )
    }
    
    /**
     * Handle scan result
     */
    fun handleScanResult(imageUris: List<Uri>, title: String = "Scanned Document") {
        viewModelScope.launch {
            try {
                _isScanning.value = true
                
                val result = photoRepository.saveScannedPhotos(imageUris, title)
                
                result.onSuccess { savedPhotos ->
                    _isScanning.value = false
                    // Photos will be automatically updated through the repository flow
                }.onFailure { exception ->
                    _isScanning.value = false
                    _errorMessage.value = exception.message ?: "Failed to save photos"
                }
            } catch (e: Exception) {
                _isScanning.value = false
                _errorMessage.value = e.message ?: "An error occurred"
            }
        }
    }
    
    /**
     * Toggle favorite status
     */
    fun toggleFavorite(photoId: String) {
        viewModelScope.launch {
            try {
                photoRepository.toggleFavorite(photoId)
            } catch (e: Exception) {
                _errorMessage.value = "Failed to update favorite status"
            }
        }
    }
    
    /**
     * Delete photo
     */
    fun deletePhoto(photoId: String) {
        viewModelScope.launch {
            try {
                val result = photoRepository.deletePhoto(photoId)
                result.onFailure { exception ->
                    _errorMessage.value = exception.message ?: "Failed to delete photo"
                }
            } catch (e: Exception) {
                _errorMessage.value = "Failed to delete photo"
            }
        }
    }
    
    /**
     * Update photo title
     */
    fun updatePhotoTitle(photoId: String, newTitle: String) {
        viewModelScope.launch {
            try {
                photoRepository.updatePhotoTitle(photoId, newTitle)
            } catch (e: Exception) {
                _errorMessage.value = "Failed to update title"
            }
        }
    }
    
    /**
     * Update photo details (title and tags)
     */
    fun updatePhotoDetails(photoId: String, title: String, tags: List<String>) {
        viewModelScope.launch {
            try {
                photoRepository.updatePhotoDetails(photoId, title, tags)
            } catch (e: Exception) {
                _errorMessage.value = "Failed to update photo details"
            }
        }
    }
    
    /**
     * Get all available tags from all photos
     */
    fun getAllTags(): List<String> {
        return photoRepository.getAllTags()
    }
    
    /**
     * Change filter
     */
    fun setFilter(filter: PhotoFilter) {
        _selectedFilter.value = filter
    }
    
    /**
     * Clear error message
     */
    fun clearError() {
        _errorMessage.value = null
    }
    
    /**
     * Reset scanning state (called when user cancels or scan fails)
     */
    fun resetScanningState() {
        _isScanning.value = false
    }
    
    /**
     * Get photo URI for display
     */
    fun getPhotoUri(photo: Photo): Uri {
        return photoRepository.getPhotoUri(photo)
    }
    
    /**
     * Get storage statistics
     */
    fun getStorageStats(): PhotoRepository.StorageStats {
        return photoRepository.getStorageStats()
    }
    
    /**
     * Get photo by ID
     */
    fun getPhotoById(photoId: String): Photo? {
        return _photos.value.find { it.id == photoId }
    }
    
    override fun onCleared() {
        super.onCleared()
        documentScannerManager.release()
    }
}

/**
 * Gallery UI State
 */
sealed class GalleryUiState {
    object Loading : GalleryUiState()
    object Empty : GalleryUiState()
    data class Success(val photos: List<Photo>) : GalleryUiState()
    data class Error(val message: String) : GalleryUiState()
}

/**
 * Photo Filter Options
 */
enum class PhotoFilter {
    All, Favorites, Recent
}

/**
 * ViewModelFactory for GalleryViewModel
 */
class GalleryViewModelFactory(
    private val photoRepository: PhotoRepository,
    private val documentScannerManager: DocumentScannerManager
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(GalleryViewModel::class.java)) {
            return GalleryViewModel(photoRepository, documentScannerManager) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
