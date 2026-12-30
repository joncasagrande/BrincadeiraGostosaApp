# Brincadeiras Gostosas

Brincadeiras Gostosas is a Kotlin Multiplatform game for consenting adults that organizes
romantic or intimate challenges in rounds. Players register their name, gender, orientation,
and activity status; the app combines the active players with challenges and toys to generate
compatible rounds.

The project is primarily a local, offline-capable application: players, challenges, toys,
timer settings, and tutorial state are stored on the device. The challenge catalog ships as
a bundled JSON resource.

> The application is intended for consenting adults and does not replace clear communication
> or personal boundaries.

## Features

- Create and manage active players.
- Configure sexual orientation and gender for round matching.
- Browse, add, edit, and remove challenges.
- Enable or disable the available toys.
- Progress through challenge categories from warmup to heavy.
- Set a configurable round timer.
- Preserve game configuration and tutorial state between launches.
- Reset user-created data to the bundled defaults.

## Architecture

The application uses a shared `commonMain` implementation with a thin native entry point on
each platform.

```text
androidApp / iosApp
        |
        | creates the root component
        v
+------------------------------+
| shared Kotlin Multiplatform  |
| Compose UI                   |
| Decompose components         |
| Models and data store        |
+------------------------------+
        |
        +--> Bundled challenge JSON
        +--> Multiplatform Settings
```

### Modules

- `shared` contains the Compose Multiplatform UI, navigation components, domain models,
  persistence, bundled resources, and shared platform abstractions.
- `androidApp` contains the Android `ComponentActivity` entry point and Android dependencies.
- `iosApp` contains the SwiftUI host that embeds the Compose Multiplatform view controller.

### Shared architecture

The main layers are:

- **UI and events:** Composable screens in `ui/` render state and emit events.
- **Components:** Decompose components in `navigation/` own application behavior and navigation.
- **State:** `MutableValue` and `Value` expose observable state to Compose.
- **Models:** Challenge, player, toy, gender, orientation, and category types live in `model/`.
- **Persistence:** `GameDataStore` serializes configuration into
  `com.russhwolf.settings.Settings`, the multiplatform key-value storage abstraction.
- **Bundled resources:** `ChallengeResource.kt` loads the challenge catalog from
  `composeResources/files/challenges.json`.
- **Networking:** Ktor client utilities and a challenge API abstraction exist in `network/`,
  but the current game flow uses the bundled catalog rather than a remote challenge service.

### Navigation and game flow

`RootComponent` creates and retains the app's navigation stack and coordinates the global game
state. Decompose stack configurations represent Home, Settings, Players, Challenges, Toys,
Timer, and Play destinations.

On startup, `App` asks `RootComponent` to preload the challenge catalog. `RootComponent` loads
any saved challenge list first, or falls back to and stores the bundled list. It also keeps
player, toy, timer, and next-actor state in memory while each change is mirrored to local
storage.

During play, `PlayComponent`:

1. Filters to active players.
2. Chooses the current actor and an eligible target.
3. Applies category, gender, orientation, self-targeting, and toy constraints.
4. Uses weight-1 challenges as a priority deck before regular challenges.
5. Starts the configured countdown timer for the round.

### Platform integration

Android builds a `RootComponent` from `MainActivity` using Decompose's retained component
support and passes it to the shared `App`.

iOS hosts `MainViewController()` inside SwiftUI through `UIViewControllerRepresentable`. Platform
specific implementations provide Android and iOS timer alerts and Ktor engines.

## Technology

- Kotlin 2.4
- Kotlin Multiplatform
- Compose Multiplatform 1.11
- Android target SDK 36 / minimum SDK 28
- iOS `arm64` and simulator targets
- Decompose for navigation and component lifecycle
- Multiplatform Settings for local persistence
- Kotlinx Serialization for JSON
- Ktor client for the available network abstraction
- Kotlin test for shared and platform tests

## Project structure

