```
# ZenFlow — Mindfulness & Gratitude Journaling App

ZenFlow is a modern Android mindfulness and journaling application built with **Kotlin**, **Jetpack Compose (Material 3)**, **Room**, **Dagger Hilt**, **WorkManager**, and **Coroutines & Flow** following **MVVM** and **Clean Architecture** principles[cite: 2, 6, 8]. It helps users track daily gratitude entries, practice guided **4-7-8 breathing**, and receive smart daily reminders when they haven't logged an entry yet[cite: 2, 23, 28, 39].

---

## Key Features

* **Dynamic Home Dashboard (`HomeScreen`)**
  * Time-aware greeting (*Good Morning*, *Good Afternoon*, *Good Evening*) and formatted current date[cite: 2, 38, 54].
  * Quick navigation actions to start a guided breathing session or write a gratitude entry[cite: 2, 38, 54].
* **4-7-8 Guided Breathing (`BreathingScreen` & `BreathingViewModel`)**
  * State-driven animations (`animateFloatAsState`, `animateColorAsState`) that expand on **Inhale (4s)**, hold on **Hold (7s)**, and contract on **Exhale (8s)**[cite: 2, 39, 55, 56].
  * Timer and phase transitions managed inside `BreathingViewModel` using `viewModelScope` and `StateFlow`[cite: 2, 39, 55].
* **Gratitude Journal (`JournalScreen` & `JournalViewModel`)**
  * Input field (`Modifier.testTag("journal_input")`) with validation to prevent blank submissions and a **Save** action[cite: 2, 37, 52, 53].
  * Reactive history list powered by `LazyColumn` and `StateFlow` (`SharingStarted.WhileSubscribed(5000)`) backed by a Room SQLite database[cite: 2, 36, 37, 52, 53].
* **Persistent Bottom Navigation (`AppNavigation`)**
  * `Scaffold` with a persistent Material 3 `NavigationBar` and `NavHost` connecting `home`, `breathing`, and `journal` destinations[cite: 2, 25, 50].
* **Daily Reminder Background Work (`ReminderWorker`, `ZenFlowApp`, `MainActivity`)**
  * Schedules a unique 24-hour `PeriodicWorkRequest` (`ExistingPeriodicWorkPolicy.KEEP`) via WorkManager with `HiltWorkerFactory`[cite: 2, 21, 22, 47, 48].
  * Checks `journalRepository.hasEntryForToday()` before posting a notification on a configured `NotificationChannel` (Android 8.0+) and requests `POST_NOTIFICATIONS` on Android 13+ (`TIRAMISU`)[cite: 2, 22, 23, 48, 49].

---

## Architecture & Project Structure

```text
app/src/
├── main/
│   ├── AndroidManifest.xml
│   └── java/com/udacity/zenflow/
│       ├── MainActivity.kt                  # Runtime POST_NOTIFICATIONS request & Compose root
│       ├── ZenFlowApp.kt                    # @HiltAndroidApp, Configuration.Provider, WorkManager scheduling
│       ├── data/
│       │   ├── JournalEntry.kt              # Room @Entity (id, content, timestamp)
│       │   ├── JournalDao.kt                # Room queries & insertEntry
│       │   ├── JournalRepository.kt         # Repository contract
│       │   ├── RoomJournalRepository.kt     # Room + TimeProvider implementation & hasEntryForToday()
│       │   └── ZenFlowDatabase.kt           # RoomDatabase definition
│       ├── di/
│       │   └── AppModule.kt                 # Hilt bindings & @Provides (Database, DAO, TimeProvider, Repository)
│       ├── ui/
│       │   ├── AppNavigation.kt             # NavHost & persistent NavigationBar
│       │   ├── home/HomeScreen.kt           # Dashboard screen
│       │   ├── breathing/
│       │   │   ├── BreathingScreen.kt       # Animated 4-7-8 breathing UI
│       │   │   └── BreathingViewModel.kt    # 4-7-8 timer loop & BreathingUiState
│       │   ├── journal/
│       │   │   ├── JournalScreen.kt       # Gratitude input & LazyColumn history
│       │   │   └── JournalViewModel.kt      # StateFlow entries & addEntry()
│       │   └── theme/                       # Color, Theme, Type
│       ├── util/
│       │   └── TimeProvider.kt              # Time abstraction for deterministic testing
│       └── worker/
│           └── ReminderWorker.kt            # Conditional daily notification worker
├── test/                                    # Local JVM unit tests (JUnit4, MockK, Coroutines Test)
└── androidTest/                             # Instrumented Compose UI tests (createComposeRule)

```

---

## Prerequisites & Tech Stack

* **Android Studio:** Koala (2024.1.1) or newer


* **Language & JDK:** Kotlin 1.9+ (`1.9.22`), JDK 17


* **SDK Versions:** `compileSdk = 34`, `minSdk = 24`, `targetSdk = 34`


* **Core Libraries:** Jetpack Compose (Material 3), Navigation Compose, Room (`2.6.1`), Hilt (`2.50` + `hilt-work:1.1.0`), WorkManager (`2.9.0`), Kotlin Coroutines & Flow



---

## Getting Started

1. **Open the Project**
Launch Android Studio and open the project root (`cd0637-Modern-Android-Development-project-main`).


2. **Sync Gradle**
Allow Gradle to download dependencies and run Hilt/Room annotation processing (`kapt`).


3. **Run on Emulator or Device**
Select an Android 13+ (API 33/34) emulator or physical device to test both UI flows and runtime notification permissions.



---

## Running Tests

### Local Unit Tests (`./gradlew test`)

Verifies repository timestamp range logic, `BreathingViewModel` state transitions with virtual time (`advanceTimeBy`), and `JournalViewModel` flow emission and validation.

```bash
./gradlew test

```

### Instrumented UI Tests (`./gradlew connectedAndroidTest`)

Verifies Compose UI rendering, button callbacks, `onNodeWithTag("journal_input")` typing, and breathing phase labels using `createComposeRule`.

```bash
./gradlew connectedAndroidTest

```

```

```
