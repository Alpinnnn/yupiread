package com.yupi.read.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.yupi.read.R
import com.yupi.read.data.models.Ebook
import com.yupi.read.ui.components.*
import com.yupi.read.ui.theme.YupiMotion
import com.yupi.read.ui.theme.YupiTextStyles
import com.yupi.read.ui.theme.tokens.SemanticTokens

/**
 * Ebook Library Screen
 * 
 * Features:
 * - Ebook list with reading progress
 * - Sort and filter options
 * - Continue reading section
 * - Book details
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EbookScreen(
    onBack: () -> Unit
) {
    var ebooks by remember {
        mutableStateOf(
            listOf(
                Ebook(
                    id = "1",
                    title = "The Art of Reading",
                    author = "Jane Smith",
                    filePath = "/storage/books/art_of_reading.epub",
                    totalPages = 320,
                    currentPage = 145,
                    readingProgress = 0.45f,
                    genre = "Self-Help",
                    description = "A comprehensive guide to mindful reading and comprehension.",
                    isFavorite = true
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
                    description = "Choosing a focused life in a noisy world."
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
                    description = "An easy & proven way to build good habits & break bad ones.",
                    isFavorite = true
                ),
                Ebook(
                    id = "4",
                    title = "Deep Work",
                    author = "Cal Newport",
                    filePath = "/storage/books/deep_work.epub",
                    totalPages = 296,
                    currentPage = 0,
                    readingProgress = 0f,
                    genre = "Productivity",
                    description = "Rules for focused success in a distracted world."
                ),
                Ebook(
                    id = "5",
                    title = "The Midnight Library",
                    author = "Matt Haig",
                    filePath = "/storage/books/midnight_library.epub",
                    totalPages = 304,
                    currentPage = 304,
                    readingProgress = 1f,
                    genre = "Fiction",
                    description = "A dazzling novel about all the choices that go into a life well lived."
                )
            )
        )
    }
    
    var sortBy by remember { mutableStateOf(EbookSort.Recent) }
    var showCompleted by remember { mutableStateOf(true) }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.ebook_title),
                        style = MaterialTheme.typography.headlineMedium
                    )
                },
                navigationIcon = {
                    YupiIconButton(
                        onClick = onBack,
                        contentDescription = "Back"
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = null
                        )
                    }
                },
                actions = {
                    YupiIconButton(
                        onClick = { /* Search */ },
                        contentDescription = "Search"
                    ) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = null
                        )
                    }
                    YupiIconButton(
                        onClick = { /* Sort */ },
                        contentDescription = "Sort"
                    ) {
                        Icon(
                            imageVector = Icons.Default.Sort,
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
                onClick = { /* Add ebook */ },
                containerColor = SemanticTokens.Colors.accentPrimary,
                contentColor = SemanticTokens.Colors.textOnAccent
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add Ebook"
                )
            }
        },
        containerColor = SemanticTokens.Colors.backgroundPrimary
    ) { paddingValues ->
        EbookContent(
            ebooks = ebooks,
            sortBy = sortBy,
            showCompleted = showCompleted,
            onSortChange = { sortBy = it },
            onToggleCompleted = { showCompleted = !showCompleted },
            onEbookClick = { /* Navigate to reader */ },
            onToggleFavorite = { ebookId ->
                ebooks = ebooks.map {
                    if (it.id == ebookId) it.copy(isFavorite = !it.isFavorite)
                    else it
                }
            },
            modifier = Modifier.padding(paddingValues)
        )
    }
}

enum class EbookSort {
    Recent, Title, Author, Progress
}

