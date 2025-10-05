# CMM Demo Project - Technical Notes

## Project Overview
This is a Kotlin Multiplatform Mobile (KMM) project demonstrating modern Android/iOS development using Compose Multiplatform. The app displays a list of users fetched from a REST API and allows navigation to user details.

## Architecture

### Clean Architecture Pattern
```
Presentation Layer (UI) → ViewModels → Repository → Network Layer
```

### Key Components

#### 1. **Data Layer**
- **`User.kt`** - Data models with Kotlinx Serialization
- **`ApiService.kt`** - HTTP client for REST API calls
- **`UserRepository.kt`** - Repository interface (abstraction)
- **`UserRepositoryImpl.kt`** - Repository implementation with caching

#### 2. **Presentation Layer**
- **`UserListScreen.kt`** - Compose UI for user list
- **`UserDetailsScreen.kt`** - Compose UI for user details
- **`UserListViewModel.kt`** - State management for user list
- **`UserDetailsViewModel.kt`** - State management for user details

#### 3. **Navigation**
- **`AppNavigation.kt`** - Screen navigation logic

## Technical Stack

### Core Technologies
- **Kotlin Multiplatform** - Shared business logic
- **Compose Multiplatform** - Shared UI framework
- **Ktor Client** - HTTP networking
- **Kotlinx Serialization** - JSON parsing
- **StateFlow** - Reactive state management

### Platform-Specific Implementations
- **Android**: OkHttp engine
- **iOS**: Darwin engine

## Key Features

### 1. **Repository Pattern**
- Abstracts data sources from ViewModels
- Implements in-memory caching (5-minute validity)
- Provides offline fallback with cached data
- Easy to mock for testing

### 2. **Reactive UI**
- Uses StateFlow for state management
- Loading, error, and success states
- Automatic UI updates on data changes

### 3. **Error Handling**
- Network error handling with retry functionality
- Graceful degradation to cached data
- User-friendly error messages

### 4. **Navigation**
- Type-safe navigation with sealed classes
- Back navigation support
- State preservation during navigation

## Project Structure
```
composeApp/src/
├── commonMain/kotlin/com/example/cmmdemo/
│   ├── data/User.kt
│   ├── network/
│   │   ├── ApiService.kt
│   │   └── HttpClientFactory.kt
│   ├── repository/
│   │   ├── UserRepository.kt
│   │   └── UserRepositoryImpl.kt
│   ├── viewmodel/
│   │   ├── UserListViewModel.kt
│   │   └── UserDetailsViewModel.kt
│   ├── screens/
│   │   ├── UserListScreen.kt
│   │   └── UserDetailsScreen.kt
│   └── navigation/AppNavigation.kt
├── androidMain/kotlin/
│   └── network/HttpClientFactory.android.kt
└── iosMain/kotlin/
    └── network/HttpClientFactory.ios.kt
```

## API Integration
- **Base URL**: `https://jsonplaceholder.typicode.com`
- **Endpoints**: 
  - `GET /users` - Fetch all users
  - `GET /users/{id}` - Fetch specific user

## Dependencies
- **Compose Multiplatform**: 1.9.0
- **Kotlin**: 2.2.20
- **Ktor Client**: 2.3.4
- **Android Gradle Plugin**: 8.11.2

## Development Notes

### Testing Considerations
- ViewModels accept repository as constructor parameter (dependency injection)
- Repository interface allows easy mocking
- StateFlow enables testing of reactive state changes

### Performance Optimizations
- HTTP client configured with JSON serialization
- In-memory caching reduces network calls
- LazyColumn for efficient list rendering

### Future Enhancements
- Add local database (Room/SQLDelight)
- Implement proper dependency injection (Koin/Hilt)
- Add unit tests and UI tests
- Implement pull-to-refresh functionality
- Add search/filter capabilities

## Common Interview Questions

### Architecture Questions
1. **Why use Repository pattern?**
   - Separates data access from business logic
   - Enables easy testing and mocking
   - Provides single source of truth for data

2. **How does caching work?**
   - 5-minute in-memory cache
   - Automatic refresh on cache expiry
   - Fallback to cached data on network errors

3. **What's the benefit of StateFlow over LiveData?**
   - Coroutines integration
   - Better lifecycle awareness
   - More flexible collection operators

### Technical Questions
1. **How is JSON serialization configured?**
   - ContentNegotiation plugin with Kotlinx JSON
   - ignoreUnknownKeys and isLenient for robustness

2. **How does navigation work?**
   - Sealed class Screen hierarchy
   - State-based navigation with remember
   - Type-safe navigation parameters

3. **What's the difference between commonMain and platform-specific code?**
   - commonMain: Shared business logic and UI
   - androidMain/iosMain: Platform-specific implementations

## Setup Instructions
1. Clone the repository
2. Open in Android Studio or IntelliJ IDEA
3. Sync Gradle files
4. Run on Android device/emulator or iOS simulator

## Build Commands
- `./gradlew build` - Build all targets
- `./gradlew :composeApp:assembleDebug` - Build Android APK
- Open iOS project in Xcode for iOS builds


