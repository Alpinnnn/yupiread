package com.yupi.read.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.yupi.read.R
import com.yupi.read.data.models.UserProfile
import com.yupi.read.ui.components.*
import com.yupi.read.ui.theme.YupiMotion
import com.yupi.read.ui.theme.YupiTextStyles
import com.yupi.read.ui.theme.tokens.SemanticTokens
import com.yupi.read.utils.ThemeManager
import kotlinx.coroutines.launch

/**
 * Profile Screen
 * 
 * Features:
 * - User profile information
 * - Reading statistics
 * - Settings and preferences
 * - Account management
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    onBack: () -> Unit,
    onNavigateToLanguage: () -> Unit = {},
    onNavigateToTagManagement: () -> Unit = {}
) {
    var profile by remember {
        mutableStateOf(
            UserProfile(
                name = "Alex Reader",
                email = "alex.reader@example.com",
                readingGoalMinutes = 30
            )
        )
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.profile_title),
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
                        onClick = { /* Edit profile */ },
                        contentDescription = stringResource(R.string.profile_edit)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Edit,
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
        ProfileContent(
            profile = profile,
            onUpdateGoal = { newGoal ->
                profile = profile.copy(readingGoalMinutes = newGoal)
            },
            onNavigateToLanguage = onNavigateToLanguage,
            onNavigateToTagManagement = onNavigateToTagManagement,
            modifier = Modifier.padding(paddingValues)
        )
    }
}

@Composable
private fun ProfileContent(
    profile: UserProfile,
    onUpdateGoal: (Int) -> Unit,
    onNavigateToLanguage: () -> Unit,
    onNavigateToTagManagement: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(SemanticTokens.Spacing.layoutMargin),
        verticalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.layoutSectionGap)
    ) {
        // Profile header
        item {
            AnimatedVisibility(
                visible = true,
                enter = YupiMotion.fadeScaleIn()
            ) {
                ProfileHeader(profile = profile)
            }
        }
        
        // Reading goal
        item {
            AnimatedVisibility(
                visible = true,
                enter = YupiMotion.fadeScaleIn()
            ) {
                ReadingGoalCard(
                    goalMinutes = profile.readingGoalMinutes,
                    onUpdateGoal = onUpdateGoal
                )
            }
        }
        
        // Statistics
        item {
            AnimatedVisibility(
                visible = true,
                enter = YupiMotion.fadeScaleIn()
            ) {
                ProfileStatistics()
            }
        }
        
        // Settings sections
        item {
            AnimatedVisibility(
                visible = true,
                enter = YupiMotion.fadeScaleIn()
            ) {
                SettingsSection(
                    onNavigateToLanguage = onNavigateToLanguage,
                    onNavigateToTagManagement = onNavigateToTagManagement
                )
            }
        }
        
        // About section
        item {
            AnimatedVisibility(
                visible = true,
                enter = YupiMotion.fadeScaleIn()
            ) {
                AboutSection()
            }
        }
        
        // Sign out button
        item {
            AnimatedVisibility(
                visible = true,
                enter = YupiMotion.fadeScaleIn()
            ) {
                YupiButton(
                    onClick = { /* Sign out */ },
                    modifier = Modifier.fillMaxWidth(),
                    variant = YupiButtonVariant.Danger,
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Logout,
                            contentDescription = null
                        )
                    }
                ) {
                    Text(stringResource(R.string.profile_sign_out))
                }
            }
        }
    }
}

@Composable
private fun ProfileHeader(profile: UserProfile) {
    YupiCard(
        variant = YupiCardVariant.Filled,
        containerColor = SemanticTokens.Colors.accentSubtle
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.MD),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Avatar
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(MaterialTheme.shapes.medium)
                    .background(SemanticTokens.Colors.accentPrimary),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null,
                    modifier = Modifier.size(48.dp),
                    tint = SemanticTokens.Colors.textOnAccent
                )
            }
            
            // User info
            Column(
                verticalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.XXS)
            ) {
                Text(
                    text = profile.name,
                    style = MaterialTheme.typography.headlineSmall,
                    color = SemanticTokens.Colors.textPrimary
                )
                Text(
                    text = profile.email,
                    style = MaterialTheme.typography.bodyMedium,
                    color = SemanticTokens.Colors.textSecondary
                )
                Surface(
                    shape = MaterialTheme.shapes.small,
                    color = SemanticTokens.Colors.accentPrimary.copy(alpha = 0.2f)
                ) {
                    Text(
                        text = stringResource(R.string.profile_premium_member),
                        style = MaterialTheme.typography.labelSmall,
                        color = SemanticTokens.Colors.accentPrimary,
                        modifier = Modifier.padding(
                            horizontal = SemanticTokens.Spacing.XS,
                            vertical = SemanticTokens.Spacing.XXS
                        )
                    )
                }
            }
        }
    }
}

