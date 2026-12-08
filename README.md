# My Groceries — Kotlin, MVVM & Room

A Kotlin and Jetpack Compose app for managing multiple shopping lists. It was built to practise Android MVVM, reactive UI state, and local storage with Room.

## Screenshots

<p>
  <img src="docs/shopping-lists.png" alt="Dark violet shopping-list picker showing My Groceries, Weekly Shop, and Party" width="280">
  <img src="docs/groceries.png" alt="Weekly Shop showing grocery search, status filters, and progress at two of five bought" width="280">
</p>

## Features

- Create and open multiple shopping lists. Groceries and their bought status are saved locally.
- Add, delete, and mark groceries as bought. Clear bought items from the open list in one action.
- Search groceries by name and filter by **All**, **To buy**, or **Bought**. The progress counter shows the total for the open list.
- Move a grocery to another list from its three-dot menu. Its bought status moves with it.
- Open lists from the dark violet picker and shop in a light checklist with an always-visible delete icon on each row.

## Architecture

[`MainActivity`](app/src/main/java/com/example/mvvmlearning/MainActivity.kt) sets up the Android window and starts [`GroceryApp`](app/src/main/java/com/example/mvvmlearning/ui/GroceryApp.kt). `GroceryApp` owns navigation and screen themes. Each route connects its ViewModel to the screen it displays.

```text
features/ingredients/
├── database/                Room tables, migrations, and queries
├── model/                   Groceries, lists, and filters
├── repository/              Access to stored groceries and lists
├── usecase/                 Grocery write actions
└── ui/
    ├── components/          Shared add button and name dialog
    ├── detail/              Grocery route, screen, header, search, rows, and dialogs
    ├── picker/              List picker route, screen, artwork, and list cards
    ├── IngredientsViewModel.kt
    └── ShoppingListsViewModel.kt
```

Grocery write actions follow this path.

```text
Compose screen → ViewModel → Use case → Repository → Room DAO
```

The grocery ViewModel runs writes in `viewModelScope`. It combines the Room flow for the selected list with the search text and filter to produce the screen state. The route collects that state, and the screen passes the relevant values and callbacks to its widgets.

The repository interface declares data operations, and `IngredientsRepositoryImpl` delegates them to the DAO.

## Room concepts practised

- Room entities with generated IDs and an indexed foreign key from groceries to shopping lists.
- Observable reads via `Flow` and suspend writes scoped to the selected list.
- A single SQL update to move a grocery by changing its list ID.
- Version 1 → 2 adds bought status. Version 2 → 3 assigns existing groceries to **My Groceries** while preserving their IDs, names, and bought status.

The database is stored on the device as `ingredients.db`. The selected filter returns to All when the app restarts.

## Run locally

1. Open the project in Android Studio with support for Android Gradle Plugin 9.2.1.
2. Install Android SDK Platform 37 and configure Gradle to use JDK 21. The Gradle daemon toolchain is configured for Java 21.
3. Sync the project so Gradle downloads its dependencies.
4. Run the `app` configuration on an emulator or device running Android 7.0 (API 24) or later.

Build a debug APK from the project root.

```sh
./gradlew :app:assembleDebug
```

The APK is generated at `app/build/outputs/apk/debug/app-debug.apk`.

## Try it

1. Create **Weekly Shop** and **Party** from the picker.
2. Open Weekly Shop and add **Milk**, **Oat milk**, and **Bread**.
3. Search for `milk`, select **To buy**, and check off Milk. Only Oat milk stays visible, and progress updates to **1 of 3 bought**.
4. Select **All**, clear the search, then use **Move to…** on Milk to move it to Party. Open Party and confirm Milk is still checked.
5. Close and reopen the app to confirm both lists and their saved groceries persist.

This is a learning project. Automated feature tests and database migration tests are future work.
