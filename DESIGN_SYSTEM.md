# Yupiread Design System Documentation

## Overview

The Yupiread design system is a comprehensive, production-level system built on a foundation of **primitive** and **semantic** tokens, ensuring consistency, scalability, and maintainability across the entire application.

## Design Token Architecture

### Two-Tier Token System

```
Primitive Tokens (Foundation)
        ↓
Semantic Tokens (Context-Aware)
        ↓
    Components
        ↓
      Screens
```

### 1. Primitive Tokens

**Location:** `ui/theme/tokens/PrimitiveTokens.kt`

Raw, unchanging values that form the foundation of the design system.

#### Color Primitives

```kotlin
// Brand Colors
CloudWhite = #F8F9FA
StoneGray = #DADCE0
DeepNavy = #1C2833
LavenderMist = #C8C5E1
SageGreen = #A9D4B2

// Extended Palette (with opacity variants)
DeepNavy90, DeepNavy80, DeepNavy70, DeepNavy50, DeepNavy30, DeepNavy10
LavenderMist90, LavenderMist70, LavenderMist50, LavenderMist30, LavenderMist10
SageGreen90, SageGreen70, SageGreen50, SageGreen30, SageGreen10
```

#### Spacing Primitives (4pt base unit)

```kotlin
None: 0dp      XXS: 4dp      XS: 8dp       SM: 12dp
MD: 16dp       LG: 24dp      XL: 32dp      XXL: 40dp
XXXL: 48dp     Huge: 64dp    Massive: 80dp
```

#### Border Radius Primitives

```kotlin
None: 0dp      XS: 4dp       SM: 8dp       MD: 12dp
LG: 16dp       XL: 20dp      XXL: 24dp     Round: 999dp
```

#### Elevation Primitives

```kotlin
None: 0dp      Level1: 1dp   Level2: 2dp   Level3: 4dp
Level4: 8dp    Level5: 16dp
```

#### Duration Primitives (milliseconds)

```kotlin
Instant: 0     Quick: 100    Fast: 150     Normal: 200
Moderate: 300  Slow: 400     VerySlow: 500 Leisurely: 700
```

### 2. Semantic Tokens

**Location:** `ui/theme/tokens/SemanticTokens.kt`

Context-aware tokens that map primitive values to specific use cases.

#### Semantic Color Mapping

```kotlin
// Background
backgroundPrimary = CloudWhite
backgroundSecondary = White
backgroundElevated = White

// Surface (Cards, Sheets)
surfacePrimary = White
surfaceHover = StoneGray10
surfacePressed = StoneGray30

// Text
textPrimary = DeepNavy
textSecondary = DeepNavy80
textTertiary = DeepNavy70
textOnAccent = White

// Accent
accentPrimary = LavenderMist
accentSecondary = SageGreen
accentHover = LavenderMist90
accentPressed = LavenderMist70
```

#### Semantic Spacing

```kotlin
// Layout
layoutMargin: 24dp
layoutPadding: 16dp
layoutGap: 16dp
layoutSectionGap: 32dp

// Card
cardPadding: 24dp
cardGap: 16dp
cardMargin: 24dp (abundant whitespace)

// Button
buttonPaddingHorizontal: 24dp
buttonPaddingVertical: 12dp
```

#### Semantic Border Radius

```kotlin
card: 16dp          // Signature paper card
button: 12dp
input: 8dp
chip: 999dp         // Fully rounded
dialog: 20dp
```

## Typography System

**Location:** `ui/theme/Typography.kt`

### Font Families

- **Display:** SF Pro Rounded (System default)
- **Body:** Work Sans (System default)

### Type Scale

```kotlin
// Display Styles (SF Pro Rounded)
displayMedium: 30pt / Bold / Navy           // H1
displaySmall: 26pt / SemiBold / Navy

// Headline Styles
headlineMedium: 22pt / SemiBold / Navy 80%  // H2
headlineSmall: 20pt / SemiBold / Navy 80%

// Body Styles (Work Sans)
bodyLarge: 17pt / Regular / Navy 70%        // Body
bodyMedium: 15pt / Regular / Navy 70%

// Label Styles
labelMedium: 14pt / Light / Lavender        // Caption
labelSmall: 12pt / Light / Lavender
```

### Custom Text Styles

```kotlin
statNumber: 32pt / Bold / Navy
statLabel: 13pt / Regular / Navy 70%
cardTitle: 18pt / SemiBold / Navy
cardSubtitle: 14pt / Regular / Navy 70%
buttonText: 15pt / Medium / Navy
```

## Motion System

**Location:** `ui/theme/Motion.kt`

### Easing Curves

#### Standard Easing
```kotlin
CubicBezier(0.4, 0.0, 0.2, 1.0)
```
**Use:** General UI transitions, cards appearing

#### Emphasized Easing
```kotlin
CubicBezier(0.2, 0.0, 0.0, 1.0)
```
**Use:** Important state changes, navigation

#### Decelerated Easing
```kotlin
CubicBezier(0.0, 0.0, 0.2, 1.0)
```
**Use:** Elements entering the screen

#### Accelerated Easing
```kotlin
CubicBezier(0.4, 0.0, 1.0, 1.0)
```
**Use:** Elements leaving the screen

### Animation Durations

```kotlin
fadeIn: 150ms           // Signature transition
fadeOut: 150ms
scaleIn: 150ms
scaleOut: 150ms
slideIn: 200ms
slideOut: 200ms
crossDissolve: 300ms    // Navigation
progressUpdate: 400ms   // Smooth counter
```

### Signature Animations

