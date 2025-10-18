package com.yupi.read.ui.screens

import android.app.Activity
import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.yupi.read.R
import com.yupi.read.data.models.Photo
import com.yupi.read.ui.components.YupiIconButton
import com.yupi.read.ui.theme.tokens.SemanticTokens
import net.engawapg.lib.zoomable.rememberZoomState
import net.engawapg.lib.zoomable.zoomable
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

/**
 * View Image Screen
 * 
 * Features:
 * - Pan and zoom image with double tap
 * - Photo title and timestamp in header
 * - Share, favorite, and edit actions
 * - Photo editing (crop, rotate, mirror)
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ViewImageScreen(
    photo: Photo,
    onBack: () -> Unit,
    onToggleFavorite: () -> Unit,
    onPhotoUpdated: (Uri) -> Unit
) {
    val context = LocalContext.current
    val activity = context as? Activity
    
    var showEditOptions by remember { mutableStateOf(false) }
    var currentPhotoUri by remember { mutableStateOf(Uri.parse(photo.uri)) }
    
    // UCrop launcher for editing
    val cropLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            result.data?.let { data ->
                val resultUri = com.yalantis.ucrop.UCrop.getOutput(data)
                resultUri?.let {
                    currentPhotoUri = it
                    onPhotoUpdated(it)
                }
            }
        }
    }
    
    // Format timestamp
    val dateFormat = remember { SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()) }
    val formattedDate = remember(photo.dateAdded) {
        dateFormat.format(Date(photo.dateAdded))
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = photo.title.ifEmpty { "Untitled" },
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White
                        )
                        Text(
                            text = formattedDate,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.7f)
                        )
                    }
                },
                navigationIcon = {
                    YupiIconButton(
                        onClick = onBack,
                        contentDescription = stringResource(R.string.cd_back)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null,
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black.copy(alpha = 0.7f)
                )
            )
        },
        bottomBar = {
            BottomAppBar(
                containerColor = Color.Black.copy(alpha = 0.7f),
                contentColor = Color.White
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Share button
                    IconButton(
                        onClick = {
                            sharePhoto(context, currentPhotoUri)
                        }
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.Default.Share,
                                contentDescription = "Share",
                                tint = Color.White
                            )
                            Text(
                                text = "Share",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White
                            )
                        }
                    }
                    
                    // Favorite button
                    IconButton(onClick = onToggleFavorite) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = if (photo.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                contentDescription = "Favorite",
                                tint = if (photo.isFavorite) Color.Red else Color.White
                            )
                            Text(
                                text = "Favorite",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White
                            )
                        }
                    }
                    
                    // Edit button
                    IconButton(
                        onClick = { showEditOptions = true }
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.Default.Edit,
                                contentDescription = "Edit",
                                tint = Color.White
                            )
                            Text(
                                text = "Edit",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White
                            )
                        }
                    }
                }
            }
        },
        containerColor = Color.Black
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color.Black),
            contentAlignment = Alignment.Center
        ) {
            // Zoomable image
            val zoomState = rememberZoomState()
            
            AsyncImage(
                model = ImageRequest.Builder(context)
                    .data(currentPhotoUri)
                    .crossfade(true)
                    .build(),
                contentDescription = photo.title,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxSize()
                    .zoomable(zoomState)
            )
        }
        
        // Edit options dialog
        if (showEditOptions) {
            EditOptionsDialog(
                onDismiss = { showEditOptions = false },
                onCrop = {
                    showEditOptions = false
                    startCrop(context, currentPhotoUri, cropLauncher)
                },
                onRotate = {
                    showEditOptions = false
                    startRotate(context, currentPhotoUri, cropLauncher)
                },
                onMirror = {
                    showEditOptions = false
                    startMirror(context, currentPhotoUri, cropLauncher)
                }
            )
        }
    }
}

@Composable
private fun EditOptionsDialog(
    onDismiss: () -> Unit,
    onCrop: () -> Unit,
    onRotate: () -> Unit,
    onMirror: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Edit Photo") },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TextButton(
                    onClick = onCrop,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Default.Crop, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Crop")
                }
                
                TextButton(
                    onClick = onRotate,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Default.RotateRight, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Rotate")
                }
                
                TextButton(
                    onClick = onMirror,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Default.Flip, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Mirror")
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

private fun sharePhoto(context: android.content.Context, photoUri: Uri) {
    try {
        val file = File(photoUri.path ?: return)
        val contentUri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            file
        )
        
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "image/*"
            putExtra(Intent.EXTRA_STREAM, contentUri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        
        context.startActivity(Intent.createChooser(shareIntent, "Share Photo"))
    } catch (e: Exception) {
        e.printStackTrace()
    }
}

private fun startCrop(
    context: android.content.Context,
    sourceUri: Uri,
    launcher: androidx.activity.result.ActivityResultLauncher<Intent>
) {
    val destinationUri = Uri.fromFile(
        File(context.cacheDir, "cropped_${System.currentTimeMillis()}.jpg")
    )
    
    val uCrop = com.yalantis.ucrop.UCrop.of(sourceUri, destinationUri)
        .withAspectRatio(1f, 1f)
        .withMaxResultSize(2000, 2000)
        .withOptions(com.yalantis.ucrop.UCrop.Options().apply {
            setCompressionQuality(90)
            setHideBottomControls(false)
            setFreeStyleCropEnabled(true)
        })
    
    launcher.launch(uCrop.getIntent(context))
}

private fun startRotate(
    context: android.content.Context,
    sourceUri: Uri,
    launcher: androidx.activity.result.ActivityResultLauncher<Intent>
) {
    val destinationUri = Uri.fromFile(
        File(context.cacheDir, "rotated_${System.currentTimeMillis()}.jpg")
    )
    
    val uCrop = com.yalantis.ucrop.UCrop.of(sourceUri, destinationUri)
        .withOptions(com.yalantis.ucrop.UCrop.Options().apply {
            setCompressionQuality(90)
            setHideBottomControls(false)
            setFreeStyleCropEnabled(true)
            // UCrop will show rotation controls
        })
    
    launcher.launch(uCrop.getIntent(context))
}

private fun startMirror(
    context: android.content.Context,
    sourceUri: Uri,
    launcher: androidx.activity.result.ActivityResultLauncher<Intent>
) {
    val destinationUri = Uri.fromFile(
        File(context.cacheDir, "mirrored_${System.currentTimeMillis()}.jpg")
    )
    
    val uCrop = com.yalantis.ucrop.UCrop.of(sourceUri, destinationUri)
        .withOptions(com.yalantis.ucrop.UCrop.Options().apply {
            setCompressionQuality(90)
            setHideBottomControls(false)
            setFreeStyleCropEnabled(true)
        })
    
    launcher.launch(uCrop.getIntent(context))
}
