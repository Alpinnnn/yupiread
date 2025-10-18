package com.yupi.read.ui.screens

import android.app.Activity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.*
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.lazy.grid.items as gridItems
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.google.mlkit.vision.documentscanner.GmsDocumentScanningResult
import com.yupi.read.R
import com.yupi.read.data.models.Photo
import com.yupi.read.data.repository.PhotoRepository
import com.yupi.read.ui.components.*
import com.yupi.read.ui.theme.YupiMotion
import com.yupi.read.ui.theme.YupiTextStyles
import com.yupi.read.ui.theme.tokens.SemanticTokens
import com.yupi.read.ui.viewmodels.GalleryViewModel
import com.yupi.read.ui.viewmodels.GalleryViewModelFactory
import com.yupi.read.ui.viewmodels.PhotoFilter
import com.yupi.read.utils.DocumentScannerManager
import sh.calvin.reorderable.ReorderableItem
import sh.calvin.reorderable.rememberReorderableLazyGridState

/**
 * Gallery Screen
 * 
 * Features:
 * - Photo grid with masonry layout
 * - Add photo card
 * - Photo detail view
 * - Favorites and tags
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GalleryScreen(
    onBack: () -> Unit,
    onNavigateToViewImage: (String) -> Unit = {}
) {
    val context = LocalContext.current
    val activity = context as? Activity
    
    // Initialize ViewModel with dependencies
    val viewModel: GalleryViewModel = viewModel(
        factory = GalleryViewModelFactory(
            photoRepository = PhotoRepository(context),
            documentScannerManager = DocumentScannerManager(context)
        )
    )
    
    // Collect state
    val photos by viewModel.filteredPhotos.collectAsState()
    val selectedFilter by viewModel.selectedFilter.collectAsState()
    val isScanning by viewModel.isScanning.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()
    
    // Document scanner launcher
    val scannerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartIntentSenderForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            result.data?.let { data ->
                val scanningResult = GmsDocumentScanningResult.fromActivityResultIntent(data)
                
                // Extract image URIs
                val imageUris = scanningResult?.pages?.map { it.imageUri } ?: emptyList()
                
                if (imageUris.isNotEmpty()) {
                    viewModel.handleScanResult(imageUris)
                } else {
                    // No images scanned, reset loading state
                    viewModel.resetScanningState()
                }
            } ?: run {
                // No data returned, reset loading state
                viewModel.resetScanningState()
            }
        } else {
            // User cancelled or error occurred, reset loading state
            viewModel.resetScanningState()
        }
    }
    
    // Show error snackbar
    val snackbarHostState = remember { SnackbarHostState() }
    
    LaunchedEffect(errorMessage) {
        errorMessage?.let { message ->
            snackbarHostState.showSnackbar(
                message = message,
                duration = SnackbarDuration.Short
            )
            viewModel.clearError()
        }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.gallery_title),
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
                actions = {
                    YupiIconButton(
                        onClick = { /* Search */ },
                        contentDescription = stringResource(R.string.cd_search)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = null
                        )
                    }
                    YupiIconButton(
                        onClick = { /* Filter */ },
                        contentDescription = stringResource(R.string.cd_filter)
                    ) {
                        Icon(
                            imageVector = Icons.Default.FilterList,
                            contentDescription = null
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = SemanticTokens.Colors.backgroundPrimary
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    activity?.let {
                        viewModel.startDocumentScanning(it, scannerLauncher)
                    }
                },
                containerColor = SemanticTokens.Colors.accentPrimary,
                contentColor = SemanticTokens.Colors.textOnAccent
            ) {
                if (isScanning) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = SemanticTokens.Colors.textOnAccent,
                        strokeWidth = 2.dp
                    )
                } else {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = stringResource(R.string.gallery_add_photo)
                    )
                }
            }
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = SemanticTokens.Colors.backgroundPrimary
    ) { paddingValues ->
        GalleryContent(
            photos = photos,
            selectedFilter = selectedFilter,
            onFilterChange = { viewModel.setFilter(it) },
            onPhotoClick = { photo ->
                onNavigateToViewImage(photo.id)
            },
            onToggleFavorite = { photoId ->
                viewModel.toggleFavorite(photoId)
            },
            viewModel = viewModel,
            modifier = Modifier.padding(paddingValues)
        )
    }
}

