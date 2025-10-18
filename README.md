# Yupiread - Mobile Gallery & Ebook Application

A production-level mobile application built with Kotlin and Jetpack Compose, featuring a comprehensive design system, advanced component library, and award-winning UI/UX.

## 🎨 Design Philosophy

**Soft pastels + whites = serenity and clarity**

Yupiread is designed to encourage longer reading sessions and relaxed browsing through:
- Peaceful color palette with soothing psychology
- Floating paper textures with subtle shadows
- Smooth, flowing animations with no abrupt movements
- Abundant whitespace for visual breathing room

## ✨ Features

### 📊 Dashboard
- Application statistics (photos, ebooks, reading time)
- Reading progress visualization with smooth counter animations
- Recent books carousel
- Quick actions for adding content

### 🖼️ Gallery
- Photo grid with masonry layout
- Add photo functionality
- Favorites and filtering
- Photo detail views with smooth transitions

### 📚 Ebook Library
- Ebook list with reading progress indicators
- Continue reading section
- Sort and filter options
- Reading statistics

### 👤 Profile
- User profile management
- Reading goals and statistics
- Settings and preferences
- Account management

## 🎯 Design System

### Color Palette

| Color         | Hex       | Purpose        | Psychology              |
| ------------- | --------- | -------------- | ----------------------- |
| Cloud White   | `#F8F9FA` | Background     | Peaceful neutrality     |
| Stone Gray    | `#DADCE0` | Border/Surface | Stability, calm         |
| Deep Navy     | `#1C2833` | Text           | Focused and serious     |
| Lavender Mist | `#C8C5E1` | Accent         | Soothing and soft       |
| Sage Green    | `#A9D4B2` | Secondary      | Balance and refreshment |

### Typography

**Display:** SF Pro Rounded Semibold  
**Body:** Work Sans Regular

**Rules:**
- H1: 30pt / Bold / Navy
- H2: 22pt / Semibold / Navy 80%
- Body: 17pt / Regular / Navy 70%
- Caption: 14pt / Light / Lavender

### Spacing & Grid

- **Base unit:** 4pt
- **Margins:** 24pt
- **Grid:** 4-column layout
- **Whitespace:** ≥ 24pt around cards
- **Shadow:** rgba(0,0,0,0.03)

### Signature Visual Element

**Floating Paper Textures**
- Cards resemble paper sheets
- Smooth drop shadows
- 16px rounded corners
- Subtle elevation changes on interaction

## 🎬 Motion Principles

### Animation Specifications

- **Fade + Scale:** 150ms with standard easing
- **Cross-dissolve:** 300ms for navigation
- **Progress updates:** 400ms with decelerated easing
- **No abrupt movement** - everything flows smoothly

### Easing Curves

```kotlin
StandardEasing = CubicBezier(0.4, 0.0, 0.2, 1.0)
EmphasizedEasing = CubicBezier(0.2, 0.0, 0.0, 1.0)
DeceleratedEasing = CubicBezier(0.0, 0.0, 0.2, 1.0)
```

## 🏗️ Architecture

### Design Token System

**Primitive Tokens** (`PrimitiveTokens.kt`)
- Raw values: colors, spacing, durations
- Foundation layer that doesn't change based on context

**Semantic Tokens** (`SemanticTokens.kt`)
- Context-aware tokens mapped to specific use cases
- Maps primitive values to meaningful purposes

### Component Library

All components include:
- ✅ Multiple states (Default, Hover, Pressed, Disabled)
- ✅ Multiple variants for different use cases
- ✅ Smooth animations and transitions
- ✅ Full accessibility support
- ✅ Comprehensive documentation

**Core Components:**
- `YupiCard` - Signature floating paper card
- `YupiButton` - Production-grade button with all states
- `YupiProgressIndicator` - Smooth progress visualization
- `YupiTextField` - Advanced text input
- `YupiIconButton` - Icon-only button variant

### Project Structure

```
app/src/main/java/com/yupi/read/
├── data/
│   └── models/              # Data models
├── ui/
│   ├── components/          # Reusable UI components
│   ├── navigation/          # Navigation setup
│   ├── screens/             # Main screens
│   ├── theme/               # Theme and design system
│   │   ├── tokens/          # Design tokens
│   │   ├── Motion.kt        # Animation system
│   │   ├── Theme.kt         # Material theme
│   │   └── Typography.kt    # Typography system
│   └── viewmodels/          # ViewModels
└── MainActivity.kt          # Entry point
```

## 🚀 Getting Started

### Prerequisites

- Android Studio Hedgehog or later
- Kotlin 2.0.21+
- Android SDK 24+
- Gradle 8.13.0+

### Build & Run

1. Clone the repository
2. Open in Android Studio
3. Sync Gradle dependencies
4. Run on emulator or device

```bash
./gradlew assembleDebug
```

## 📦 Dependencies

- **Jetpack Compose** - Modern declarative UI
- **Material 3** - Material Design components
- **Navigation Compose** - Type-safe navigation
- **Lifecycle** - ViewModel and state management
- **Coil** - Image loading
- **DataStore** - Preferences storage
- **Room** - Local database

## ♿ Accessibility

Yupiread is built with accessibility as a core principle:

- **Semantic roles** for all interactive elements
- **Content descriptions** for screen readers
- **Keyboard navigation** support
- **High contrast** text for readability
- **Touch target sizes** meet minimum requirements (44dp)
- **Focus indicators** for navigation

## 🎨 Design Tokens Reference

### Spacing Scale
```kotlin
XXS: 4dp    XS: 8dp     SM: 12dp    MD: 16dp
LG: 24dp    XL: 32dp    XXL: 40dp   XXXL: 48dp
```

### Border Radius
```kotlin
Card: 16dp      Button: 12dp    Input: 8dp
Chip: 999dp     Dialog: 20dp    Image: 12dp
```

### Elevation
```kotlin
Card: 2dp       CardHover: 4dp  Dialog: 8dp
FAB: 16dp       BottomSheet: 4dp
```

### Duration
```kotlin
FadeIn: 150ms       CrossDissolve: 300ms
ProgressUpdate: 400ms   SlideIn: 200ms
```

## 🏆 Quality Standards

This project demonstrates:

- ✅ **Production-level code quality** with proper architecture
- ✅ **Comprehensive design system** with primitive and semantic tokens
- ✅ **Advanced component patterns** with all states and variants
- ✅ **Motion choreography** with exact easings and durations
- ✅ **Accessibility** without compromising aesthetics
- ✅ **Performance optimization** with efficient rendering
- ✅ **Portfolio-worthy** implementation quality

## 📄 License

This project is created as a demonstration of production-level Android development with Jetpack Compose.

## 🤝 Contributing

This is a demonstration project showcasing best practices in:
- Design system implementation
- Component library development
- Motion design
- Accessibility
- Code organization

---

**Built with ❤️ using Kotlin & Jetpack Compose**
