package com.yupi.read.utils

import android.app.Activity
import android.content.Context
import android.net.Uri
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.IntentSenderRequest
import com.google.mlkit.vision.documentscanner.GmsDocumentScanner
import com.google.mlkit.vision.documentscanner.GmsDocumentScanning
import com.google.mlkit.vision.documentscanner.GmsDocumentScannerOptions
import com.google.mlkit.vision.documentscanner.GmsDocumentScannerOptions.RESULT_FORMAT_JPEG
import com.google.mlkit.vision.documentscanner.GmsDocumentScannerOptions.RESULT_FORMAT_PDF
import com.google.mlkit.vision.documentscanner.GmsDocumentScannerOptions.SCANNER_MODE_FULL

/**
 * DocumentScannerManager
 * 
 * Manages ML Kit Document Scanner integration with automatic edge detection.
 * 
 * Features:
 * - Automatic document edge detection
 * - Multi-page scanning support
 * - Gallery import option
 * - JPEG and PDF output formats
 * - Full scanner mode with all features
 * 
 * Best Practices:
 * - Uses ML Kit's built-in UI for consistent UX
 * - No camera permission required (handled by Google Play Services)
 * - Automatic image enhancement and perspective correction
 * - Supports both single and multi-page documents
 */
class DocumentScannerManager(private val context: Context) {
    
    private var scanner: GmsDocumentScanner? = null
    
    /**
     * Scanner configuration options
     */
    data class ScannerConfig(
        val allowGalleryImport: Boolean = true,
        val pageLimit: Int = 5,
        val enableJpegOutput: Boolean = true,
        val enablePdfOutput: Boolean = false,
        val scannerMode: Int = SCANNER_MODE_FULL
    )
    
    /**
     * Scan result data
     */
    data class ScanResult(
        val imageUris: List<Uri>,
        val pdfUri: Uri? = null,
        val pageCount: Int
    )
    
    /**
     * Initialize scanner with custom configuration
     */
    fun initializeScanner(config: ScannerConfig = ScannerConfig()) {
        val optionsBuilder = GmsDocumentScannerOptions.Builder()
            .setGalleryImportAllowed(config.allowGalleryImport)
            .setPageLimit(config.pageLimit)
            .setScannerMode(config.scannerMode)
        
        // Set result formats
        val formats = mutableListOf<Int>()
        if (config.enableJpegOutput) formats.add(RESULT_FORMAT_JPEG)
        if (config.enablePdfOutput) formats.add(RESULT_FORMAT_PDF)
        
        if (formats.isNotEmpty()) {
            optionsBuilder.setResultFormats(formats[0], *formats.drop(1).toIntArray())
        }
        
        val options = optionsBuilder.build()
        scanner = GmsDocumentScanning.getClient(options)
    }
    
    /**
     * Start document scanning
     * 
     * @param activity The activity context
     * @param launcher ActivityResultLauncher for handling scan results
     * @param onError Callback for error handling
     */
    fun startScanning(
        activity: Activity,
        launcher: ActivityResultLauncher<IntentSenderRequest>,
        onError: (Exception) -> Unit
    ) {
        val currentScanner = scanner ?: run {
            initializeScanner()
            scanner!!
        }
        
        currentScanner.getStartScanIntent(activity)
            .addOnSuccessListener { intentSender ->
                launcher.launch(IntentSenderRequest.Builder(intentSender).build())
            }
            .addOnFailureListener { exception ->
                onError(exception)
            }
    }
    
    /**
     * Check if device supports document scanning
     * Requires Android API 21+ and sufficient RAM
     */
    fun isDeviceSupported(): Boolean {
        return android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP
    }
    
    /**
     * Release scanner resources
     */
    fun release() {
        scanner = null
    }
}