@Composable
private fun ReadingGoalCard(
    goalMinutes: Int,
    onUpdateGoal: (Int) -> Unit
) {
    var showDialog by remember { mutableStateOf(false) }
    
    YupiCard(
        onClick = { showDialog = true },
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
                    text = stringResource(R.string.profile_daily_goal),
                    style = MaterialTheme.typography.titleMedium,
                    color = SemanticTokens.Colors.textPrimary
                )
                Text(
                    text = stringResource(R.string.profile_minutes_per_day, goalMinutes),
                    style = MaterialTheme.typography.bodyMedium,
                    color = SemanticTokens.Colors.textSecondary
                )
            }
            
            Icon(
                imageVector = Icons.Default.Edit,
                contentDescription = null,
                tint = SemanticTokens.Colors.accentPrimary
            )
        }
    }
    
    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text(stringResource(R.string.profile_set_goal_title)) },
            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.MD)
                ) {
                    Text(stringResource(R.string.profile_set_goal_message))
                    // In a real app, this would be a slider or number picker
                    Text(
                        text = stringResource(R.string.profile_minutes_per_day, goalMinutes),
                        style = MaterialTheme.typography.headlineMedium
                    )
                }
            },
            confirmButton = {
                YupiButton(
                    onClick = {
                        showDialog = false
                    },
                    variant = YupiButtonVariant.Primary
                ) {
                    Text(stringResource(R.string.profile_save))
                }
            },
            dismissButton = {
                YupiButton(
                    onClick = { showDialog = false },
                    variant = YupiButtonVariant.Tertiary
                ) {
                    Text(stringResource(R.string.profile_cancel))
                }
            }
        )
    }
}

@Composable
private fun ProfileStatistics() {
    Column(
        verticalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.MD)
    ) {
        Text(
            text = stringResource(R.string.profile_this_month),
            style = MaterialTheme.typography.headlineSmall,
            color = SemanticTokens.Colors.textPrimary
        )
        
        YupiCard(variant = YupiCardVariant.Standard) {
            Column(
                verticalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.MD)
            ) {
                StatRow(
                    label = stringResource(R.string.profile_books_read),
                    value = "3",
                    icon = Icons.AutoMirrored.Filled.MenuBook
                )
                HorizontalDivider(color = SemanticTokens.Colors.borderSubtle)
                StatRow(
                    label = stringResource(R.string.profile_reading_time),
                    value = "12h 34m",
                    icon = Icons.Default.Schedule
                )
                HorizontalDivider(color = SemanticTokens.Colors.borderSubtle)
                StatRow(
                    label = stringResource(R.string.profile_pages_read),
                    value = "847",
                    icon = Icons.Default.Description
                )
                HorizontalDivider(color = SemanticTokens.Colors.borderSubtle)
                StatRow(
                    label = stringResource(R.string.profile_current_streak),
                    value = "7 days",
                    icon = Icons.Default.LocalFireDepartment
                )
            }
        }
    }
}

@Composable
private fun StatRow(
    label: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.SM),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = SemanticTokens.Colors.accentPrimary,
                modifier = Modifier.size(SemanticTokens.IconSize.medium)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.bodyLarge,
                color = SemanticTokens.Colors.textPrimary
            )
        }
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
            color = SemanticTokens.Colors.textPrimary
        )
    }
}

@Composable
private fun SettingsSection(
    onNavigateToLanguage: () -> Unit,
    onNavigateToTagManagement: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val isDarkMode by ThemeManager.isDarkMode(context).collectAsState(initial = false)
    
    Column(
        verticalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.MD)
    ) {
        Text(
            text = stringResource(R.string.profile_settings),
            style = MaterialTheme.typography.headlineSmall,
            color = SemanticTokens.Colors.textPrimary
        )
        
        YupiCard(variant = YupiCardVariant.Standard) {
            Column(
                verticalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.MD)
            ) {
                // Theme Toggle
                ThemeToggleItem(
                    isDarkMode = isDarkMode,
                    onToggle = {
                        scope.launch {
                            ThemeManager.toggleDarkMode(context)
                        }
                    }
                )
                HorizontalDivider(color = SemanticTokens.Colors.borderSubtle)
                SettingItem(
                    label = stringResource(R.string.language_title),
                    icon = Icons.Default.Language,
                    onClick = onNavigateToLanguage
                )
                HorizontalDivider(color = SemanticTokens.Colors.borderSubtle)
                SettingItem(
                    label = stringResource(R.string.profile_notifications),
                    icon = Icons.Default.Notifications,
                    onClick = { /* Navigate to notifications settings */ }
                )
                HorizontalDivider(color = SemanticTokens.Colors.borderSubtle)
                SettingItem(
                    label = stringResource(R.string.profile_reading_preferences),
                    icon = Icons.Default.Settings,
                    onClick = { /* Navigate to reading preferences */ }
                )
                HorizontalDivider(color = SemanticTokens.Colors.borderSubtle)
                SettingItem(
                    label = stringResource(R.string.profile_storage_backup),
                    icon = Icons.Default.Cloud,
                    onClick = { /* Navigate to storage settings */ }
                )
                HorizontalDivider(color = SemanticTokens.Colors.borderSubtle)
                SettingItem(
                    label = stringResource(R.string.profile_privacy_security),
                    icon = Icons.Default.Lock,
                    onClick = { /* Navigate to privacy settings */ }
                )
                HorizontalDivider(color = SemanticTokens.Colors.borderSubtle)
                SettingItem(
                    label = "Tag Management",
                    icon = Icons.AutoMirrored.Filled.Label,
                    onClick = onNavigateToTagManagement
                )
            }
        }
    }
}

