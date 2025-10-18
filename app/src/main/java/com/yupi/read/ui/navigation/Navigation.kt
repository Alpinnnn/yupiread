package com.yupi.read.ui.navigation

import android.app.Activity
import androidx.compose.animation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import kotlinx.coroutines.launch
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.res.stringResource
import com.yupi.read.R
import com.yupi.read.ui.screens.*
import com.yupi.read.ui.theme.YupiMotion
import com.yupi.read.ui.theme.tokens.SemanticTokens

/**
 * Navigation System
 * 
 * Features:
 * - Bottom navigation bar
 * - Cross-dissolve transitions
 * - Accessibility support
 */

sealed class Screen(val route: String, val titleResId: Int, val icon: ImageVector) {
    object Dashboard : Screen("dashboard", R.string.nav_dashboard, Icons.Default.Home)
    object Gallery : Screen("gallery", R.string.nav_gallery, Icons.Default.PhotoLibrary)
    object Ebooks : Screen("ebooks", R.string.nav_books, Icons.AutoMirrored.Filled.MenuBook)
    object Profile : Screen("profile", R.string.nav_profile, Icons.Default.Person)
    object Language : Screen("language", R.string.language_title, Icons.Default.Language)
    object TagManagement : Screen("tag_management", R.string.nav_profile, Icons.Default.Label)
    object ViewImage : Screen("view_image/{photoId}", R.string.nav_gallery, Icons.Default.Image) {
        fun createRoute(photoId: String) = "view_image/$photoId"
    }
}

val bottomNavItems = listOf(
    Screen.Dashboard,
    Screen.Gallery,
    Screen.Ebooks,
    Screen.Profile
)

@Composable
fun YupireadApp() {
    val navController = rememberNavController()
    val context = LocalContext.current
    val configuration = LocalConfiguration.current
    
    // This will trigger recomposition when locale changes
    val currentLocale = configuration.locales[0]
    
    Scaffold(
        bottomBar = {
            YupiBottomNavigation(navController = navController)
        },
        containerColor = SemanticTokens.Colors.backgroundPrimary
    ) { paddingValues ->
        // Use currentLocale as key to force recreation when locale changes
        key(currentLocale) {
            NavHost(
                navController = navController,
                startDestination = Screen.Dashboard.route,
                modifier = Modifier.padding(paddingValues),
                enterTransition = { YupiMotion.crossFadeIn() },
                exitTransition = { YupiMotion.crossFadeOut() },
                popEnterTransition = { YupiMotion.crossFadeIn() },
                popExitTransition = { YupiMotion.crossFadeOut() }
            ) {
            composable(Screen.Dashboard.route) {
                DashboardScreen(
                    onNavigateToGallery = {
                        navController.navigate(Screen.Gallery.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    onNavigateToEbooks = {
                        navController.navigate(Screen.Ebooks.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    onNavigateToProfile = {
                        navController.navigate(Screen.Profile.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
            
            composable(Screen.Gallery.route) {
                GalleryScreen(
                    onBack = {
                        navController.navigate(Screen.Dashboard.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    onNavigateToViewImage = { photoId ->
                        navController.navigate(Screen.ViewImage.createRoute(photoId))
                    }
                )
            }
            
            composable(Screen.Ebooks.route) {
                EbookScreen(
                    onBack = {
                        navController.navigate(Screen.Dashboard.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
            
            composable(Screen.Profile.route) {
                ProfileScreen(
                    onBack = {
                        navController.navigate(Screen.Dashboard.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    onNavigateToLanguage = {
                        navController.navigate(Screen.Language.route)
                    },
                    onNavigateToTagManagement = {
                        navController.navigate(Screen.TagManagement.route)
                    }
                )
            }
            
            composable(Screen.Language.route) {
                LanguageScreen(
                    onBack = { navController.navigateUp() }
                )
            }
            
            composable(Screen.TagManagement.route) {
                TagManagementScreen(
                    onBack = { navController.navigateUp() }
                )
            }
            
            composable(
                route = Screen.ViewImage.route,
                arguments = listOf(
                    androidx.navigation.navArgument("photoId") {
                        type = androidx.navigation.NavType.StringType
                    }
                )
            ) { backStackEntry ->
                val photoId = backStackEntry.arguments?.getString("photoId") ?: return@composable
                val context = LocalContext.current
                val scope = rememberCoroutineScope()
                val photoRepository = remember { com.yupi.read.data.repository.PhotoRepository(context) }
                val photos by photoRepository.photos.collectAsState(initial = emptyList())
                val photo = photos.find { it.id == photoId }
                
                photo?.let {
                    ViewImageScreen(
                        photo = it,
                        onBack = { navController.navigateUp() },
                        onToggleFavorite = {
                            scope.launch {
                                photoRepository.toggleFavorite(photoId)
                            }
                        },
                        onPhotoUpdated = { newUri ->
                            // Handle photo update after editing
                        }
                    )
                }
            }
            }
        }
    }
}

@Composable
fun YupiBottomNavigation(navController: NavHostController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    
    NavigationBar(
        containerColor = SemanticTokens.Colors.surfacePrimary,
        contentColor = SemanticTokens.Colors.textPrimary,
        tonalElevation = SemanticTokens.Elevation.card
    ) {
        bottomNavItems.forEach { screen ->
            val selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true
            val title = stringResource(screen.titleResId)
            
            NavigationBarItem(
                icon = {
                    Icon(
                        imageVector = screen.icon,
                        contentDescription = title,
                        modifier = Modifier.size(SemanticTokens.IconSize.medium)
                    )
                },
                label = {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.labelMedium
                    )
                },
                selected = selected,
                onClick = {
                    navController.navigate(screen.route) {
                        // Pop up to the start destination of the graph to
                        // avoid building up a large stack of destinations
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        // Avoid multiple copies of the same destination
                        launchSingleTop = true
                        // Restore state when reselecting a previously selected item
                        restoreState = true
                    }
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = SemanticTokens.Colors.accentPrimary,
                    selectedTextColor = SemanticTokens.Colors.accentPrimary,
                    indicatorColor = SemanticTokens.Colors.accentSubtle,
                    unselectedIconColor = SemanticTokens.Colors.textSecondary,
                    unselectedTextColor = SemanticTokens.Colors.textSecondary
                ),
                modifier = Modifier.semantics {
                    contentDescription = "$title tab"
                }
            )
        }
    }
}