@Composable
private fun EbookContent(
    ebooks: List<Ebook>,
    sortBy: EbookSort,
    showCompleted: Boolean,
    onSortChange: (EbookSort) -> Unit,
    onToggleCompleted: () -> Unit,
    onEbookClick: (Ebook) -> Unit,
    onToggleFavorite: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val sortedEbooks = when (sortBy) {
        EbookSort.Recent -> ebooks.sortedByDescending { it.lastReadTime }
        EbookSort.Title -> ebooks.sortedBy { it.title }
        EbookSort.Author -> ebooks.sortedBy { it.author }
        EbookSort.Progress -> ebooks.sortedByDescending { it.readingProgress }
    }
    
    val filteredEbooks = if (showCompleted) {
        sortedEbooks
    } else {
        sortedEbooks.filter { it.readingProgress < 1f }
    }
    
    val continueReading = filteredEbooks.filter { it.readingProgress > 0f && it.readingProgress < 1f }
    val notStarted = filteredEbooks.filter { it.readingProgress == 0f }
    val completed = filteredEbooks.filter { it.readingProgress >= 1f }
    
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(SemanticTokens.Spacing.layoutMargin),
        verticalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.layoutSectionGap)
    ) {
        // Stats summary
        item {
            AnimatedVisibility(
                visible = true,
                enter = YupiMotion.fadeScaleIn()
            ) {
                EbookStats(
                    total = ebooks.size,
                    reading = continueReading.size,
                    completed = completed.size
                )
            }
        }
        
        // Continue Reading
        if (continueReading.isNotEmpty()) {
            item {
                Text(
                    text = stringResource(R.string.ebook_continue_reading),
                    style = MaterialTheme.typography.headlineSmall,
                    color = SemanticTokens.Colors.textPrimary
                )
            }
            
            items(continueReading, key = { it.id }) { ebook ->
                AnimatedVisibility(
                    visible = true,
                    enter = YupiMotion.fadeScaleIn()
                ) {
                    EbookListItem(
                        ebook = ebook,
                        onClick = { onEbookClick(ebook) },
                        onToggleFavorite = { onToggleFavorite(ebook.id) }
                    )
                }
            }
        }
        
        // Not Started
        if (notStarted.isNotEmpty()) {
            item {
                Text(
                    text = stringResource(R.string.ebook_to_read),
                    style = MaterialTheme.typography.headlineSmall,
                    color = SemanticTokens.Colors.textPrimary
                )
            }
            
            items(notStarted, key = { it.id }) { ebook ->
                AnimatedVisibility(
                    visible = true,
                    enter = YupiMotion.fadeScaleIn()
                ) {
                    EbookListItem(
                        ebook = ebook,
                        onClick = { onEbookClick(ebook) },
                        onToggleFavorite = { onToggleFavorite(ebook.id) }
                    )
                }
            }
        }
        
        // Completed
        if (completed.isNotEmpty() && showCompleted) {
            item {
                Text(
                    text = stringResource(R.string.ebook_completed),
                    style = MaterialTheme.typography.headlineSmall,
                    color = SemanticTokens.Colors.textPrimary
                )
            }
            
            items(completed, key = { it.id }) { ebook ->
                AnimatedVisibility(
                    visible = true,
                    enter = YupiMotion.fadeScaleIn()
                ) {
                    EbookListItem(
                        ebook = ebook,
                        onClick = { onEbookClick(ebook) },
                        onToggleFavorite = { onToggleFavorite(ebook.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun EbookStats(
    total: Int,
    reading: Int,
    completed: Int
) {
    YupiCard(
        variant = YupiCardVariant.Filled,
        containerColor = SemanticTokens.Colors.accentSubtle
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            StatItem(
                label = "Total",
                value = total.toString(),
                icon = Icons.Default.MenuBook
            )
            StatItem(
                label = "Reading",
                value = reading.toString(),
                icon = Icons.Default.AutoStories
            )
            StatItem(
                label = "Completed",
                value = completed.toString(),
                icon = Icons.Default.CheckCircle
            )
        }
    }
}

@Composable
private fun StatItem(
    label: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.XS)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(SemanticTokens.IconSize.large),
            tint = SemanticTokens.Colors.accentPrimary
        )
        Text(
            text = value,
            style = YupiTextStyles.statNumber.copy(
                fontSize = YupiTextStyles.statNumber.fontSize * 0.8f
            ),
            color = SemanticTokens.Colors.textPrimary
        )
        Text(
            text = label,
            style = YupiTextStyles.statLabel,
            color = SemanticTokens.Colors.textSecondary
        )
    }
}

@Composable
private fun EbookListItem(
    ebook: Ebook,
    onClick: () -> Unit,
    onToggleFavorite: () -> Unit
) {
    YupiCard(
        onClick = onClick,
        variant = YupiCardVariant.Standard
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.MD)
        ) {
            // Book cover
            Box(
                modifier = Modifier
                    .width(80.dp)
                    .height(120.dp)
                    .clip(MaterialTheme.shapes.medium)
                    .background(SemanticTokens.Colors.accentSubtle),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.MenuBook,
                    contentDescription = null,
                    modifier = Modifier.size(32.dp),
                    tint = SemanticTokens.Colors.accentPrimary
                )
            }
            
            // Book info
            Column(
                modifier = Modifier
                    .weight(1f)
                    .height(120.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.XXS)
                ) {
                    Text(
                        text = ebook.title,
                        style = YupiTextStyles.cardTitle,
                        color = SemanticTokens.Colors.textPrimary,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = ebook.author,
                        style = YupiTextStyles.cardSubtitle,
                        color = SemanticTokens.Colors.textSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Surface(
                        shape = MaterialTheme.shapes.small,
                        color = SemanticTokens.Colors.accentSubtle
                    ) {
                        Text(
                            text = ebook.genre,
                            style = MaterialTheme.typography.labelSmall,
                            color = SemanticTokens.Colors.accentPrimary,
                            modifier = Modifier.padding(
                                horizontal = SemanticTokens.Spacing.XS,
                                vertical = SemanticTokens.Spacing.XXS
                            )
                        )
                    }
                }
                
                Column(
                    verticalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.XXS)
                ) {
                    YupiLinearProgress(
                        progress = ebook.readingProgress,
                        height = 6.dp
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (ebook.readingProgress >= 1f) {
                                "Completed"
                            } else if (ebook.readingProgress > 0f) {
                                "Page ${ebook.currentPage} of ${ebook.totalPages}"
                            } else {
                                "Not started"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = SemanticTokens.Colors.textTertiary
                        )
                        Text(
                            text = "${(ebook.readingProgress * 100).toInt()}%",
                            style = MaterialTheme.typography.labelSmall,
                            color = SemanticTokens.Colors.textTertiary
                        )
                    }
                }
            }
            
            // Favorite button
            YupiIconButton(
                onClick = onToggleFavorite,
                contentDescription = if (ebook.isFavorite) "Remove from favorites" else "Add to favorites"
            ) {
                Icon(
                    imageVector = if (ebook.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = null,
                    tint = if (ebook.isFavorite) SemanticTokens.Colors.statusError else SemanticTokens.Colors.textSecondary
                )
            }
        }
    }
}
