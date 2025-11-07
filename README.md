# Georgian Alphabets AI 🇬🇪

[![Android](https://img.shields.io/badge/Platform-Android-green.svg)](https://www.android.com/)
[![Kotlin](https://img.shields.io/badge/Language-Kotlin-blue.svg)](https://kotlinlang.org/)
[![Jetpack Compose](https://img.shields.io/badge/UI-Jetpack%20Compose-brightgreen.svg)](https://developer.android.com/jetpack/compose)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

A visually stunning Android application for learning the Georgian alphabet, language, and culture with AI-powered assistance.

## ✨ Features

### 🎨 Premium UI/UX
- **Glassmorphic Design**: Beautiful frosted glass effects with blur
- **Dark/Light Mode**: Seamless theme switching
- **Animated Components**: Spring physics animations throughout
- **Edge-to-Edge**: Modern Material Design 3 with transparent system bars
- **Floating Navigation**: Glassmorphic bottom navigation bar

### 📚 Learning Features
- **33 Georgian Letters**: Complete Mkhedruli alphabet
- **Interactive Tracing**: Touch-based letter tracing with real-time feedback
- **Pronunciation Guide**: Audio pronunciation for each letter
- **Example Words**: Georgian words with English translations
- **Progress Tracking**: Monitor your learning journey

### 🤖 AI Assistant
- **Pollinations.AI Integration**: Powered by advanced AI (temperature=1.0)
- **Conversational Learning**: Chat about Georgian language and culture
- **Context-Aware**: Maintains conversation history
- **Offline Fallbacks**: Smart responses even without internet

### 📸 Smart Scanner
- **Object Recognition**: ML Kit-powered object detection
- **Georgian Translation**: Get Georgian names for scanned objects
- **Text Recognition**: Identify Georgian text in images
- **Real-time Processing**: Fast, on-device processing

### 🏛️ Cultural Content
- **Georgian History**: 3000+ years of rich heritage
- **Traditional Cuisine**: UNESCO-recognized food culture
- **Wine Heritage**: World's oldest wine-making tradition (8,000 years)
- **Polyphonic Singing**: UNESCO Intangible Cultural Heritage
- **Customs & Traditions**: Supra feasts, traditional dances, and more

## 🛠️ Technical Stack

### Architecture
- **MVVM Pattern**: Clean separation of concerns
- **Jetpack Compose**: Modern declarative UI
- **Hilt/Dagger**: Dependency injection
- **Navigation Component**: Type-safe navigation
- **Kotlin Coroutines**: Asynchronous programming

### Key Libraries
- **Ktor**: HTTP client for API calls
- **ML Kit**: On-device machine learning
- **CameraX**: Modern camera API
- **DataStore**: Preferences storage
- **KSP**: Kotlin Symbol Processing (not KAPT!)

### AI Integration
```kotlin
// Pollinations.AI with temperature=1.0 for balanced responses
val request = ChatRequest(
    model = "openai",
    messages = messages,
    temperature = 1.0,
    max_tokens = 500
)
```

## 📱 Screenshots

| Home Screen | Alphabets | AI Chat | Tracing |
|-------------|-----------|---------|---------|
| Beautiful glassmorphic cards | 33 Georgian letters | AI-powered assistance | Interactive tracing |

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog or later
- JDK 17
- Android SDK 26+
- Gradle 8.2+

### Installation

1. **Clone the repository**
```bash
git clone https://github.com/kreggscode/Georgian-Ai.git
cd Georgian-Ai
```

2. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an Existing Project"
   - Navigate to the cloned directory

3. **Build and Run**
   - Wait for Gradle sync to complete
   - Click "Run" or press Shift+F10
   - Select your device/emulator

### Building APK
```bash
./gradlew assembleRelease
```

## 📦 Project Structure

```
app/
├── src/main/
│   ├── java/com/kreggscode/hungarianalphabets/
│   │   ├── data/
│   │   │   ├── api/          # Pollinations AI service
│   │   │   └── model/        # Data models
│   │   ├── di/               # Dependency injection
│   │   ├── navigation/       # Navigation setup
│   │   ├── ui/
│   │   │   ├── components/   # Reusable UI components
│   │   │   ├── screens/      # App screens
│   │   │   └── theme/        # Theme & styling
│   │   ├── viewmodel/        # ViewModels
│   │   ├── GeorgianAlphabetsApp.kt
│   │   └── MainActivity.kt
│   └── res/                  # Resources
└── build.gradle.kts
```

## 🎨 Design System

### Color Palette
```kotlin
// Light Mode
PrimaryLight = #6366F1    // Indigo
SecondaryLight = #8B5CF6  // Purple
TertiaryLight = #EC4899   // Pink

// Dark Mode
PrimaryDark = #818CF8     // Lighter Indigo
SecondaryDark = #A78BFA   // Lighter Purple
TertiaryDark = #F472B6    // Lighter Pink
```

### Premium Components
- `GlassmorphicCard`: Frosted glass effect with blur
- `PremiumCard`: Gradient-bordered elevated cards
- `AnimatedGradientButton`: Spring-animated buttons
- `FloatingNavigationBar`: Glassmorphic bottom nav
- `PulsingIcon`: Breathing animations for AI features

## 🌐 API Integration

### Pollinations.AI
```kotlin
// Base URL
https://text.pollinations.ai

// Temperature setting (CRITICAL!)
temperature = 1.0  // Balanced creativity

// System prompt specializes in Georgian language and culture
```

## 📄 Documentation

- **Landing Page**: [docs/index.html](docs/index.html)
- **Privacy Policy**: [docs/privacy.html](docs/privacy.html)
- **Terms & Conditions**: [docs/terms.html](docs/terms.html)

## 🔗 Links

- **Google Play**: [Download App](https://play.google.com/store/apps/details?id=com.kreggscode.hungarianalphabets)
- **Website**: [Georgian Alphabets AI](https://kreggscode.github.io/Georgian-Ai/)
- **Contact**: kreg9da@gmail.com

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

1. Fork the project
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🙏 Acknowledgments

- **Pollinations.AI**: For providing free AI API access
- **Georgian Culture**: For the rich heritage and beautiful language
- **Material Design 3**: For design guidelines
- **Jetpack Compose**: For modern UI toolkit

## 📧 Contact

**Developer**: kreggscode  
**Email**: kreg9da@gmail.com  
**GitHub**: [@kreggscode](https://github.com/kreggscode)

---

Made with ❤️ for Georgian language learners worldwide

🇬🇪 **გამარჯობა!** (Gamarjoba - Hello!)
