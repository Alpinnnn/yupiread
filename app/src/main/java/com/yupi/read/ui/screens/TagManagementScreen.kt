package com.yupi.read.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Label
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.yupi.read.R
import com.yupi.read.data.models.Photo
import com.yupi.read.ui.components.*
import com.yupi.read.ui.theme.tokens.SemanticTokens
import kotlinx.coroutines.launch

/**
 * Tag Management Screen
 * 
 * Features:
 * - View all available tags with photo counts
 * - Bulk add tags to multiple photos
 * - Bulk remove tags from multiple photos
 * - Create new tags
 */

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun TagManagementScreen(
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val photoRepository = remember { com.yupi.read.data.repository.PhotoRepository(context) }
    val photos by photoRepository.photos.collectAsState(initial = emptyList())
    
    var selectedPhotos by remember { mutableStateOf<Set<String>>(emptySet()) }
    var showBulkTagDialog by remember { mutableStateOf(false) }
    var bulkAction by remember { mutableStateOf<BulkTagAction>(BulkTagAction.Add) }
    
    val availableTags = remember(photos) {
        photos.flatMap { it.tags }.distinct().sorted()
    }
    
    val scope = rememberCoroutineScope()
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Tag Management",
                        style = MaterialTheme.typography.headlineMedium
                    )
                },
                navigationIcon = {
                    YupiIconButton(
                        onClick = onBack,
                        contentDescription = stringResource(R.string.cd_back)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = SemanticTokens.Colors.backgroundPrimary
                )
            )
        },
        containerColor = SemanticTokens.Colors.backgroundPrimary
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(SemanticTokens.Spacing.layoutMargin),
            verticalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.MD)
        ) {
            // Available Tags Section
            item {
                YupiCard(variant = YupiCardVariant.Standard) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.MD)
                    ) {
                        Text(
                            text = "Available Tags (${availableTags.size})",
                            style = MaterialTheme.typography.titleLarge,
                            color = SemanticTokens.Colors.textPrimary
                        )
                        
                        if (availableTags.isEmpty()) {
                            Text(
                                text = "No tags yet. Add tags to your photos to see them here.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = SemanticTokens.Colors.textSecondary
                            )
                        } else {
                            FlowRow(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                availableTags.forEach { tag ->
                                    val photoCount = photos.count { tag in it.tags }
                                    FilterChip(
                                        selected = false,
                                        onClick = { },
                                        label = { Text("$tag ($photoCount)") },
                                        leadingIcon = {
                                            Icon(
                                                imageVector = Icons.AutoMirrored.Filled.Label,
                                                contentDescription = null,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }
            
            // Bulk Operations Section
            item {
                YupiCard(variant = YupiCardVariant.Standard) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.MD)
                    ) {
                        Text(
                            text = "Bulk Tag Operations",
                            style = MaterialTheme.typography.titleLarge,
                            color = SemanticTokens.Colors.textPrimary
                        )
                        
                        Text(
                            text = "Select photos and apply tags to multiple photos at once",
                            style = MaterialTheme.typography.bodyMedium,
                            color = SemanticTokens.Colors.textSecondary
                        )
                        
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            YupiButton(
                                onClick = {
                                    bulkAction = BulkTagAction.Add
                                    showBulkTagDialog = true
                                },
                                modifier = Modifier.weight(1f),
                                variant = YupiButtonVariant.Secondary,
                                leadingIcon = {
                                    Icon(Icons.Default.Add, contentDescription = null)
                                }
                            ) {
                                Text("Bulk Add")
                            }
                            
                            YupiButton(
                                onClick = {
                                    bulkAction = BulkTagAction.Remove
                                    showBulkTagDialog = true
                                },
                                modifier = Modifier.weight(1f),
                                variant = YupiButtonVariant.Secondary,
                                leadingIcon = {
                                    Icon(Icons.Default.Remove, contentDescription = null)
                                }
                            ) {
                                Text("Bulk Remove")
                            }
                        }
                        
                        if (selectedPhotos.isNotEmpty()) {
                            Surface(
                                shape = MaterialTheme.shapes.small,
                                color = SemanticTokens.Colors.accentSubtle
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(SemanticTokens.Spacing.SM),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "${selectedPhotos.size} photos selected",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = SemanticTokens.Colors.textPrimary
                                    )
                                    TextButton(onClick = { selectedPhotos = emptySet() }) {
                                        Text("Clear")
                                    }
                                }
                            }
                        }
                    }
                }
            }
            
            // Photos List
            item {
                Text(
                    text = "All Photos (${photos.size})",
                    style = MaterialTheme.typography.titleLarge,
                    color = SemanticTokens.Colors.textPrimary
                )
            }
            
            items(photos.size) { index ->
                val photo = photos[index]
                PhotoListItem(
                    photo = photo,
                    isSelected = photo.id in selectedPhotos,
                    onSelectionChange = { selected ->
                        selectedPhotos = if (selected) {
                            selectedPhotos + photo.id
                        } else {
                            selectedPhotos - photo.id
                        }
                    }
                )
            }
        }
        
        // Bulk tag dialog
        if (showBulkTagDialog) {
            BulkTagDialog(
                action = bulkAction,
                availableTags = availableTags,
                photos = photos,
                selectedPhotos = selectedPhotos,
                onPhotosSelected = { selectedPhotos = it },
                onConfirm = { tag ->
                    scope.launch {
                        when (bulkAction) {
                            BulkTagAction.Add -> {
                                photoRepository.addTagToPhotos(selectedPhotos.toList(), tag)
                            }
                            BulkTagAction.Remove -> {
                                photoRepository.removeTagFromPhotos(selectedPhotos.toList(), tag)
                            }
                        }
                        selectedPhotos = emptySet()
                        showBulkTagDialog = false
                    }
                },
                onDismiss = { showBulkTagDialog = false }
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PhotoListItem(
    photo: Photo,
    isSelected: Boolean,
    onSelectionChange: (Boolean) -> Unit
) {
    YupiCard(
        variant = YupiCardVariant.Standard,
        onClick = { onSelectionChange(!isSelected) }
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.SM),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = isSelected,
                onCheckedChange = onSelectionChange
            )
            
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = photo.title.ifEmpty { "Untitled" },
                    style = MaterialTheme.typography.bodyLarge,
                    color = SemanticTokens.Colors.textPrimary
                )
                
                if (photo.tags.isNotEmpty()) {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        photo.tags.forEach { tag ->
                            AssistChip(
                                onClick = { },
                                label = { 
                                    Text(
                                        text = tag,
                                        style = MaterialTheme.typography.labelSmall
                                    ) 
                                },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.Label,
                                        contentDescription = null,
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                            )
                        }
                    }
                } else {
                    Text(
                        text = "No tags",
                        style = MaterialTheme.typography.bodySmall,
                        color = SemanticTokens.Colors.textSecondary
                    )
                }
            }
        }
    }
}

