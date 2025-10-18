package com.yupi.read.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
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
import androidx.lifecycle.viewmodel.compose.viewModel
import com.yupi.read.R
import com.yupi.read.data.models.DashboardStats
import com.yupi.read.data.models.Ebook
import com.yupi.read.data.models.UiState
import com.yupi.read.ui.components.*
import com.yupi.read.ui.theme.YupiMotion
import com.yupi.read.ui.theme.YupiTextStyles
import com.yupi.read.ui.theme.tokens.SemanticTokens
import com.yupi.read.ui.viewmodels.DashboardViewModel

/**
 * Dashboard Screen
 * 
 * Features:
 * - Application statistics (photos, ebooks, reading time)
 * - Reading progress visualization
 * - Recent books carousel
 * - Quick actions
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    onNavigateToGallery: () -> Unit,
    onNavigateToEbooks: () -> Unit,
    onNavigateToProfile: () -> Unit,
    viewModel: DashboardViewModel = viewModel()
) {
    val statsState by viewModel.statsState.collectAsState()
    val recentBooks by viewModel.recentBooks.collectAsState()
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.dashboard_title),
                        style = MaterialTheme.typography.headlineMedium
                    )
                },
                actions = {
                    YupiIconButton(
                        onClick = onNavigateToProfile,
                        contentDescription = stringResource(R.string.cd_profile)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Person,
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
        when (val state = statsState) {
            is UiState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    YupiLoadingIndicator()
                }
            }
            is UiState.Success -> {
                DashboardContent(
                    stats = state.data,
                    recentBooks = recentBooks,
                    onNavigateToGallery = onNavigateToGallery,
                    onNavigateToEbooks = onNavigateToEbooks,
                    modifier = Modifier.padding(paddingValues)
                )
            }
            is UiState.Error -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = state.message,
                        style = MaterialTheme.typography.bodyLarge,
                        color = SemanticTokens.Colors.statusError
                    )
                }
            }
        }
    }
}

@Composable
private fun DashboardContent(
    stats: DashboardStats,
    recentBooks: List<Ebook>,
    onNavigateToGallery: () -> Unit,
    onNavigateToEbooks: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(SemanticTokens.Spacing.layoutMargin),
        verticalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.layoutSectionGap)
    ) {
        // Welcome Section
        item {
            AnimatedVisibility(
                visible = true,
                enter = YupiMotion.fadeScaleIn()
            ) {
                WelcomeSection()
            }
        }
        
        // Statistics Grid
        item {
            AnimatedVisibility(
                visible = true,
                enter = YupiMotion.fadeScaleIn()
            ) {
                StatisticsGrid(stats = stats)
            }
        }
        
        // Reading Progress
        item {
            AnimatedVisibility(
                visible = true,
                enter = YupiMotion.fadeScaleIn()
            ) {
                ReadingProgressSection(stats = stats)
            }
        }
        
        // Recent Books
        if (recentBooks.isNotEmpty()) {
            item {
                AnimatedVisibility(
                    visible = true,
                    enter = YupiMotion.fadeScaleIn()
                ) {
                    RecentBooksSection(
                        books = recentBooks,
                        onSeeAll = onNavigateToEbooks
                    )
                }
            }
        }
        
        // Quick Actions
        item {
            AnimatedVisibility(
                visible = true,
                enter = YupiMotion.fadeScaleIn()
            ) {
                QuickActionsSection(
                    onNavigateToGallery = onNavigateToGallery,
                    onNavigateToEbooks = onNavigateToEbooks
                )
            }
        }
    }
}

@Composable
private fun WelcomeSection() {
    Column(
        verticalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.componentGap)
    ) {
        Text(
            text = stringResource(R.string.dashboard_good_morning),
            style = MaterialTheme.typography.titleMedium,
            color = SemanticTokens.Colors.textSecondary
        )
        Text(
            text = stringResource(R.string.dashboard_welcome),
            style = MaterialTheme.typography.displayMedium,
            color = SemanticTokens.Colors.textPrimary
        )
    }
}

@Composable
private fun StatisticsGrid(stats: DashboardStats) {
    Column(
        verticalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.cardMargin)
    ) {
        Text(
            text = stringResource(R.string.dashboard_your_library),
            style = MaterialTheme.typography.headlineSmall,
            color = SemanticTokens.Colors.textPrimary
        )
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.layoutGap)
        ) {
            StatCard(
                title = stringResource(R.string.dashboard_photos),
                value = stats.totalPhotos.toString(),
                icon = Icons.Default.PhotoLibrary,
                modifier = Modifier.weight(1f)
            )
            StatCard(
                title = stringResource(R.string.dashboard_ebooks),
                value = stats.totalEbooks.toString(),
                icon = Icons.Default.MenuBook,
                modifier = Modifier.weight(1f)
            )
        }
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.layoutGap)
        ) {
            StatCard(
                title = stringResource(R.string.dashboard_completed),
                value = stats.completedBooks.toString(),
                icon = Icons.Default.CheckCircle,
                modifier = Modifier.weight(1f)
            )
            StatCard(
                title = stringResource(R.string.dashboard_streak),
                value = stringResource(R.string.dashboard_days).let { "${stats.currentReadingStreak} $it" },
                icon = Icons.Default.LocalFireDepartment,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun StatCard(
    title: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier = Modifier
) {
    YupiCard(
        modifier = modifier,
        variant = YupiCardVariant.Standard
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.XXS)
            ) {
                Text(
                    text = value,
                    style = YupiTextStyles.statNumber,
                    color = SemanticTokens.Colors.textPrimary
                )
                Text(
                    text = title,
                    style = YupiTextStyles.statLabel,
                    color = SemanticTokens.Colors.textSecondary
                )
            }
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(SemanticTokens.IconSize.large),
                tint = SemanticTokens.Colors.accentPrimary
            )
        }
    }
}

@Composable
private fun ReadingProgressSection(stats: DashboardStats) {
    YupiCard(
        variant = YupiCardVariant.Filled,
        containerColor = SemanticTokens.Colors.accentSubtle
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.SM)
            ) {
                Text(
                    text = stringResource(R.string.dashboard_reading_time),
                    style = MaterialTheme.typography.headlineSmall,
                    color = SemanticTokens.Colors.textPrimary
                )
                Text(
                    text = stringResource(R.string.dashboard_keep_up),
                    style = MaterialTheme.typography.bodyMedium,
                    color = SemanticTokens.Colors.textSecondary
                )
            }
            YupiReadingProgress(
                currentMinutes = stats.readingTimeMinutes,
                totalMinutes = 500,
                size = 100.dp
            )
        }
    }
}

@Composable
private fun RecentBooksSection(
    books: List<Ebook>,
    onSeeAll: () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.MD)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.dashboard_continue_reading),
                style = MaterialTheme.typography.headlineSmall,
                color = SemanticTokens.Colors.textPrimary
            )
            TextButton(onClick = onSeeAll) {
                Text(
                    text = stringResource(R.string.dashboard_see_all),
                    style = MaterialTheme.typography.labelLarge,
                    color = SemanticTokens.Colors.accentPrimary
                )
            }
        }
        
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.MD)
        ) {
            items(books) { book ->
                BookCard(book = book)
            }
        }
    }
}

@Composable
private fun BookCard(book: Ebook) {
    YupiCard(
        onClick = { /* Navigate to book */ },
        modifier = Modifier.width(160.dp),
        variant = YupiCardVariant.Standard
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.SM)
        ) {
            // Book cover placeholder
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(MaterialTheme.shapes.medium)
                    .background(SemanticTokens.Colors.accentSubtle),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.MenuBook,
                    contentDescription = null,
                    modifier = Modifier.size(48.dp),
                    tint = SemanticTokens.Colors.accentPrimary
                )
            }
            
            Text(
                text = book.title,
                style = YupiTextStyles.cardTitle,
                color = SemanticTokens.Colors.textPrimary,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            
            Text(
                text = book.author,
                style = YupiTextStyles.cardSubtitle,
                color = SemanticTokens.Colors.textSecondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            
            YupiLinearProgress(
                progress = book.readingProgress,
                height = 6.dp
            )
            
            Text(
                text = stringResource(R.string.dashboard_complete).let { "${(book.readingProgress * 100).toInt()}% $it" },
                style = MaterialTheme.typography.labelSmall,
                color = SemanticTokens.Colors.textTertiary
            )
        }
    }
}

@Composable
private fun QuickActionsSection(
    onNavigateToGallery: () -> Unit,
    onNavigateToEbooks: () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.MD)
    ) {
        Text(
            text = stringResource(R.string.dashboard_quick_actions),
            style = MaterialTheme.typography.headlineSmall,
            color = SemanticTokens.Colors.textPrimary
        )
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.MD)
        ) {
            YupiButton(
                onClick = onNavigateToGallery,
                modifier = Modifier.weight(1f),
                variant = YupiButtonVariant.Primary,
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = null
                    )
                }
            ) {
                Text(stringResource(R.string.dashboard_add_photo))
            }
            
            YupiButton(
                onClick = onNavigateToEbooks,
                modifier = Modifier.weight(1f),
                variant = YupiButtonVariant.Secondary,
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = null
                    )
                }
            ) {
                Text(stringResource(R.string.dashboard_add_book))
            }
        }
    }
}