#### Fade + Scale (150ms)
```kotlin
fadeIn(150ms) + scaleIn(initialScale = 0.92f, 150ms)
```
**Use:** Cards, dialogs, most UI elements

#### Cross-Dissolve (300ms)
```kotlin
fadeIn(300ms) with emphasized easing
```
**Use:** Navigation transitions between screens

#### Progress Update (400ms)
```kotlin
animateFloatAsState(targetValue, 400ms, decelerated easing)
```
**Use:** Reading time counter, progress circles

## Component Patterns

### Component States

All components support these states:
- **Default** - Normal, interactive state
- **Hover** - Mouse/pointer over element
- **Pressed** - Active touch/click
- **Disabled** - Non-interactive state
- **Loading** - Processing state (where applicable)

### Component Variants

#### YupiCard Variants

```kotlin
Standard    // White surface, subtle shadow
Elevated    // Higher elevation for emphasis
Outlined    // Border instead of shadow
Filled      // Colored background
```

#### YupiButton Variants

```kotlin
Primary     // Filled with accent color
Secondary   // Outlined with accent color
Tertiary    // Text-only minimal style
Danger      // For destructive actions
```

#### YupiButton Sizes

```kotlin
Small       // 36dp height, compact padding
Medium      // 44dp height, standard padding
Large       // 52dp height, generous padding
```

### Accessibility Features

All components include:

1. **Semantic Roles**
   ```kotlin
   .semantics { role = Role.Button }
   ```

2. **Content Descriptions**
   ```kotlin
   contentDescription = "Add Photo"
   ```

3. **Touch Targets**
   - Minimum 44dp × 44dp for all interactive elements

4. **Focus Indicators**
   - Visible focus states with color changes
   - Border width increases on focus

5. **Screen Reader Support**
   - Meaningful labels for all elements
   - State announcements for dynamic content

## Layout Principles

### Grid System

- **4-column grid** for simplicity
- **24pt margins** on all sides
- **16pt gap** between elements
- **32pt gap** between sections

### Whitespace Rules

- **Minimum 24pt** around cards
- **Abundant whitespace** for visual breathing room
- Never less than 16pt between interactive elements

### Card Layout

```kotlin
YupiCard {
    padding: 24dp           // Internal padding
    gap: 16dp              // Between child elements
    margin: 24dp           // External spacing
    borderRadius: 16dp     // Rounded corners
    elevation: 2dp         // Subtle shadow
}
```

## Shadow System

### Signature Shadow

```kotlin
color: rgba(0, 0, 0, 0.03)
blur: Based on elevation
spread: 0
```

### Elevation Mapping

```kotlin
Card: 2dp elevation
CardHover: 4dp elevation
Dialog: 8dp elevation
FAB: 16dp elevation
```

## Color Psychology

### Cloud White (#F8F9FA)
**Purpose:** Background  
**Psychology:** Peaceful neutrality, creates a calm canvas

### Stone Gray (#DADCE0)
**Purpose:** Borders, surfaces  
**Psychology:** Stability and calm, subtle definition

### Deep Navy (#1C2833)
**Purpose:** Text  
**Psychology:** Focused and serious, excellent readability

### Lavender Mist (#C8C5E1)
**Purpose:** Primary accent  
**Psychology:** Soothing and soft, encourages relaxation

### Sage Green (#A9D4B2)
**Purpose:** Secondary accent  
**Psychology:** Balance and refreshment, natural harmony

## Usage Guidelines

### When to Use Primitive Tokens

❌ **Don't use directly in components**
```kotlin
// Bad
color = PrimitiveTokens.Colors.LavenderMist
```

✅ **Use semantic tokens instead**
```kotlin
// Good
color = SemanticTokens.Colors.accentPrimary
```

### When to Create New Semantic Tokens

Create new semantic tokens when:
1. A new use case emerges
2. Context-specific meaning is needed
3. Multiple components share the same purpose

### Component Development Checklist

- [ ] All states implemented (Default, Hover, Pressed, Disabled)
- [ ] Smooth transitions between states (150ms)
- [ ] Accessibility attributes added
- [ ] Content descriptions provided
- [ ] Touch targets meet 44dp minimum
- [ ] Semantic tokens used (not primitive)
- [ ] Documentation added
- [ ] Edge cases handled

## Performance Optimization

### Animation Performance

1. **Use `animateFloatAsState`** for smooth value transitions
2. **Limit simultaneous animations** to maintain 60fps
3. **Use `remember`** for interaction sources
4. **Avoid nested animations** when possible

### Rendering Optimization

1. **Stable keys** for LazyColumn/LazyRow items
2. **Minimal recomposition** with proper state management
3. **Efficient shadow rendering** with appropriate elevation
4. **Image loading** with Coil for caching

## Testing Considerations

### Visual Regression Testing

Test these scenarios:
- All component states
- Light/dark mode (if applicable)
- Different screen sizes
- Accessibility mode
- Animation completion

### Accessibility Testing

- Screen reader navigation
- Keyboard navigation
- Touch target sizes
- Color contrast ratios
- Focus indicators

## Future Enhancements

Potential additions to the design system:

1. **Dark Mode Support**
   - Create dark color palette
   - Update semantic tokens for dark theme
   - Test all components in dark mode

2. **Responsive Breakpoints**
   - Tablet layouts
   - Landscape orientations
   - Foldable device support

3. **Additional Components**
   - Bottom sheets
   - Dialogs and modals
   - Snackbars and toasts
   - Date/time pickers

4. **Animation Library**
   - Shared element transitions
   - Page transitions
   - Micro-interactions

---

**Version:** 1.0.0  
**Last Updated:** 2025-10-08  
**Maintained by:** Yupiread Design Team
