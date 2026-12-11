# 🎬 ShinobiHub

![Jetpack Compose](https://img.shields.io/badge/Built%20With-Jetpack%20Compose-4285F4?logo=android&logoColor=white)
![Architecture](https://img.shields.io/badge/Architecture-MVI%20%2B%20Clean-orange)
![Modules](https://img.shields.io/badge/Modules-17-blue)
![Kotlin](https://img.shields.io/badge/Language-Kotlin-purple)
![Min SDK](https://img.shields.io/badge/Min%20SDK-24-brightgreen)
![License: MIT](https://img.shields.io/badge/License-MIT-green)

---

## 🎥 Overview

**ShinobiHub** is an Android app for exploring movies, TV shows and people from the **TMDB API**. It is built entirely with **Jetpack Compose**, follows the **MVI (Model–View–Intent)** pattern on the screen side and **Clean Architecture** underneath, and is split into **core** and **feature** Gradle modules.

---

## 🖼️ Screenshots

| Home | Details | Watchlist |
|:----:|:-------:|:---------:|
| ![Home Screen](docs/screenshots/home.jpg) | ![Details Screen](docs/screenshots/detail.jpg) | ![Watchlist](docs/screenshots/watchlist.jpg) |

---

## ✨ Features

- 🔥 **Home**: trending, popular, top-rated and upcoming movies, and TV shows on the air.
- 🔍 **Find**: search movies, TV shows and people, or all of them at once, and filter by genre.
- 🧭 **Discover**: browse movies and TV shows by genre.
- 🎞️ **Details**: overview, trailers (YouTube player), cast and crew, seasons, reviews and similar titles. People get a biography and their credits.
- ❤️ **Favourites & Watchlist**: add and remove titles with your TMDB account.
- 🔑 **TMDB sign-in**: request token → login validation → session, stored with DataStore.
- 👤 **Profile**: account details, sign out, and trending notifications through Firebase Cloud Messaging.
- 📡 **Offline notice**: the app watches connectivity and tells you when you go offline.
- 🌗 **Light and dark themes** with Material 3.

---

## 🛠 Tech Stack

| Area | Technologies |
|------|--------------|
| **Language** | Kotlin 2.0 |
| **UI** | Jetpack Compose, Material 3, Coil, android-youtube-player |
| **Architecture** | MVI (Action → Result → ViewState) + Clean Architecture (data / domain / presentation) |
| **Navigation** | Navigation Compose with type-safe `@Serializable` routes, one graph per feature |
| **DI** | Dagger Hilt (KSP) |
| **Networking** | Retrofit, OkHttp, kotlinx.serialization |
| **Persistence** | DataStore Preferences |
| **Async** | Kotlin Coroutines, Flow, StateFlow |
| **Notifications** | Firebase Cloud Messaging |
| **Testing** | JUnit 4, MockK, Turbine, Truth, kotlinx-coroutines-test |
| **Build** | Gradle Kotlin DSL, version catalog, type-safe project accessors |
| **CI** | GitHub Actions: debug build and unit tests on pushes and PRs to `master` |

---

## 🧱 Module Structure

```
ShinobiHub
├── app                     → MainActivity, Hilt app, top-level nav graph, bottom bar, FCM service
├── core
│   ├── model               → Plain Kotlin models (MediaItem, DetailMediaItem, Genre, Account…)  [JVM]
│   ├── domain              → Repository interfaces, shared use cases, DataResult & DataError     [JVM]
│   ├── data                → Retrofit APIs, data sources, DTOs, mappers, repository impls, DI
│   ├── designsystem        → Theme, colors, typography, icons
│   ├── ui                  → Shared composables and the MVI base classes
│   └── testing             → Test helpers (MainDispatcherRule)
└── feature
    ├── splash   ├── login     ├── home     ├── find      ├── discover
    ├── detail   ├── favourite ├── watchlist├── profile   └── about
```

### Dependency rules

```
app ──► feature:* ──► core:ui ──► core:designsystem
 │          │            │
 │          └──► core:domain ──► core:model
 └──► core:data ──► core:domain
```

- **Feature modules never depend on `core:data`**. They see only the repository interfaces and use cases in `core:domain`.
- `app` depends on `core:data` only so that Hilt can find its modules and bind the implementations.
- `core:model` and `core:domain` are pure Kotlin (JVM) modules with no Android dependencies.

---

## 🧩 Architecture

### Presentation: MVI

Each feature has a `presentation` package with:

| Piece | Role |
|-------|------|
| **Action** | What the user or the screen asks for (`HomeAction.GetTrendingAll`). |
| **Result** | What happened. Each result knows how to `reduce` itself into the new state. |
| **ViewState** | The immutable state the screen draws, usually built from `CommonViewState<T>` (`data`, `isLoading`, `isEmpty`, `isSuccess`, `error`). |
| **ViewModel** | Extends `MVIBaseViewModel`. `handleAction` turns an action into a `Flow` of results. |

```
Screen ──executeAction()──► ViewModel ──► UseCase ──► Repository
   ▲                            │
   └──── StateFlow<ViewState> ◄─┘  (Result.reduce)
```

### Domain

- **Repository interfaces** live in `core:domain/repository`, with one per data type: `MovieRepository`, `TvRepository`, `PersonRepository`, `MultiMediaRepository`, `GenreRepository`, `AccountRepository`, `AuthRepository` and `SessionRepository`.
- **Use cases** used by several features live in `core:domain/usecase`. Feature-specific ones live in each feature's `domain/usecase`.
- **Results and errors**: every repository and use case call returns a `DataResult<T>`:

```kotlin
sealed interface DataResult<out T> {
    data class Success<out T>(val data: T) : DataResult<T>
    data class Error(val error: DataError) : DataResult<Nothing>
}

sealed interface DataError {
    enum class Network : DataError { NO_INTERNET, REQUEST_TIMEOUT, UNAUTHORIZED, NOT_FOUND, TOO_MANY_REQUESTS, SERVER, SERIALIZATION, UNKNOWN }
    enum class Local : DataError { NOT_LOGGED_IN, UNSUPPORTED_MEDIA_TYPE }
}
```

Loading and empty states are screen concerns. The `toViewState()` and `toListViewState()` helpers in `core:ui` turn a `DataResult` into a `CommonViewState`, and `DataError.toStringRes()` gives the message to show.

### Data

`core:data` is organised **by data type**, following Google's data layer guidance. Each package owns its API, remote data source, DTOs, mappers and repository implementation:

```
core/data/
├── movie/        MovieApi · MovieRemoteDataSource · MovieRepositoryImpl
├── tv/           TvApi · TvRemoteDataSource · TvRepositoryImpl
├── person/       PersonApi · PersonRemoteDataSource · PersonRepositoryImpl
├── multi/        MultiMediaApi · MultiMediaRemoteDataSource · MultiMediaRepositoryImpl   (trending/search across types)
├── genre/        GenreApi · GenreRemoteDataSource · GenreRepositoryImpl · GenreDto · GenreMapper
├── account/      AccountApi · AccountRemoteDataSource · AccountRepositoryImpl · AccountDto · AccountMapper
├── auth/         AuthApi · AuthRemoteDataSource · AuthRepositoryImpl · AuthDto · AuthMapper
├── session/      SessionLocalDataSource (DataStore) · SessionRepositoryImpl
├── media/        DTOs and mappers shared by movie, TV and person (lists, details, credits, reviews, videos)
├── connectivity/ ConnectivityManagerNetworkMonitor
├── network/      ApiKeyInterceptor · safeApiCall (HTTP code / exception → DataError)
└── di/           NetworkModule (OkHttp, Retrofit, Json, APIs) · DataModule (@Binds)
```

- DTOs are `internal` and `@Serializable`, so nothing outside `core:data` can see network models.
- Mappers (`toDomain()`) turn DTOs into the `core:model` types the rest of the app uses.
- The session and account ids stay inside the data layer. Features only see whether someone is signed in.

### Feature module layout

```
feature/<name>/
├── domain/usecase/     → use cases only this feature needs
├── navigation/         → @Serializable route + NavGraphBuilder extension
└── presentation/       → Screen, ViewModel, Action, Result, ViewState, components/
```

---

## 🚀 Getting Started

### Prerequisites

- Android Studio (a recent stable version that supports AGP 8.9)
- JDK 17
- An Android device or emulator running **Android 7.0 (API 24)** or newer
- A **TMDB API key** from [themoviedb.org](https://www.themoviedb.org/settings/api)

### Setup

1. Clone the repository:
   ```bash
   git clone https://github.com/ShinobiBoi/ShinobiHub.git
   ```
2. Add your TMDB key to `local.properties` in the project root. The file is git-ignored, and the build fails without the key:
   ```properties
   API_KEY=your_tmdb_api_key
   ```
3. Open the project in Android Studio and sync Gradle.
4. Run the `app` configuration on a device or emulator.

> Notifications use the Firebase config in `app/google-services.json`. To use your own Firebase project, replace that file.

### Useful commands

```bash
./gradlew assembleDebug        # build the debug APK
./gradlew testDebugUnitTest    # run all unit tests
```

---

## 🧪 Testing

- **ViewModel tests** in each feature module use MockK to fake use cases, Turbine to collect the result flow, and `MainDispatcherRule` from `core:testing`.
- **Use case tests** cover multi-step logic such as sign-in in `LoginUseCase`.
- **Data tests** in `core:data` check TMDB JSON parsing and the HTTP-error-to-`DataError` mapping.

The GitHub Actions workflow (`.github/workflows/android-ci.yml`) builds the app and runs the unit tests on every push and pull request to `master`. It reads the TMDB key from the `API_KEY` repository secret.

---

## 🎨 Design

Every screen follows Material 3 and was first prototyped in Figma.

🎨 Figma: [MovieMoz – Movie Recommendation App (Community)](https://www.figma.com/design/HzNwCGJrYLb0sNfCKzqEtU/MovieMoz---Movie-Recomendation-App----Community-?t=d9JaRPY9lacD6oDw-0)

---

## 🙏 Credits

This product uses the TMDB API but is not endorsed or certified by TMDB.
