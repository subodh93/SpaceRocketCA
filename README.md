## SpaceRocketCA – SpaceX Rockets (Clean Architecture)

Android assignment app that lists SpaceX rockets and shows their details, implemented in **Kotlin**, **Jetpack Compose**, **MVVM + Clean Architecture**, **Hilt**, **Retrofit**, and **Room**.

### Features

- **Rockets list screen**
  - Name, country, engines count, primary Flickr image.
  - Tap a rocket to open the detail screen.
- **Rocket detail screen**
  - Horizontal list of all Flickr images.
  - Active status, cost per launch, success rate.
  - Description.
  - Height & diameter (feet).
  - Button to open the official Wikipedia link.
- **Offline cache**
  - Data is stored in Room.
  - If network is unavailable, the app shows cached rockets (if any).
  - If both network and cache are empty, it shows a friendly empty state.

### Architecture Overview

- **presentation**
  - Jetpack Compose UI (`RocketsListScreen`, `RocketDetailScreen`, `SplashScreen`).
  - `RocketsListViewModel`, `RocketDetailViewModel` (MVVM).
  - Navigation with `SpaceRocketNavHost`.
- **domain**
  - `Rocket` model.
  - `RocketRepository` interface.
  - Use cases: `GetRocketsUseCase`, `GetRocketDetailUseCase`.
- **data**
  - **Remote**: `SpaceXApi` + `RocketDto` using Retrofit + Moshi.
  - **Local**: `RocketDatabase`, `RocketDao`, `RocketEntity` using Room.
  - **Repository**: `RocketRepositoryImpl` – exposes flows from Room and refreshes from API.
  - **Network monitoring**: `NetworkMonitor` / `AndroidNetworkMonitor` to avoid network calls when offline.
- **di**
  - `NetworkModule` – Retrofit, OkHttp, Moshi.
  - `DatabaseModule` – Room database and DAO.
  - `RepositoryModule` – binds `RocketRepositoryImpl` to `RocketRepository`.
  - `UseCaseModule` – provides use cases.
  - `SystemModule` – provides `NetworkMonitor`.

### Tech Stack

- **Language**: Kotlin
- **UI**: Jetpack Compose, Material 3
- **Architecture**: MVVM, Clean Architecture, Repository pattern
- **Async**: Kotlin Coroutines + Flow
- **DI**: Hilt
- **Networking**: Retrofit, Moshi
- **Persistence**: Room

### How to Run

1. Open the project in **Android Studio** / **Cursor**.
2. Ensure you have:
   - Android SDK **36** installed.
   - Gradle wrapper configured (comes with the project).
3. Sync Gradle.
4. Run:
   - From IDE: Run the `app` configuration.
   - Or via CLI:
     ```bash
     ./gradlew :app:assembleDebug
     ```

### API

Using public SpaceX v4 APIs:

- List rockets: `GET https://api.spacexdata.com/v4/rockets`
- Rocket detail: `GET https://api.spacexdata.com/v4/rockets/{id}`