```text
.
├── androidApp/
│   └── src/main/kotlin/.../MainActivity.kt
├── iosApp/
│   ├── Configuration/
│   └── iosApp/
├── shared/
│   └── src/
│       ├── commonMain/
│       │   ├── composeResources/
│       │   └── kotlin/com/joncasagrande/brincadeirasgostosas/
│       ├── androidMain/
│       ├── iosMain/
│       ├── commonTest/
│       ├── androidHostTest/
│       ├── androidDeviceTest/
│       └── iosTest/
├── build.gradle.kts
└── settings.gradle.kts
```

## Requirements

- JDK 17
- Android Studio or IntelliJ IDEA with Android and Kotlin Multiplatform tooling
- Android SDK 36
- Xcode on macOS for iOS builds

## Running

### Android

Install the Android SDK and run:

```bash
./gradlew :androidApp:assembleDebug
./gradlew :androidApp:installDebug
```

You can also open the project in Android Studio and use the Android run configuration.

### iOS

Open `iosApp/` in Xcode, select an iOS simulator or device, and run the app.

```bash
open iosApp/iosApp.xcodeproj
```

## Adding a language

The app uses Compose Multiplatform resources for UI strings. To add a language:

1. Choose the Android locale folder format for the target, for example `values-es`,
   `values-fr-rFR`, or `values-de-rDE`.
2. Add `shared/src/commonMain/composeResources/<locale>/strings.xml`.
3. Copy the keys from
   `shared/src/commonMain/composeResources/values/strings.xml`.
4. Translate every `<string name="...">` value. Keep all resource names unchanged and keep
   XML characters escaped as needed.
5. Translate the challenge text in
   `shared/src/commonMain/composeResources/files/challenges.json`.
   Keep every challenge `id`, `allowSelf`, `actorGender`, `targetGender`, and `weight` value
   unchanged. Keep `category` values equal to the existing Portuguese category names until
   category localization is implemented: `Aquecimento`, `Preliminares`, `Masturbação`,
   `Oral`, `Submissão`, or `Pesado`.
6. Preserve `{player}` in challenge text as the placeholder replaced with the target player's
   name at runtime.
7. Run Android tests and manually verify the language in the app. Missing strings can fall
   back to the default English resource file.

Example language folders:

```text
shared/src/commonMain/composeResources/
├── values/
│   └── strings.xml          # Default / English
├── values-pt-rBR/
│   └── strings.xml          # Brazilian Portuguese
└── values-es/
    └── strings.xml          # Spanish
```

## Opening a pull request

The repository uses GitLab as its origin. Create a merge request, which is GitLab's pull request
workflow:

1. Create a branch from the latest `master` branch:

   ```bash
   git switch master
   git pull origin master
   git switch -c i18n/your-language
   ```

2. Make and test the changes. For a translation, verify that all default string names exist in
   the new locale and that the app builds and starts correctly.

3. Review only the files included in the change:

   ```bash
   git diff --stat
   git diff
   ```

4. Commit the work with a descriptive message:

   ```bash
   git add shared/src/commonMain/composeResources
   git commit -m "Add Spanish localization"
   ```

5. Push the branch to the repository:

   ```bash
   git push -u origin i18n/your-language
   ```

6. Open the GitLab project, select **Create merge request** for the pushed branch, and choose
   `master` as the target branch. If an automated link is not shown, open
   `https://gitlab.com/joncasagrande/brincadeirasgostosasmobile/-/merge_requests/new`,
   select the source and target branches, and continue.

Include a short summary, the locale or feature being added, testing performed, and screenshots
for user-visible changes. Keep unrelated changes out of the merge request.

## Tests

Run the shared JVM-host tests:

```bash
./gradlew :shared:testAndroidHostTest
```

Run iOS simulator tests when using macOS:

```bash
./gradlew :shared:iosSimulatorArm64Test
```

The test sources cover models, navigation components, play matching, timers, persistence-facing
logic, request results, and platform UI behavior.
