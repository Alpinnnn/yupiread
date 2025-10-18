# Architecture Documentation

Complete architectural overview of the Yupiread application.

## System Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                      Yupiread Application                    │
└─────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────┐
│                     Presentation Layer                       │
├─────────────────────────────────────────────────────────────┤
│  ┌──────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐   │
│  │Dashboard │  │ Gallery  │  │  Ebook   │  │ Profile  │   │
│  │  Screen  │  │  Screen  │  │  Screen  │  │  Screen  │   │
│  └──────────┘  └──────────┘  └──────────┘  └──────────┘   │
│                              │                               │
│                              ▼                               │
│  ┌────────────────────────────────────────────────────┐    │
│  │           Navigation Component                      │    │
│  │  (Bottom Nav + NavHost + Cross-Dissolve)           │    │
│  └────────────────────────────────────────────────────┘    │
└─────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────┐
│                    Component Library                         │
├─────────────────────────────────────────────────────────────┤
│  ┌──────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐   │
│  │YupiCard  │  │YupiButton│  │YupiProgress│ │YupiText  │   │
│  └──────────┘  └──────────┘  └──────────┘  │  Field   │   │
│                                              └──────────┘   │
└─────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────┐
│                      Design System                           │
├─────────────────────────────────────────────────────────────┤
│  ┌────────────────┐  ┌────────────────┐  ┌──────────────┐  │
│  │ Primitive      │  │ Semantic       │  │ Typography   │  │
│  │ Tokens         │→ │ Tokens         │  │ System       │  │
│  │ (Foundation)   │  │ (Context)      │  │              │  │
│  └────────────────┘  └────────────────┘  └──────────────┘  │
│                                                              │
│  ┌────────────────┐  ┌────────────────┐                    │
│  │ Motion         │  │ Theme          │                    │
│  │ Choreography   │  │ Configuration  │                    │
│  └────────────────┘  └────────────────┘                    │
└─────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────┐
│                      ViewModel Layer                         │
├─────────────────────────────────────────────────────────────┤
│  ┌────────────────────────────────────────────────────┐    │
│  │         DashboardViewModel                          │    │
│  │  • StateFlow<UiState<DashboardStats>>              │    │
│  │  • StateFlow<List<Ebook>>                          │    │
│  └────────────────────────────────────────────────────┘    │
└─────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────┐
│                       Data Layer                             │
├─────────────────────────────────────────────────────────────┤
│  ┌──────────────────────────────────────────────────┐      │
│  │              Data Models                          │      │
│  │  • DashboardStats  • Photo                        │      │
│  │  • Ebook          • UserProfile                   │      │
│  │  • UiState        • ReadingSession                │      │
│  └──────────────────────────────────────────────────┘      │
└─────────────────────────────────────────────────────────────┘
```

## Layer Responsibilities

### 1. Presentation Layer

**Purpose:** User interface and user interaction

**Components:**
- **Screens** - Full-screen composables
- **Navigation** - Screen routing and transitions
- **UI Logic** - User interaction handling

**Key Files:**
- `DashboardScreen.kt`
- `GalleryScreen.kt`
- `EbookScreen.kt`
- `ProfileScreen.kt`
- `Navigation.kt`

**Responsibilities:**
- ✅ Display data from ViewModels
- ✅ Handle user interactions
- ✅ Navigate between screens
- ✅ Trigger ViewModel actions
- ✅ Manage local UI state

### 2. Component Library

**Purpose:** Reusable UI building blocks

**Components:**
- **YupiCard** - Container component
- **YupiButton** - Interactive button
- **YupiProgressIndicator** - Progress visualization
- **YupiTextField** - Text input

**Key Files:**
- `YupiCard.kt`
- `YupiButton.kt`
- `YupiProgressIndicator.kt`
- `YupiTextField.kt`

**Responsibilities:**
- ✅ Provide consistent UI elements
- ✅ Handle component states
- ✅ Implement animations
- ✅ Ensure accessibility
- ✅ Follow design system

### 3. Design System

**Purpose:** Visual language and design tokens

**Subsystems:**
- **Primitive Tokens** - Raw values
- **Semantic Tokens** - Context-aware values
- **Typography** - Text styles
- **Motion** - Animation system
- **Theme** - Material theme configuration

**Key Files:**
- `PrimitiveTokens.kt`
- `SemanticTokens.kt`
- `Typography.kt`
- `Motion.kt`
- `Theme.kt`

**Responsibilities:**
- ✅ Define color palette
- ✅ Specify spacing scale
- ✅ Configure typography
- ✅ Set animation timings
- ✅ Maintain consistency

### 4. ViewModel Layer

**Purpose:** Business logic and state management

**Pattern:** MVVM (Model-View-ViewModel)

**Key Files:**
- `DashboardViewModel.kt`

**Responsibilities:**
- ✅ Manage UI state
- ✅ Handle business logic
- ✅ Expose data streams
- ✅ Process user actions
- ✅ Coordinate data operations

### 5. Data Layer

**Purpose:** Data models and data sources

**Components:**
- **Models** - Data structures
- **Repositories** - Data access (future)
- **Data Sources** - Local/Remote (future)

**Key Files:**
- `Models.kt`

**Responsibilities:**
- ✅ Define data structures
- ✅ Provide data access
- ✅ Handle data persistence
- ✅ Manage data transformations

## Data Flow

### Unidirectional Data Flow (UDF)

```
┌──────────────────────────────────────────────────────┐
│                    User Action                        │
│              (Click, Scroll, Input)                   │
└───────────────────┬──────────────────────────────────┘
                    │
                    ▼
