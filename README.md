# IELTS Prep (Android, Kotlin + Jetpack Compose)

Package: `com.ieltsprep.app` (rename it from Android Studio: Refactor > Rename package).
Spec: `docs/IELTS_Prep_App_SRS.pdf`.

## Open and run
1. Open this folder in Android Studio (Ladybug or newer). Let Gradle sync.
   If it asks for a Gradle wrapper, accept. The project uses Gradle 8.9.
2. If a library version is flagged, update it in `gradle/libs.versions.toml` only.
3. Set your VPS address in `app/build.gradle.kts` (`BASE_URL`, must end with `/`).
4. Run on a device or emulator (API 26+). First launch: Splash, Onboarding, Home.
   Home already shows a routine, a streak and a word of the day, all from the local database.
5. Add a launcher icon: right click `res` > New > Image Asset, then add
   `android:icon="@mipmap/ic_launcher"` to the manifest.

## Architecture
MVVM with three layers, one direction of dependency: `ui` > `domain` < `data`.

```
com.ieltsprep.app
|- core/                  small shared helpers (dispatchers, time)
|- di/                    Hilt modules (App, Database, Network, Repository)
|- domain/                pure Kotlin, no Android classes
|   |- model/             Word, DailyTask, UserProfile ...
|   |- repository/        interfaces
|   |- usecase/           one class per action: task, word, user, app
|   `- util/              DayTypeResolver, SpacedRepetition
|- data/
|   |- local/             Room (entity, dao, db), DataStore, seed data
|   |- remote/            Retrofit ApiService, dto, AuthInterceptor
|   |- mapper/            entity and dto to domain
|   `- repository/        implementations of the domain interfaces
`- ui/
    |- base/              BaseViewModel, UiEffect, CollectEffects
    |- theme/             Color, Type, Shape, Spacing, Theme
    |- components/        shared components used by many screens
    |- navigation/        Destination, AppNavHost, bottom bar
    `- screens/
        `- <screen>/      one folder per screen
            |- <Name>Screen.kt       stateful Screen + stateless Content + Preview
            |- <Name>ViewModel.kt    extends BaseViewModel
            |- <Name>Contract.kt     UiState + Event
            `- components/           pieces used only by this screen
```

## Rules to keep it clean
- A screen never talks to Room or Retrofit. Screen > ViewModel > UseCase > Repository.
- The ViewModel exposes one `uiState` and one `onEvent(event)`. One-time actions
  (navigate, show message) go through `sendEffect(...)`.
- `XContent` is stateless and gets state plus callbacks only, so it can be previewed and tested.
- A component used by two or more screens moves to `ui/components`.
- Texts go to `res/values/strings.xml`, spacing comes from `Spacing`, colors from `MaterialTheme`.
- Add a screen: add a `Destination`, make the screen folder like `home/`, add one `composable<...>` in `AppNavHost`.

## Where things are done already
- Done: Splash, Onboarding (defaults only), Home (routine, streak, progress, word of the day).
- Scaffolded with an empty body: 25 other screens, each with Contract, ViewModel, Screen and components.
- Done in the data layer: all 15 Room tables from the SRS, 7 DAOs, DataStore, Retrofit service, daily word logic.
- Tested: streak with a grace day (`app/src/test`).

## Next steps (matches phase 1 of the SRS)
1. Build the real onboarding steps (target band, exam date, class days, times).
2. Reminders with WorkManager, including a reschedule after reboot.
3. Progress screen, then Task detail with a timer.
4. Then phase 2: Daily words, Word list A to Z, flashcards with `SpacedRepetition`.
5. VPS API and sync once phase 2 works offline.
