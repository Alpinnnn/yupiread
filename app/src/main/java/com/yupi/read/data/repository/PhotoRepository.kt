package com.yupi.read.data.repository

import android.content.Context
import android.net.Uri
import androidx.core.content.FileProvider
import com.yupi.read.data.models.Photo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.util.UUID

/**
 * PhotoRepository
 * 
 * Manages photo storage and retrieval operations.
 * 
 * Features:
 * - Save scanned documents to internal storage
 * - Retrieve photos with metadata
 * - Filter by favorites and date
 * - Delete photos
 * - Update photo metadata
 * 
 * Best Practices:
 * - Uses internal storage for privacy
 * - Coroutines for async operations
 * - StateFlow for reactive updates
 * - Proper file management and cleanup
 */
class PhotoRepository(private val context: Context) {
    
    private val _photos = MutableStateFlow<List<Photo>>(emptyList())
    val photos: Flow<List<Photo>> = _photos.asStateFlow()
    
    private val photosDir: File by lazy {
        File(context.filesDir, "photos").apply {
            if (!exists()) mkdirs()
        }
    }
    
    init {
        loadPhotos()
    }
    
    /**
     * Save scanned document images to storage
     * 
     * @param imageUris List of URIs from document scanner
     * @param title Optional title for the photo set
     * @return List of saved Photo objects
     */
    suspend fun saveScannedPhotos(
        imageUris: List<Uri>,
        title: String = "Scanned Document"
    ): Result<List<Photo>> = withContext(Dispatchers.IO) {
        try {
            val savedPhotos = mutableListOf<Photo>()
            
            imageUris.forEachIndexed { index, uri ->
                val photoId = UUID.randomUUID().toString()
                val fileName = "${photoId}.jpg"
                val photoFile = File(photosDir, fileName)
                
                // Copy file from URI to internal storage
                context.contentResolver.openInputStream(uri)?.use { input ->
                    FileOutputStream(photoFile).use { output ->
                        input.copyTo(output)
                    }
                }
                
                val photoTitle = if (imageUris.size > 1) {
                    "$title - Page ${index + 1}"
                } else {
                    title
                }
                
                val photo = Photo(
                    id = photoId,
                    uri = photoFile.absolutePath,
                    title = photoTitle,
                    dateAdded = System.currentTimeMillis(),
                    isFavorite = false,
                    tags = listOf("scanned")
                )
                
                savedPhotos.add(photo)
            }
            
            // Update photos list
            _photos.update { currentPhotos ->
                (currentPhotos + savedPhotos).sortedByDescending { it.dateAdded }
            }
            
            Result.success(savedPhotos)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Get all photos
     */
    fun getAllPhotos(): List<Photo> {
        return _photos.value
    }
    
    /**
     * Get favorite photos
     */
    fun getFavoritePhotos(): List<Photo> {
        return _photos.value.filter { it.isFavorite }
    }
    
    /**
     * Get recent photos (last 30 days)
     */
    fun getRecentPhotos(): List<Photo> {
        val thirtyDaysAgo = System.currentTimeMillis() - (30 * 24 * 60 * 60 * 1000L)
        return _photos.value.filter { it.dateAdded >= thirtyDaysAgo }
            .sortedByDescending { it.dateAdded }
    }
    
    /**
     * Toggle favorite status
     */
    suspend fun toggleFavorite(photoId: String) = withContext(Dispatchers.IO) {
        _photos.update { currentPhotos ->
            currentPhotos.map { photo ->
                if (photo.id == photoId) {
                    photo.copy(isFavorite = !photo.isFavorite)
                } else {
                    photo
                }
            }
        }
    }
    
    /**
     * Update photo title
     */
    suspend fun updatePhotoTitle(photoId: String, newTitle: String) = withContext(Dispatchers.IO) {
        _photos.update { currentPhotos ->
            currentPhotos.map { photo ->
                if (photo.id == photoId) {
                    photo.copy(title = newTitle)
                } else {
                    photo
                }
            }
        }
    }
    
    /**
     * Update photo details (title and tags)
     */
    suspend fun updatePhotoDetails(photoId: String, title: String, tags: List<String>) = withContext(Dispatchers.IO) {
        _photos.update { currentPhotos ->
            currentPhotos.map { photo ->
                if (photo.id == photoId) {
                    photo.copy(title = title, tags = tags)
                } else {
                    photo
                }
            }
        }
    }
    
    /**
     * Get all unique tags from all photos
     */
    fun getAllTags(): List<String> {
        return _photos.value
            .flatMap { it.tags }
            .distinct()
            .sorted()
    }
    
    /**
     * Add tag to multiple photos
     */
    suspend fun addTagToPhotos(photoIds: List<String>, tag: String) = withContext(Dispatchers.IO) {
        _photos.update { currentPhotos ->
            currentPhotos.map { photo ->
                if (photo.id in photoIds && tag !in photo.tags) {
                    photo.copy(tags = photo.tags + tag)
                } else {
                    photo
                }
            }
        }
    }
    
    /**
     * Remove tag from multiple photos
     */
    suspend fun removeTagFromPhotos(photoIds: List<String>, tag: String) = withContext(Dispatchers.IO) {
        _photos.update { currentPhotos ->
            currentPhotos.map { photo ->
                if (photo.id in photoIds) {
                    photo.copy(tags = photo.tags - tag)
                } else {
                    photo
                }
            }
        }
    }
    
    /**
     * Delete photo
     */
    suspend fun deletePhoto(photoId: String): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            val photo = _photos.value.find { it.id == photoId }
            photo?.let {
                // Delete file from storage
                val file = File(it.uri)
                if (file.exists()) {
                    file.delete()
                }
                
                // Remove from list
                _photos.update { currentPhotos ->
                    currentPhotos.filter { p -> p.id != photoId }
                }
            }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Get photo URI for display
     */
    fun getPhotoUri(photo: Photo): Uri {
        return Uri.fromFile(File(photo.uri))
    }
    
    /**
     * Load photos from storage on initialization
     */
    private fun loadPhotos() {
        // In a real app, this would load from a database
        // For now, we'll scan the photos directory
        val photoFiles = photosDir.listFiles()?.filter { it.extension == "jpg" } ?: emptyList()
        
        val loadedPhotos = photoFiles.map { file ->
            Photo(
                id = file.nameWithoutExtension,
                uri = file.absolutePath,
                title = "Photo ${file.nameWithoutExtension.take(8)}",
                dateAdded = file.lastModified(),
                isFavorite = false,
                tags = emptyList()
            )
        }.sortedByDescending { it.dateAdded }
        
        _photos.value = loadedPhotos
    }
    
    /**
     * Clear all photos (for testing/debugging)
     */
    suspend fun clearAllPhotos() = withContext(Dispatchers.IO) {
        photosDir.listFiles()?.forEach { it.delete() }
        _photos.value = emptyList()
    }
    
    /**
     * Get storage statistics
     */
    fun getStorageStats(): StorageStats {
        val totalPhotos = _photos.value.size
        val favoritePhotos = _photos.value.count { it.isFavorite }
        val totalSize = photosDir.listFiles()?.sumOf { it.length() } ?: 0L
        
        return StorageStats(
            totalPhotos = totalPhotos,
            favoritePhotos = favoritePhotos,
            totalSizeBytes = totalSize
        )
    }
    
    data class StorageStats(
        val totalPhotos: Int,
        val favoritePhotos: Int,
        val totalSizeBytes: Long
    )
}
