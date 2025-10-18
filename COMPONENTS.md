# Component Library Documentation

Complete reference for all Yupiread UI components with usage examples and best practices.

## Table of Contents

1. [YupiCard](#yupicard)
2. [YupiButton](#yupibutton)
3. [YupiProgressIndicator](#yupiprogressindicator)
4. [YupiTextField](#yupitextfield)
5. [YupiIconButton](#yupiiconbutton)

---

## YupiCard

**Location:** `ui/components/YupiCard.kt`

Signature floating paper texture component with smooth elevation changes.

### Features

- ✅ Soft shadow rgba(0,0,0,0.03)
- ✅ Rounded corners (16px radius)
- ✅ Smooth elevation changes on interaction
- ✅ All states: Default, Hover, Pressed, Disabled
- ✅ Multiple variants
- ✅ Accessibility support

### Variants

#### Standard Card
```kotlin
YupiCard(
    onClick = { /* action */ },
    variant = YupiCardVariant.Standard
) {
    Text("Standard card with white surface and subtle shadow")
}
```

#### Elevated Card
```kotlin
YupiCard(
    variant = YupiCardVariant.Elevated
) {
    Text("Higher elevation for emphasis")
}
```

#### Outlined Card
```kotlin
YupiCard(
    variant = YupiCardVariant.Outlined
) {
    Text("Border instead of shadow")
}
```

#### Filled Card
```kotlin
YupiCard(
    variant = YupiCardVariant.Filled,
    containerColor = SemanticTokens.Colors.accentSubtle
) {
    Text("Colored background for highlights")
}
```

### States

| State    | Elevation | Background | Interaction |
|----------|-----------|------------|-------------|
| Default  | 2dp       | White      | None        |
| Hover    | 4dp       | Hover tint | Pointer     |
| Pressed  | 2dp       | Pressed    | Touch       |
| Disabled | 2dp       | Disabled   | None        |

### Usage Examples

#### Clickable Card
```kotlin
YupiCard(
    onClick = { navigateToDetail() },
    modifier = Modifier.fillMaxWidth()
) {
    Column {
        Text("Card Title", style = YupiTextStyles.cardTitle)
        Text("Card subtitle", style = YupiTextStyles.cardSubtitle)
    }
}
```

#### Non-clickable Card
```kotlin
YupiCard {
    // Content without onClick - no interaction
    StatisticsContent()
}
```

#### Photo Card
```kotlin
YupiPhotoCard(
    onClick = { openPhoto() },
    modifier = Modifier
        .fillMaxWidth()
        .aspectRatio(1f)
) {
    AsyncImage(
        model = photoUri,
        contentDescription = "Photo"
    )
}
```

### Accessibility

```kotlin
YupiCard(
    onClick = { /* action */ },
    // Automatically sets role = Role.Button
    // Add content description for screen readers
) {
    // Content
}
```

---

## YupiButton

**Location:** `ui/components/YupiButton.kt`

Production-grade button component with smooth transitions and all states.

### Features

- ✅ Smooth transitions (150ms)
- ✅ All states: Default, Hover, Pressed, Disabled, Loading
- ✅ Icon support (leading/trailing)
- ✅ Three sizes
- ✅ Four variants
- ✅ Accessibility support

### Variants

#### Primary Button
```kotlin
YupiButton(
    onClick = { /* action */ },
    variant = YupiButtonVariant.Primary
) {
    Text("Primary Action")
}
```

#### Secondary Button
```kotlin
YupiButton(
    onClick = { /* action */ },
    variant = YupiButtonVariant.Secondary
) {
    Text("Secondary Action")
}
```

#### Tertiary Button
```kotlin
YupiButton(
    onClick = { /* action */ },
    variant = YupiButtonVariant.Tertiary
) {
    Text("Tertiary Action")
}
```

#### Danger Button
```kotlin
YupiButton(
    onClick = { deleteItem() },
    variant = YupiButtonVariant.Danger
) {
    Text("Delete")
}
```

### Sizes

```kotlin
// Small - 36dp height
YupiButton(
    onClick = { /* action */ },
    size = YupiButtonSize.Small
) { Text("Small") }

// Medium - 44dp height (default)
YupiButton(
    onClick = { /* action */ },
    size = YupiButtonSize.Medium
) { Text("Medium") }

// Large - 52dp height
YupiButton(
    onClick = { /* action */ },
    size = YupiButtonSize.Large
) { Text("Large") }
```

### With Icons

```kotlin
// Leading icon
YupiButton(
    onClick = { addItem() },
    leadingIcon = {
        Icon(Icons.Default.Add, contentDescription = null)
    }
) {
    Text("Add Item")
}

// Trailing icon
YupiButton(
    onClick = { openExternal() },
    trailingIcon = {
        Icon(Icons.Default.OpenInNew, contentDescription = null)
    }
) {
    Text("Open")
}

// Both icons
YupiButton(
    onClick = { /* action */ },
    leadingIcon = { Icon(Icons.Default.Download, null) },
    trailingIcon = { Icon(Icons.Default.ArrowForward, null) }
) {
    Text("Download")
}
```

### Loading State

```kotlin
var isLoading by remember { mutableStateOf(false) }

YupiButton(
    onClick = {
        isLoading = true
        // Perform async operation
    },
    loading = isLoading,
    enabled = !isLoading
) {
    Text("Submit")
}
```

### Accessibility

```kotlin
YupiButton(
    onClick = { /* action */ },
    contentDescription = "Add new photo to gallery"
) {
    Text("Add Photo")
}
```

---

## YupiProgressIndicator

**Location:** `ui/components/YupiProgressIndicator.kt`

Smooth progress visualization with reading-time counter integration.

### Features

- ✅ Smooth progress updates (400ms)
- ✅ Circular and linear variants
- ✅ Reading-time counter
- ✅ Customizable colors and sizes
- ✅ Accessibility support

### Circular Progress

```kotlin
YupiCircularProgress(
    progress = 0.75f,
    size = 120.dp,
    strokeWidth = 8.dp,
    progressColor = SemanticTokens.Colors.accentPrimary,
    showPercentage = true
)
```

### Custom Center Content

```kotlin
YupiCircularProgress(
    progress = progress,
    showPercentage = false
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("75", style = YupiTextStyles.statNumber)
        Text("Books", style = YupiTextStyles.statLabel)
    }
}
```

### Reading Progress

```kotlin
YupiReadingProgress(
    currentMinutes = 342,
    totalMinutes = 500,
    size = 120.dp
)
// Displays: "342 min" with smooth counter animation
```

### Linear Progress

```kotlin
YupiLinearProgress(
    progress = 0.65f,
    height = 4.dp,
    progressColor = SemanticTokens.Colors.accentSecondary,
    rounded = true
)
```

### Loading Indicator

```kotlin
// Indeterminate loading
YupiLoadingIndicator(
    size = 40.dp,
    color = SemanticTokens.Colors.accentPrimary
)
```

### Skeleton Loader

```kotlin
// Shimmer loading placeholder
YupiSkeleton(
    modifier = Modifier
        .fillMaxWidth()
        .height(200.dp)
)
```

### Usage in Lists

```kotlin
LazyColumn {
    items(books) { book ->
        BookCard(book) {
            YupiLinearProgress(
                progress = book.readingProgress,
                height = 6.dp
            )
        }
    }
}
```

---

## YupiTextField

**Location:** `ui/components/YupiTextField.kt`

Production-grade text input with smooth focus transitions and validation.

### Features

- ✅ Smooth focus transitions
- ✅ Error states with validation
- ✅ Helper text support
- ✅ Leading/trailing icons
- ✅ Accessibility support

### Basic Usage

```kotlin
var text by remember { mutableStateOf("") }

YupiTextField(
    value = text,
    onValueChange = { text = it },
    label = "Email",
    placeholder = "Enter your email"
)
```

### With Icons

```kotlin
YupiTextField(
    value = email,
    onValueChange = { email = it },
    label = "Email",
    leadingIcon = {
        Icon(Icons.Default.Email, contentDescription = null)
    },
    trailingIcon = {
        if (isValid) {
            Icon(Icons.Default.Check, contentDescription = "Valid")
        }
    }
)
```

### Error State

```kotlin
var text by remember { mutableStateOf("") }
var error by remember { mutableStateOf(false) }

YupiTextField(
    value = text,
    onValueChange = { 
        text = it
        error = !isValid(it)
    },
    label = "Username",
    isError = error,
    errorMessage = "Username must be at least 3 characters",
    supportingText = "Choose a unique username"
)
```

### Search Field

```kotlin
var searchQuery by remember { mutableStateOf("") }

YupiSearchField(
    value = searchQuery,
    onValueChange = { searchQuery = it },
    placeholder = "Search books...",
    onSearch = { performSearch(searchQuery) }
)
```

### Multiline

```kotlin
YupiTextField(
    value = description,
    onValueChange = { description = it },
    label = "Description",
    singleLine = false,
    minLines = 3,
    maxLines = 5
)
```

### Password Field

```kotlin
var password by remember { mutableStateOf("") }
var passwordVisible by remember { mutableStateOf(false) }

YupiTextField(
    value = password,
    onValueChange = { password = it },
    label = "Password",
    visualTransformation = if (passwordVisible) 
        VisualTransformation.None 
    else 
        PasswordVisualTransformation(),
    trailingIcon = {
        YupiIconButton(
            onClick = { passwordVisible = !passwordVisible }
        ) {
            Icon(
                if (passwordVisible) Icons.Default.VisibilityOff 
                else Icons.Default.Visibility,
                contentDescription = if (passwordVisible) "Hide" else "Show"
            )
        }
    }
)
```

---

## YupiIconButton

**Location:** `ui/components/YupiButton.kt`

Icon-only button with smooth state transitions.

### Features

- ✅ Smooth background transitions
- ✅ Multiple variants
- ✅ Proper touch targets (44dp minimum)
- ✅ Accessibility support

### Basic Usage

```kotlin
YupiIconButton(
    onClick = { /* action */ },
    contentDescription = "Settings"
) {
    Icon(Icons.Default.Settings, contentDescription = null)
}
```

### Variants

```kotlin
// Primary (colored)
YupiIconButton(
    onClick = { /* action */ },
    variant = YupiButtonVariant.Primary
) {
    Icon(Icons.Default.Favorite, contentDescription = null)
}

// Danger (for delete actions)
YupiIconButton(
    onClick = { deleteItem() },
    variant = YupiButtonVariant.Danger,
    contentDescription = "Delete item"
) {
    Icon(Icons.Default.Delete, contentDescription = null)
}
```

### In App Bars

```kotlin
TopAppBar(
    title = { Text("Screen Title") },
    navigationIcon = {
        YupiIconButton(
            onClick = { navigateBack() },
            contentDescription = "Navigate back"
        ) {
            Icon(Icons.Default.ArrowBack, contentDescription = null)
        }
    },
    actions = {
        YupiIconButton(
            onClick = { openSearch() },
            contentDescription = "Search"
        ) {
            Icon(Icons.Default.Search, contentDescription = null)
        }
        YupiIconButton(
            onClick = { openMenu() },
            contentDescription = "More options"
        ) {
            Icon(Icons.Default.MoreVert, contentDescription = null)
        }
    }
)
```

---

## Best Practices

### 1. Always Use Semantic Tokens

❌ **Don't:**
```kotlin
color = Color(0xFFC8C5E1)
```

✅ **Do:**
```kotlin
color = SemanticTokens.Colors.accentPrimary
```

### 2. Provide Content Descriptions

❌ **Don't:**
```kotlin
YupiIconButton(onClick = { /* action */ }) {
    Icon(Icons.Default.Delete, contentDescription = null)
}
```

✅ **Do:**
```kotlin
YupiIconButton(
    onClick = { deleteItem() },
    contentDescription = "Delete item"
) {
    Icon(Icons.Default.Delete, contentDescription = null)
}
```

### 3. Use Appropriate Variants

```kotlin
// Primary action
YupiButton(variant = YupiButtonVariant.Primary) { Text("Save") }

// Secondary action
YupiButton(variant = YupiButtonVariant.Secondary) { Text("Cancel") }

// Destructive action
YupiButton(variant = YupiButtonVariant.Danger) { Text("Delete") }
```

### 4. Handle Loading States

```kotlin
var isLoading by remember { mutableStateOf(false) }

YupiButton(
    onClick = {
        isLoading = true
        viewModel.saveData {
            isLoading = false
        }
    },
    loading = isLoading,
    enabled = !isLoading
) {
    Text("Save")
}
```

### 5. Maintain Touch Targets

All interactive elements automatically meet the 44dp minimum touch target size.

### 6. Use Proper Spacing

```kotlin
Column(
    verticalArrangement = Arrangement.spacedBy(
        SemanticTokens.Spacing.layoutGap
    )
) {
    // Components automatically spaced
}
```

---

## Animation Guidelines

### Fade + Scale (Default)

Most UI elements use the signature fade + scale animation:

```kotlin
AnimatedVisibility(
    visible = isVisible,
    enter = YupiMotion.fadeScaleIn(),
    exit = YupiMotion.fadeScaleOut()
) {
    YupiCard { /* content */ }
}
```

### Progress Updates

Use smooth value transitions for counters and progress:

```kotlin
val animatedProgress by animateFloatAsState(
    targetValue = progress,
    label = "Progress"
)

YupiCircularProgress(progress = animatedProgress)
```

### Navigation Transitions

Cross-dissolve for screen transitions:

```kotlin
NavHost(
    enterTransition = { YupiMotion.crossFadeIn() },
    exitTransition = { YupiMotion.crossFadeOut() }
) {
    // Destinations
}
```

---

## Accessibility Checklist

- [ ] Content descriptions for all interactive elements
- [ ] Semantic roles assigned
- [ ] Touch targets ≥ 44dp
- [ ] Color contrast ratios meet WCAG AA
- [ ] Focus indicators visible
- [ ] Screen reader tested
- [ ] Keyboard navigation supported

---

**Version:** 1.0.0  
**Last Updated:** 2025-10-08