enum class BulkTagAction {
    Add, Remove
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun BulkTagDialog(
    action: BulkTagAction,
    availableTags: List<String>,
    photos: List<Photo>,
    selectedPhotos: Set<String>,
    onPhotosSelected: (Set<String>) -> Unit,
    onConfirm: (String) -> Unit,
    onDismiss: () -> Unit
) {
    var selectedTag by remember { mutableStateOf("") }
    var newTag by remember { mutableStateOf("") }
    var showNewTagInput by remember { mutableStateOf(false) }
    
    androidx.compose.ui.window.Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = MaterialTheme.shapes.large,
            color = SemanticTokens.Colors.surfacePrimary,
            tonalElevation = 6.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (action == BulkTagAction.Add) "Bulk Add Tag" else "Bulk Remove Tag",
                        style = MaterialTheme.typography.headlineSmall,
                        color = SemanticTokens.Colors.textPrimary
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Close")
                    }
                }
                
                // Selected photos info
                Text(
                    text = "${selectedPhotos.size} photos selected",
                    style = MaterialTheme.typography.bodyLarge,
                    color = SemanticTokens.Colors.textPrimary
                )
                
                HorizontalDivider()
                
                // Tag selection
                Text(
                    text = "Select Tag",
                    style = MaterialTheme.typography.titleMedium,
                    color = SemanticTokens.Colors.textPrimary
                )
                
                if (action == BulkTagAction.Add && availableTags.isEmpty()) {
                    showNewTagInput = true
                }
                
                if (!showNewTagInput && availableTags.isNotEmpty()) {
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        availableTags.forEach { tag ->
                            FilterChip(
                                selected = selectedTag == tag,
                                onClick = { selectedTag = tag },
                                label = { Text(tag) }
                            )
                        }
                    }
                    
                    if (action == BulkTagAction.Add) {
                        TextButton(
                            onClick = { showNewTagInput = true },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Create New Tag")
                        }
                    }
                }
                
                if (showNewTagInput) {
                    OutlinedTextField(
                        value = newTag,
                        onValueChange = { newTag = it },
                        label = { Text("New Tag Name") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                }
                
                // Action buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = onDismiss) {
                        Text("Cancel")
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = {
                            val tagToUse = if (showNewTagInput && newTag.isNotBlank()) {
                                newTag.trim()
                            } else {
                                selectedTag
                            }
                            if (tagToUse.isNotBlank() && selectedPhotos.isNotEmpty()) {
                                onConfirm(tagToUse)
                            }
                        },
                        enabled = selectedPhotos.isNotEmpty() && 
                                 ((showNewTagInput && newTag.isNotBlank()) || selectedTag.isNotBlank()),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = SemanticTokens.Colors.accentPrimary
                        )
                    ) {
                        Text(if (action == BulkTagAction.Add) "Add Tag" else "Remove Tag")
                    }
                }
            }
        }
    }
}
