# CMM Demo - Kotlin Multiplatform Mobile App

A modern Kotlin Multiplatform Mobile (KMM) application demonstrating best practices for cross-platform mobile development with Compose Multiplatform, SQLDelight, and Ktor.

## 🚀 Features

- **Cross-Platform UI**: Built with Compose Multiplatform for Android and iOS
- **Local Database**: SQLDelight for offline-first data persistence
- **Network Layer**: Ktor client with JSON serialization
- **MVVM Architecture**: Clean separation of concerns with ViewModels
- **Repository Pattern**: Data abstraction with caching and offline support
- **Material Design 3**: Modern UI components and theming
- **Resource Management**: Shared resources across platforms

## 📱 Screenshots

The app includes:
- **User List Screen**: Displays a list of users with pull-to-refresh
- **User Details Screen**: Shows detailed user information
- **Offline Support**: Works seamlessly without internet connection
- **Network Status**: Real-time connectivity indicators

## 🏗️ Architecture

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   UI Layer      │    │  Business Logic │    │   Data Layer    │
│                 │    │                 │    │                 │
│ • UserListScreen│◄──►│ • ViewModels    │◄──►│ • Repository    │
│ • UserDetails   │    │ • UI State      │    │ • ApiService    │
│ • Navigation    │    │ • Use Cases     │    │ • Database      │
└─────────────────┘    └─────────────────┘    └─────────────────┘
```

## 🛠️ Tech Stack

### Core Technologies
- **Kotlin Multiplatform Mobile (KMM)**
- **Compose Multiplatform** - Cross-platform UI
- **SQLDelight** - Type-safe SQL database
- **Ktor Client** - HTTP networking
- **Kotlinx Serialization** - JSON parsing

### Platform-Specific
- **Android**: Material Design 3, Activity Compose
- **iOS**: Native iOS integration
- **Database Drivers**: Android SQLite, Native SQLite

## 📦 Project Structure

```
composeApp/
├── src/
│   ├── commonMain/
│   │   ├── kotlin/
│   │   │   └── com/example/cmmdemo/
│   │   │       ├── data/           # Data models
│   │   │       ├── database/       # SQLDelight setup
│   │   │       ├── network/        # API service
│   │   │       ├── repository/     # Data repository
│   │   │       ├── screens/        # Compose UI screens
│   │   │       ├── viewmodel/      # ViewModels
│   │   │       └── navigation/     # App navigation
│   │   ├── sqldelight/            # SQL schema and queries
│   │   └── composeResources/      # Shared resources
│   ├── androidMain/               # Android-specific code
│   └── iosMain/                   # iOS-specific code
└── build.gradle.kts              # Build configuration
```

## 🚀 Getting Started

### Prerequisites
- **Android Studio** (latest version)
- **Xcode** (for iOS development)
- **JDK 11** or higher
- **Kotlin Multiplatform Mobile Plugin**

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/cmm-demo.git
   cd cmm-demo
   ```

2. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an existing project"
   - Navigate to the cloned directory

3. **Build the project**
   ```bash
   ./gradlew :composeApp:assembleDebug
   ```

4. **Run on Android**
   - Connect an Android device or start an emulator
   - Click the "Run" button in Android Studio

5. **Run on iOS** (macOS only)
   - Open `iosApp/iosApp.xcodeproj` in Xcode
   - Select a simulator or device
   - Click the "Run" button

## 🔧 Configuration

### API Configuration
The app uses JSONPlaceholder API by default. To change the API endpoint:

1. Open `composeApp/src/commonMain/kotlin/com/example/cmmdemo/network/ApiService.kt`
2. Modify the `BASE_URL` constant:
   ```kotlin
   private const val BASE_URL = "https://your-api-endpoint.com"
   ```

### Database Configuration
SQLDelight is configured in `composeApp/build.gradle.kts`:
```kotlin
sqldelight {
    databases {
        create("UserDatabase") {
            packageName.set("com.example.cmmdemo.database")
        }
    }
}
```

## 📊 Data Flow

1. **UI Layer** triggers user actions
2. **ViewModel** processes business logic
3. **Repository** coordinates data sources
4. **ApiService** fetches remote data
5. **Database** stores local data
6. **UI** updates with new state

## 🧪 Testing

### Running Tests
```bash
# Run all tests
./gradlew test

# Run Android tests
./gradlew :composeApp:testDebugUnitTest

# Run iOS tests (macOS only)
./gradlew :composeApp:iosSimulatorArm64Test
```

## 🚀 Deployment

### Android
1. Generate signed APK:
   ```bash
   ./gradlew :composeApp:assembleRelease
   ```
2. APK location: `composeApp/build/outputs/apk/release/`

### iOS
1. Open `iosApp/iosApp.xcodeproj` in Xcode
2. Select "Any iOS Device" as target
3. Product → Archive
4. Follow the App Store Connect process

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch: `git checkout -b feature/amazing-feature`
3. Commit your changes: `git commit -m 'Add amazing feature'`
4. Push to the branch: `git push origin feature/amazing-feature`
5. Open a Pull Request

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🙏 Acknowledgments

- [JetBrains](https://www.jetbrains.com/) for Kotlin Multiplatform
- [Compose Multiplatform](https://www.jetbrains.com/lp/compose-multiplatform/) team
- [SQLDelight](https://cashapp.github.io/sqldelight/) by Cash App
- [Ktor](https://ktor.io/) by JetBrains

## 📞 Support

If you have any questions or need help:

- 📧 Email: your.email@example.com
- 🐛 Issues: [GitHub Issues](https://github.com/yourusername/cmm-demo/issues)
- 💬 Discussions: [GitHub Discussions](https://github.com/yourusername/cmm-demo/discussions)

---

**Made with ❤️ using Kotlin Multiplatform Mobile**