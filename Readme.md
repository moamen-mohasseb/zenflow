# ZenFlow — Mindfulness & Gratitude Journaling App

ZenFlow is a modern Android mindfulness and journaling application built with **Kotlin**, **Jetpack Compose (Material 3)**, **Room**, **Dagger Hilt**, **WorkManager**, and **Coroutines & Flow** following **MVVM** and **Clean Architecture** principles. It helps users track daily gratitude entries, practice guided **4-7-8 breathing**, and receive smart daily reminders when they haven't logged an entry yet[cite: 2, 23, 28, 39].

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