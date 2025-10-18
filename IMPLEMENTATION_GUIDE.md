# Implementation Guide

A comprehensive guide for implementing production-level features in Yupiread.

## Table of Contents

1. [Project Setup](#project-setup)
2. [Adding New Screens](#adding-new-screens)
3. [Creating Custom Components](#creating-custom-components)
4. [Implementing Data Layer](#implementing-data-layer)
5. [Performance Optimization](#performance-optimization)
6. [Testing Strategy](#testing-strategy)

---

## Project Setup

### Initial Configuration

The project is configured with:
- **Kotlin 2.0.21** with Compose compiler plugin
- **Jetpack Compose** with Material 3
- **Navigation Compose** for type-safe navigation
- **Version Catalog** for dependency management

### Build Configuration

All dependencies are managed through `gradle/libs.versions.toml`:

```toml
[versions]
compose-bom = "2024.12.01"
kotlin = "2.0.21"

[libraries]
androidx-compose-bom = { group = "androidx.compose", name = "compose-bom", version.ref = "composeBom" }
```

### Theme Setup

The app uses a custom theme defined in `ui/theme/Theme.kt`:

```kotlin
YupireadTheme {
    // Your app content
}
```

---

## Adding New Screens

### Step 1: Create Screen Composable

Create a new file in `ui/screens/`:

```kotlin
// ui/screens/NewFeatureScreen.kt
package com.yupi.read.ui.screens

import androidx.compose.material3.*
import androidx.compose.runtime.*
import com.yupi.read.ui.components.*
import com.yupi.read.ui.theme.tokens.SemanticTokens

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewFeatureScreen(
    onBack: () -> Unit,
    viewModel: NewFeatureViewModel = viewModel()
) {
    val state by viewModel.state.collectAsState()
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("New Feature") },
                navigationIcon = {
                    YupiIconButton(
                        onClick = onBack,
                        contentDescription = "Back"
                    ) {
                        Icon(Icons.Default.ArrowBack, null)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = SemanticTokens.Colors.backgroundPrimary
                )
            )
        },
        containerColor = SemanticTokens.Colors.backgroundPrimary
    ) { paddingValues ->
        NewFeatureContent(
            state = state,
            modifier = Modifier.padding(paddingValues)
        )
    }
}

@Composable
private fun NewFeatureContent(
    state: NewFeatureState,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(SemanticTokens.Spacing.layoutMargin),
        verticalArrangement = Arrangement.spacedBy(
            SemanticTokens.Spacing.layoutSectionGap
        )
    ) {
        // Your content
    }
}
```

### Step 2: Create ViewModel

```kotlin
// ui/viewmodels/NewFeatureViewModel.kt
package com.yupi.read.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class NewFeatureState(
    val isLoading: Boolean = false,
    val data: List<Item> = emptyList(),
    val error: String? = null
)

class NewFeatureViewModel : ViewModel() {
    private val _state = MutableStateFlow(NewFeatureState())
    val state: StateFlow<NewFeatureState> = _state.asStateFlow()
    
    init {
        loadData()
    }
    
    private fun loadData() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)
            try {
                // Load data
                val data = repository.getData()
                _state.value = _state.value.copy(
                    isLoading = false,
                    data = data
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = e.message
                )
            }
        }
    }
}
```

### Step 3: Add to Navigation

Update `ui/navigation/Navigation.kt`:

```kotlin
// Add to Screen sealed class
sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    // ... existing screens
    object NewFeature : Screen("new_feature", "New Feature", Icons.Default.NewReleases)
}

// Add to NavHost
NavHost(...) {
    // ... existing composables
    
    composable(Screen.NewFeature.route) {
        NewFeatureScreen(
            onBack = { navController.navigateUp() }
        )
    }
}
```

---

## Creating Custom Components

### Component Template

```kotlin
// ui/components/YupiCustomComponent.kt
package com.yupi.read.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.yupi.read.ui.theme.tokens.SemanticTokens

/**
 * YupiCustomComponent - Brief description
 * 
 * Features:
 * - Feature 1
 * - Feature 2
 * - All states: Default, Hover, Pressed, Disabled
 * - Accessibility support
 */

enum class CustomComponentVariant {
    Primary,
    Secondary
}

@Composable
fun YupiCustomComponent(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: CustomComponentVariant = CustomComponentVariant.Primary,
    enabled: Boolean = true,
    contentDescription: String? = null,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
    content: @Composable () -> Unit
) {
    val isHovered by interactionSource.collectIsHoveredAsState()
    val isPressed by interactionSource.collectIsPressedAsState()
    
    // Animated colors based on state
    val backgroundColor by animateColorAsState(
        targetValue = when {
            !enabled -> SemanticTokens.Colors.surfaceDisabled
            isPressed -> SemanticTokens.Colors.surfacePressed
            isHovered -> SemanticTokens.Colors.surfaceHover
            else -> SemanticTokens.Colors.surfacePrimary
        },
        label = "BackgroundColor"
    )
    
    // Component implementation
    Surface(
        onClick = onClick,
        modifier = modifier.semantics {
            contentDescription?.let { this.contentDescription = it }
        },
        enabled = enabled,
        color = backgroundColor,
        interactionSource = interactionSource
    ) {
        content()
    }
}
```

### Component Checklist

- [ ] All states implemented (Default, Hover, Pressed, Disabled)
- [ ] Smooth transitions (150ms with appropriate easing)
- [ ] Accessibility attributes (role, contentDescription)
- [ ] Touch targets ≥ 44dp
- [ ] Uses semantic tokens (not primitive)
- [ ] Documentation with KDoc
- [ ] Usage examples in comments
- [ ] Variants for different use cases

---

## Implementing Data Layer

### Step 1: Define Data Models

```kotlin
// data/models/YourModel.kt
package com.yupi.read.data.models

data class YourModel(
    val id: String,
    val title: String,
    val description: String,
    val createdAt: Long = System.currentTimeMillis()
)
```

### Step 2: Create Repository Interface

```kotlin
// data/repository/YourRepository.kt
package com.yupi.read.data.repository

import com.yupi.read.data.models.YourModel
import kotlinx.coroutines.flow.Flow

interface YourRepository {
    fun getAll(): Flow<List<YourModel>>
    suspend fun getById(id: String): YourModel?
    suspend fun insert(item: YourModel)
    suspend fun update(item: YourModel)
    suspend fun delete(id: String)
}
```

### Step 3: Implement Repository

```kotlin
// data/repository/YourRepositoryImpl.kt
package com.yupi.read.data.repository

import com.yupi.read.data.models.YourModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class YourRepositoryImpl : YourRepository {
    private val items = mutableListOf<YourModel>()
    
    override fun getAll(): Flow<List<YourModel>> = flow {
        emit(items.toList())
    }
    
    override suspend fun getById(id: String): YourModel? {
        return items.find { it.id == id }
    }
    
    override suspend fun insert(item: YourModel) {
        items.add(item)
    }
    
    override suspend fun update(item: YourModel) {
        val index = items.indexOfFirst { it.id == item.id }
        if (index != -1) {
            items[index] = item
        }
    }
    
    override suspend fun delete(id: String) {
        items.removeIf { it.id == id }
    }
}
```

### Step 4: Use in ViewModel

```kotlin
class YourViewModel(
    private val repository: YourRepository
) : ViewModel() {
    
    val items = repository.getAll()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    
    fun addItem(item: YourModel) {
        viewModelScope.launch {
            repository.insert(item)
        }
    }
}
```

---

## Performance Optimization

### 1. Efficient List Rendering

```kotlin
LazyColumn {
    items(
        items = itemList,
        key = { item -> item.id }  // Stable keys for recomposition
    ) { item ->
        ItemCard(item)
    }
}
```

### 2. Remember Expensive Calculations

```kotlin
@Composable
fun ExpensiveComponent(data: List<Item>) {
    val processedData = remember(data) {
        // Expensive calculation only runs when data changes
        data.map { processItem(it) }
    }
    
    // Use processedData
}
```

### 3. Derived State

```kotlin
@Composable
fun FilteredList(items: List<Item>, filter: String) {
    val filteredItems = remember(items, filter) {
        items.filter { it.name.contains(filter, ignoreCase = true) }
    }
    
    LazyColumn {
        items(filteredItems) { item ->
            ItemCard(item)
        }
    }
}
```

### 4. Image Loading Optimization

```kotlin
AsyncImage(
    model = ImageRequest.Builder(LocalContext.current)
        .data(imageUrl)
        .crossfade(true)
        .memoryCacheKey(imageUrl)
        .diskCacheKey(imageUrl)
        .build(),
    contentDescription = "Image",
    modifier = Modifier.fillMaxWidth()
)
```

### 5. Avoid Unnecessary Recomposition

```kotlin
// Bad - creates new lambda on every recomposition
YupiButton(onClick = { viewModel.doSomething() }) {
    Text("Click")
}

// Good - stable reference
val onClick = remember { { viewModel.doSomething() } }
YupiButton(onClick = onClick) {
    Text("Click")
}
```

---

## Testing Strategy

### Unit Tests

```kotlin
// Test ViewModels
class DashboardViewModelTest {
    
    @Test
    fun `loadDashboardData updates state correctly`() = runTest {
        val viewModel = DashboardViewModel()
        
        // Wait for initial load
        advanceUntilIdle()
        
        val state = viewModel.statsState.value
        assertTrue(state is UiState.Success)
    }
}
```

### UI Tests

```kotlin
@Test
fun dashboardScreen_displaysStatistics() {
    composeTestRule.setContent {
        YupireadTheme {
            DashboardScreen(
                onNavigateToGallery = {},
                onNavigateToEbooks = {},
                onNavigateToProfile = {}
            )
        }
    }
    
    composeTestRule
        .onNodeWithText("Dashboard")
        .assertIsDisplayed()
}
```

### Accessibility Tests

```kotlin
@Test
fun button_hasContentDescription() {
    composeTestRule.setContent {
        YupiButton(
            onClick = {},
            contentDescription = "Add photo"
        ) {
            Text("Add")
        }
    }
    
    composeTestRule
        .onNode(hasContentDescription("Add photo"))
        .assertExists()
}
```

---

## Common Patterns

### Loading States

```kotlin
when (val state = uiState) {
    is UiState.Loading -> {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            YupiLoadingIndicator()
        }
    }
    is UiState.Success -> {
        Content(data = state.data)
    }
    is UiState.Error -> {
        ErrorMessage(message = state.message)
    }
}
```

### Pull to Refresh

```kotlin
val pullRefreshState = rememberPullRefreshState(
    refreshing = isRefreshing,
    onRefresh = { viewModel.refresh() }
)

Box(Modifier.pullRefresh(pullRefreshState)) {
    LazyColumn {
        // Content
    }
    
    PullRefreshIndicator(
        refreshing = isRefreshing,
        state = pullRefreshState,
        modifier = Modifier.align(Alignment.TopCenter)
    )
}
```

### Dialog Pattern

```kotlin
var showDialog by remember { mutableStateOf(false) }

YupiButton(onClick = { showDialog = true }) {
    Text("Show Dialog")
}

if (showDialog) {
    AlertDialog(
        onDismissRequest = { showDialog = false },
        title = { Text("Confirm Action") },
        text = { Text("Are you sure?") },
        confirmButton = {
            YupiButton(
                onClick = {
                    performAction()
                    showDialog = false
                }
            ) {
                Text("Confirm")
            }
        },
        dismissButton = {
            YupiButton(
                onClick = { showDialog = false },
                variant = YupiButtonVariant.Tertiary
            ) {
                Text("Cancel")
            }
        }
    )
}
```

---

## Troubleshooting

### Common Issues

#### 1. Compose Version Mismatch

**Error:** `Incompatible Compose versions`

**Solution:** Ensure all Compose dependencies use the same BOM version:
```kotlin
implementation(platform(libs.androidx.compose.bom))
```

#### 2. Animation Not Smooth

**Problem:** Animations appear choppy

**Solution:** 
- Check for expensive operations in composition
- Use `remember` for calculations
- Profile with Layout Inspector

#### 3. State Not Updating

**Problem:** UI doesn't update when state changes

**Solution:**
- Ensure using `MutableState` or `StateFlow`
- Verify `collectAsState()` is called
- Check recomposition scope

---

## Best Practices Summary

1. **Always use semantic tokens** instead of hardcoded values
2. **Provide content descriptions** for all interactive elements
3. **Use stable keys** in LazyColumn/LazyRow
4. **Remember expensive calculations**
5. **Handle all states** (Loading, Success, Error)
6. **Test accessibility** with screen readers
7. **Profile performance** regularly
8. **Follow naming conventions** (YupiComponent pattern)
9. **Document components** with KDoc
10. **Write tests** for critical paths

---

**Version:** 1.0.0  
**Last Updated:** 2025-10-08