@Composable
private fun GalleryContent(
    photos: List<Photo>,
    selectedFilter: PhotoFilter,
    onFilterChange: (PhotoFilter) -> Unit,
    onPhotoClick: (Photo) -> Unit,
    onToggleFavorite: (String) -> Unit,
    viewModel: GalleryViewModel,
    modifier: Modifier = Modifier
) {
    // Haptic feedback untuk smooth UX
    val hapticFeedback = LocalHapticFeedback.current
    
    // Mutable state untuk reordering
    var photoList by remember(photos) { mutableStateOf(photos) }
    
    Column(
        modifier = modifier.fillMaxSize()
    ) {
        // Filter chips
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = SemanticTokens.Spacing.layoutMargin),
            horizontalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.XS)
        ) {
            item {
                FilterChip(
                    selected = selectedFilter == PhotoFilter.All,
                    onClick = { onFilterChange(PhotoFilter.All) },
                    label = { Text(stringResource(R.string.gallery_all)) },
                    leadingIcon = if (selectedFilter == PhotoFilter.All) {
                        {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    } else null
                )
            }
            item {
                FilterChip(
                    selected = selectedFilter == PhotoFilter.Favorites,
                    onClick = { onFilterChange(PhotoFilter.Favorites) },
                    label = { Text(stringResource(R.string.gallery_favorites)) },
                    leadingIcon = if (selectedFilter == PhotoFilter.Favorites) {
                        {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    } else null
                )
            }
            item {
                FilterChip(
                    selected = selectedFilter == PhotoFilter.Recent,
                    onClick = { onFilterChange(PhotoFilter.Recent) },
                    label = { Text(stringResource(R.string.gallery_recent)) },
                    leadingIcon = if (selectedFilter == PhotoFilter.Recent) {
                        {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    } else null
                )
            }
        }
        
        Spacer(modifier = Modifier.height(SemanticTokens.Spacing.MD))
        
        // Photo grid dengan filter
        val filteredPhotos = when (selectedFilter) {
            PhotoFilter.All -> photoList
            PhotoFilter.Favorites -> photoList.filter { it.isFavorite }
            PhotoFilter.Recent -> photoList.sortedByDescending { it.dateAdded }
        }
        
        if (filteredPhotos.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.MD)
                ) {
                    Icon(
                        imageVector = Icons.Default.PhotoLibrary,
                        contentDescription = null,
                        modifier = Modifier.size(64.dp),
                        tint = SemanticTokens.Colors.textDisabled
                    )
                    Text(
                        text = stringResource(R.string.gallery_no_photos),
                        style = MaterialTheme.typography.bodyLarge,
                        color = SemanticTokens.Colors.textSecondary
                    )
                }
            }
        } else {
            // Reorderable Grid dengan animasi smooth
            val lazyGridState = rememberLazyGridState()
            val reorderableLazyGridState = rememberReorderableLazyGridState(lazyGridState) { from, to ->
                // Update list dengan smooth animation
                photoList = photoList.toMutableList().apply {
                    add(to.index, removeAt(from.index))
                }
                
                // Haptic feedback saat item berpindah
                hapticFeedback.performHapticFeedback(HapticFeedbackType.TextHandleMove)
            }
            
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                state = lazyGridState,
                contentPadding = PaddingValues(SemanticTokens.Spacing.layoutMargin),
                horizontalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.MD),
                verticalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.MD),
                modifier = Modifier.fillMaxSize()
            ) {
                gridItems(filteredPhotos, key = { it.id }) { photo ->
                    ReorderableItem(reorderableLazyGridState, key = photo.id) { isDragging ->
                        // Animasi elevation saat dragging untuk depth perception
                        val elevation by animateDpAsState(
                            targetValue = if (isDragging) 8.dp else 0.dp,
                            label = "elevation"
                        )
                        
                        // Animasi scale saat dragging untuk visual feedback
                        val scale by animateFloatAsState(
                            targetValue = if (isDragging) 1.05f else 1f,
                            label = "scale"
                        )
                        
                        Box(
                            modifier = Modifier
                                .shadow(
                                    elevation = elevation,
                                    shape = SemanticTokens.BorderRadius.card.let { 
                                        androidx.compose.foundation.shape.RoundedCornerShape(it) 
                                    }
                                )
                                .graphicsLayer {
                                    scaleX = scale
                                    scaleY = scale
                                }
                        ) {
                            PhotoCard(
                                photo = photo,
                                onClick = { onPhotoClick(photo) },
                                onToggleFavorite = { onToggleFavorite(photo.id) },
                                viewModel = viewModel,
                                isDragging = isDragging,
                                reorderableItemScope = this@ReorderableItem
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PhotoCard(
    photo: Photo,
    onClick: () -> Unit,
    onToggleFavorite: () -> Unit,
    viewModel: GalleryViewModel,
    isDragging: Boolean = false,
    reorderableItemScope: sh.calvin.reorderable.ReorderableCollectionItemScope? = null
) {
    val context = LocalContext.current
    val hapticFeedback = LocalHapticFeedback.current
    var showMenu by remember { mutableStateOf(false) }
    var showDetailDialog by remember { mutableStateOf(false) }
    
    // Entire card is draggable with long press
    val cardModifier = reorderableItemScope?.let { scope ->
        with(scope) {
            Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .longPressDraggableHandle(
                    onDragStarted = {
                        hapticFeedback.performHapticFeedback(HapticFeedbackType.LongPress)
                    },
                    onDragStopped = {
                        hapticFeedback.performHapticFeedback(HapticFeedbackType.LongPress)
                    }
                )
        }
    } ?: Modifier
        .fillMaxWidth()
        .aspectRatio(1f)
    
    YupiPhotoCard(
        onClick = onClick,
        modifier = cardModifier
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Photo image
            AsyncImage(
                model = ImageRequest.Builder(context)
                    .data(viewModel.getPhotoUri(photo))
                    .crossfade(true)
                    .build(),
                contentDescription = photo.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
                error = painterResource(android.R.drawable.ic_menu_gallery)
            )
            
            // Error overlay (if image fails to load)
            // This is shown on top of the error placeholder
            if (photo.uri.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(SemanticTokens.Colors.accentSubtle),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Image,
                        contentDescription = null,
                        modifier = Modifier.size(48.dp),
                        tint = SemanticTokens.Colors.accentPrimary
                    )
                }
            }
            
            // Action menu button
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(SemanticTokens.Spacing.XS),
                contentAlignment = Alignment.TopEnd
            ) {
                Surface(
                    shape = MaterialTheme.shapes.small,
                    color = SemanticTokens.Colors.surfacePrimary.copy(alpha = 0.9f),
                    shadowElevation = 2.dp
                ) {
                    Box {
                        YupiIconButton(
                            onClick = { showMenu = true },
                            contentDescription = "Photo actions"
                        ) {
                            Icon(
                                imageVector = Icons.Default.MoreVert,
                                contentDescription = null,
                                tint = SemanticTokens.Colors.textSecondary
                            )
                        }
                        
                        DropdownMenu(
                            expanded = showMenu,
                            onDismissRequest = { showMenu = false }
                        ) {
                            DropdownMenuItem(
                                text = { Text("Edit Details") },
                                onClick = {
                                    showMenu = false
                                    showDetailDialog = true
                                },
                                leadingIcon = {
                                    Icon(Icons.Default.Edit, contentDescription = null)
                                }
                            )
                            DropdownMenuItem(
                                text = { Text("Edit Tags") },
                                onClick = {
                                    showMenu = false
                                    showDetailDialog = true
                                },
                                leadingIcon = {
                                    Icon(Icons.AutoMirrored.Filled.Label, contentDescription = null)
                                }
                            )
                            HorizontalDivider()
                            DropdownMenuItem(
                                text = { 
                                    Text(if (photo.isFavorite) "Remove from Favorites" else "Add to Favorites") 
                                },
                                onClick = {
                                    showMenu = false
                                    onToggleFavorite()
                                },
                                leadingIcon = {
                                    Icon(
                                        if (photo.isFavorite) Icons.Default.FavoriteBorder else Icons.Default.Favorite,
                                        contentDescription = null
                                    )
                                }
                            )
                        }
                    }
                }
            }
            
            // Tags indicator (bottom-left corner)
            if (photo.tags.isNotEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(SemanticTokens.Spacing.XS),
                    contentAlignment = Alignment.BottomStart
                ) {
                    Surface(
                        shape = MaterialTheme.shapes.small,
                        color = SemanticTokens.Colors.accentPrimary.copy(alpha = 0.9f),
                        shadowElevation = 2.dp
                    ) {
                        Row(
                            modifier = Modifier.padding(
                                horizontal = SemanticTokens.Spacing.XS,
                                vertical = SemanticTokens.Spacing.XXS
                            ),
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Label,
                                contentDescription = null,
                                tint = SemanticTokens.Colors.textOnAccent,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = photo.tags.size.toString(),
                                style = MaterialTheme.typography.labelSmall,
                                color = SemanticTokens.Colors.textOnAccent
                            )
                        }
                    }
                }
            }
            
            // Photo title overlay (bottom-center)
            if (photo.title.isNotEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(SemanticTokens.Spacing.SM),
                    contentAlignment = Alignment.BottomCenter
                ) {
                    Surface(
                        shape = MaterialTheme.shapes.small,
                        color = SemanticTokens.Colors.overlayHeavy
                    ) {
                        Text(
                            text = photo.title,
                            style = YupiTextStyles.cardSubtitle,
                            color = SemanticTokens.Colors.textOnAccent,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(
                                horizontal = SemanticTokens.Spacing.XS,
                                vertical = SemanticTokens.Spacing.XXS
                            )
                        )
                    }
                }
            }
        }
        
        // Photo detail dialog
        if (showDetailDialog) {
            PhotoDetailDialog(
                photo = photo,
                availableTags = viewModel.getAllTags(),
                onDismiss = { showDetailDialog = false },
                onSave = { title, tags ->
                    viewModel.updatePhotoDetails(photo.id, title, tags)
                    showDetailDialog = false
                }
            )
        }
    }
}