┌──────────────────────────────────────────────────────┐
│                  UI Event                             │
│            (onClick, onValueChange)                   │
└───────────────────┬──────────────────────────────────┘
                    │
                    ▼
┌──────────────────────────────────────────────────────┐
│                 ViewModel                             │
│         • Process event                               │
│         • Update state                                │
│         • Trigger data operations                     │
└───────────────────┬──────────────────────────────────┘
                    │
                    ▼
┌──────────────────────────────────────────────────────┐
│              StateFlow Emission                       │
│         (New state published)                         │
└───────────────────┬──────────────────────────────────┘
                    │
                    ▼
┌──────────────────────────────────────────────────────┐
│              Recomposition                            │
│         (UI updates automatically)                    │
└──────────────────────────────────────────────────────┘
```

### Example Flow: Loading Dashboard

```
1. DashboardScreen composable is created
   │
   ▼
2. ViewModel.statsState is collected
   │
   ▼
3. ViewModel.loadDashboardData() executes
   │
   ▼
4. State = UiState.Loading
   │
   ▼
5. UI shows loading indicator
   │
   ▼
6. Data is fetched (mock data)
   │
   ▼
7. State = UiState.Success(data)
   │
   ▼
8. UI recomposes with data
   │
   ▼
9. Animations trigger (fade + scale)
```

## Component Architecture

### YupiCard Component

```
YupiCard
├── State Management
│   ├── InteractionSource (hover, press)
│   ├── Current state (Default/Hover/Pressed/Disabled)
│   └── Animated elevation
│
├── Variants
│   ├── Standard (white + shadow)
│   ├── Elevated (higher elevation)
│   ├── Outlined (border)
│   └── Filled (colored background)
│
├── Behavior
│   ├── onClick handler (optional)
│   ├── Elevation animation (150ms)
│   └── Color transitions (150ms)
│
└── Accessibility
    ├── Semantic role (Button if clickable)
    └── Content description
```

### YupiButton Component

```
YupiButton
├── State Management
│   ├── InteractionSource
│   ├── Loading state
│   └── Enabled state
│
├── Variants
│   ├── Primary (filled)
│   ├── Secondary (outlined)
│   ├── Tertiary (text)
│   └── Danger (destructive)
│
├── Sizes
│   ├── Small (36dp)
│   ├── Medium (44dp)
│   └── Large (52dp)
│
├── Icons
│   ├── Leading icon (optional)
│   └── Trailing icon (optional)
│
└── Animations
    ├── Color transitions (150ms)
    ├── Elevation changes
    └── Loading indicator
```

## Navigation Architecture

### Navigation Graph

```
NavHost (startDestination = "dashboard")
│
├── dashboard
│   ├── Enter: crossFadeIn()
│   ├── Exit: crossFadeOut()
│   └── Actions:
│       ├── → gallery
│       ├── → ebooks
│       └── → profile
│
├── gallery
│   ├── Enter: crossFadeIn()
│   ├── Exit: crossFadeOut()
│   └── Actions:
│       └── ← dashboard
│
├── ebooks
│   ├── Enter: crossFadeIn()
│   ├── Exit: crossFadeOut()
│   └── Actions:
│       └── ← dashboard
│
└── profile
    ├── Enter: crossFadeIn()
    ├── Exit: crossFadeOut()
    └── Actions:
        └── ← dashboard
```

### Bottom Navigation

```
NavigationBar
├── Dashboard Tab
│   ├── Icon: Home
│   ├── Label: "Dashboard"
│   └── Route: "dashboard"
│
├── Gallery Tab
│   ├── Icon: PhotoLibrary
│   ├── Label: "Gallery"
│   └── Route: "gallery"
│
├── Ebooks Tab
│   ├── Icon: MenuBook
│   ├── Label: "Books"
│   └── Route: "ebooks"
│
└── Profile Tab
    ├── Icon: Person
    ├── Label: "Profile"
    └── Route: "profile"
```

## Design Token Flow

### Token Hierarchy

```
Primitive Tokens (Raw Values)
        │
        ├─→ Colors
        │   ├─→ CloudWhite = #F8F9FA
        │   ├─→ LavenderMist = #C8C5E1
        │   └─→ ...
        │
        ├─→ Spacing
        │   ├─→ MD = 16dp
        │   ├─→ LG = 24dp
        │   └─→ ...
        │
        └─→ Duration
            ├─→ Fast = 150ms
            └─→ ...
            
        ▼