@Composable
private fun SettingItem(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = SemanticTokens.Spacing.XS),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.SM),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = SemanticTokens.Colors.accentPrimary,
                modifier = Modifier.size(SemanticTokens.IconSize.medium)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.bodyLarge,
                color = SemanticTokens.Colors.textPrimary
            )
        }
        Icon(
            imageVector = Icons.Default.ChevronRight,
            contentDescription = null,
            tint = SemanticTokens.Colors.textSecondary,
            modifier = Modifier.size(SemanticTokens.IconSize.medium)
        )
    }
}

@Composable
private fun AboutSection() {
    Column(
        verticalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.MD)
    ) {
        Text(
            text = stringResource(R.string.profile_about),
            style = MaterialTheme.typography.headlineSmall,
            color = SemanticTokens.Colors.textPrimary
        )
        
        YupiCard(variant = YupiCardVariant.Standard) {
            Column(
                verticalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.MD)
            ) {
                SettingItem(
                    label = stringResource(R.string.profile_help_support),
                    icon = Icons.AutoMirrored.Filled.Help,
                    onClick = { /* Navigate to help */ }
                )
                HorizontalDivider(color = SemanticTokens.Colors.borderSubtle)
                SettingItem(
                    label = stringResource(R.string.profile_terms_service),
                    icon = Icons.Default.Description,
                    onClick = { /* Navigate to terms */ }
                )
                HorizontalDivider(color = SemanticTokens.Colors.borderSubtle)
                SettingItem(
                    label = stringResource(R.string.profile_privacy_policy),
                    icon = Icons.Default.PrivacyTip,
                    onClick = { /* Navigate to privacy policy */ }
                )
                HorizontalDivider(color = SemanticTokens.Colors.borderSubtle)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.SM),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = null,
                            tint = SemanticTokens.Colors.accentPrimary,
                            modifier = Modifier.size(SemanticTokens.IconSize.medium)
                        )
                        Text(
                            text = stringResource(R.string.profile_version),
                            style = MaterialTheme.typography.bodyLarge,
                            color = SemanticTokens.Colors.textPrimary
                        )
                    }
                    Text(
                        text = "1.0.0",
                        style = MaterialTheme.typography.bodyMedium,
                        color = SemanticTokens.Colors.textSecondary
                    )
                }
            }
        }
    }
}

@Composable
private fun ThemeToggleItem(
    isDarkMode: Boolean,
    onToggle: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onToggle)
            .padding(vertical = SemanticTokens.Spacing.XS),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.SM),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = if (isDarkMode) Icons.Default.DarkMode else Icons.Default.LightMode,
                contentDescription = null,
                tint = SemanticTokens.Colors.accentPrimary,
                modifier = Modifier.size(SemanticTokens.IconSize.medium)
            )
            Column {
                Text(
                    text = stringResource(R.string.theme_title),
                    style = MaterialTheme.typography.bodyLarge,
                    color = SemanticTokens.Colors.textPrimary
                )
                Text(
                    text = stringResource(if (isDarkMode) R.string.theme_dark else R.string.theme_light),
                    style = MaterialTheme.typography.bodySmall,
                    color = SemanticTokens.Colors.textSecondary
                )
            }
        }
        Switch(
            checked = isDarkMode,
            onCheckedChange = { onToggle() },
            colors = SwitchDefaults.colors(
                checkedThumbColor = SemanticTokens.Colors.accentPrimary,
                checkedTrackColor = SemanticTokens.Colors.accentSubtle,
                uncheckedThumbColor = SemanticTokens.Colors.textSecondary,
                uncheckedTrackColor = SemanticTokens.Colors.surfaceSecondary
            )
        )
    }
}
