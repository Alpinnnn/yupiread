package com.yupi.read.ui.screens

import android.app.Activity
import android.content.Intent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.yupi.read.MainActivity
import com.yupi.read.R
import com.yupi.read.ui.components.*
import com.yupi.read.ui.theme.YupiMotion
import com.yupi.read.ui.theme.tokens.SemanticTokens
import com.yupi.read.utils.Language
import com.yupi.read.utils.LanguageManager

/**
 * Language Settings Screen
 * Allows users to change app language
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LanguageScreen(
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val currentLanguage = remember { LanguageManager.getLanguage(context) }
    var selectedLanguage by remember { mutableStateOf(currentLanguage) }
    val availableLanguages = remember { LanguageManager.getAvailableLanguages() }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.language_title),
                        style = MaterialTheme.typography.headlineMedium
                    )
                },
                navigationIcon = {
                    YupiIconButton(
                        onClick = onBack,
                        contentDescription = stringResource(R.string.cd_back)
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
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
            // Current language info
            item {
                AnimatedVisibility(
                    visible = true,
                    enter = YupiMotion.fadeScaleIn()
                ) {
                    YupiCard(
                        variant = YupiCardVariant.Filled,
                        containerColor = SemanticTokens.Colors.accentSubtle
                    ) {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.XS)
                        ) {
                            Text(
                                text = stringResource(R.string.language_current),
                                style = MaterialTheme.typography.labelMedium,
                                color = SemanticTokens.Colors.textSecondary
                            )
                            Text(
                                text = LanguageManager.getLanguageName(currentLanguage),
                                style = MaterialTheme.typography.headlineSmall,
                                color = SemanticTokens.Colors.textPrimary
                            )
                        }
                    }
                }
            }
            
            // Language selection header
            item {
                Text(
                    text = stringResource(R.string.language_change),
                    style = MaterialTheme.typography.titleMedium,
                    color = SemanticTokens.Colors.textPrimary
                )
            }
            
            // Language options
            items(availableLanguages) { language ->
                AnimatedVisibility(
                    visible = true,
                    enter = YupiMotion.fadeScaleIn()
                ) {
                    LanguageOption(
                        language = language,
                        isSelected = selectedLanguage == language.code,
                        onClick = {
                            if (selectedLanguage != language.code) {
                                selectedLanguage = language.code
                                // Set language - this will trigger AppCompatDelegate to change locale
                                LanguageManager.setLanguage(context, language.code)
                            }
                        }
                    )
                }
            }
            
            // Info text removed - not needed or can be added to strings.xml if needed
        }
    }
}

@Composable
private fun LanguageOption(
    language: Language,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    YupiCard(
        onClick = onClick,
        variant = if (isSelected) YupiCardVariant.Filled else YupiCardVariant.Standard,
        containerColor = if (isSelected) 
            SemanticTokens.Colors.accentSubtle 
        else 
            SemanticTokens.Colors.surfacePrimary
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(SemanticTokens.Spacing.MD),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = language.flag,
                    style = MaterialTheme.typography.displaySmall
                )
                Column {
                    Text(
                        text = language.name,
                        style = MaterialTheme.typography.titleMedium,
                        color = SemanticTokens.Colors.textPrimary
                    )
                    Text(
                        text = language.code.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = SemanticTokens.Colors.textTertiary
                    )
                }
            }
            
            if (isSelected) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = "Selected",
                    tint = SemanticTokens.Colors.accentPrimary,
                    modifier = Modifier.size(SemanticTokens.IconSize.medium)
                )
            }
        }
    }
}