Semantic Tokens (Context-Aware)
        │
        ├─→ Colors
        │   ├─→ accentPrimary = LavenderMist
        │   ├─→ textPrimary = DeepNavy
        │   └─→ ...
        │
        ├─→ Spacing
        │   ├─→ layoutMargin = LG (24dp)
        │   ├─→ cardPadding = LG (24dp)
        │   └─→ ...
        │
        └─→ Duration
            ├─→ fadeIn = Fast (150ms)
            └─→ ...
            
        ▼

Components (Use Semantic Tokens)
        │
        ├─→ YupiCard
        │   ├─→ color = accentPrimary
        │   ├─→ padding = cardPadding
        │   └─→ animation = fadeIn
        │
        └─→ YupiButton
            ├─→ color = interactivePrimary
            └─→ ...
```

## State Management

### ViewModel State Pattern

```kotlin
// State definition
data class ScreenState(
    val isLoading: Boolean = false,
    val data: List<Item> = emptyList(),
    val error: String? = null
)

// ViewModel
class ScreenViewModel : ViewModel() {
    private val _state = MutableStateFlow(ScreenState())
    val state: StateFlow<ScreenState> = _state.asStateFlow()
    
    fun loadData() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)
            // Load data
            _state.value = _state.value.copy(
                isLoading = false,
                data = result
            )
        }
    }
}

// Screen
@Composable
fun Screen(viewModel: ScreenViewModel) {
    val state by viewModel.state.collectAsState()
    
    when {
        state.isLoading -> LoadingView()
        state.error != null -> ErrorView(state.error)
        else -> ContentView(state.data)
    }
}
```

## Animation System

### Animation Hierarchy

```
YupiMotion (Animation System)
│
├── Easing Curves
│   ├── StandardEasing (0.4, 0.0, 0.2, 1.0)
│   ├── EmphasizedEasing (0.2, 0.0, 0.0, 1.0)
│   ├── DeceleratedEasing (0.0, 0.0, 0.2, 1.0)
│   └── AcceleratedEasing (0.4, 0.0, 1.0, 1.0)
│
├── Animation Specs
│   ├── fadeScaleSpec() → 150ms + StandardEasing
│   ├── crossDissolveSpec() → 300ms + EmphasizedEasing
│   ├── progressSpec() → 400ms + DeceleratedEasing
│   └── slideSpec() → 200ms + DeceleratedEasing
│
├── Enter Transitions
│   ├── fadeScaleIn() → fade + scale from 0.92
│   ├── crossFadeIn() → fade only
│   ├── slideInFromRight() → slide + fade
│   └── slideInFromLeft() → slide + fade
│
└── Exit Transitions
    ├── fadeScaleOut() → fade + scale to 0.92
    ├── crossFadeOut() → fade only
    ├── slideOutToLeft() → slide + fade
    └── slideOutToRight() → slide + fade
```

## Accessibility Architecture

### Accessibility Layers

```
Component Level
├── Semantic Roles
│   ├── Role.Button
│   ├── Role.Image
│   └── Role.Tab
│
├── Content Descriptions
│   ├── Icon descriptions
│   ├── Button labels
│   └── Screen reader text
│
└── State Announcements
    ├── Loading states
    ├── Error messages
    └── Success confirmations

Layout Level
├── Touch Targets
│   └── Minimum 44dp × 44dp
│
├── Focus Indicators
│   ├── Border color changes
│   └── Elevation changes
│
└── Text Contrast
    ├── WCAG AA compliance
    └── Readable font sizes

Navigation Level
├── Screen Titles
├── Tab Labels
└── Back Navigation
```

## Performance Optimization

### Recomposition Optimization

```
Stable Keys
├── LazyColumn items(key = { it.id })
├── LazyRow items(key = { it.id })
└── Prevents unnecessary recomposition

Remember
├── remember { expensive calculation }
├── remember(key) { derived state }
└── Caches across recompositions

Derived State
├── remember(data, filter) { filtered data }
└── Only recalculates when dependencies change

Stable Collections
├── Use immutable lists
├── Use data classes
└── Avoid mutable state in composition
```

## Future Architecture Enhancements

### Planned Additions

1. **Repository Layer**
   ```
   ViewModel → Repository → DataSource
   ```

2. **Dependency Injection**
   ```
   Hilt/Koin for dependency management
   ```

3. **Use Cases**
   ```
   ViewModel → UseCase → Repository
   ```

4. **Data Persistence**
   ```
   Room Database + DataStore
   ```

5. **Network Layer**
   ```
   Retrofit + OkHttp
   ```

---

**Architecture Version:** 1.0.0  
**Pattern:** MVVM with Unidirectional Data Flow  
**UI Framework:** Jetpack Compose  
**State Management:** StateFlow  
**Navigation:** Navigation Compose
