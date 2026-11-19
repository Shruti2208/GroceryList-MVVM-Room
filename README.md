# My Groceries — Kotlin, MVVM & Room

A grocery checklist built with Kotlin, Jetpack Compose, and Room to practise Android MVVM architecture and local database storage.

Add groceries, mark them as bought, and filter your list while shopping. Items and their bought status stay saved when the app closes.

<img src="docs/groceries.png" alt="My Groceries showing filters and saved grocery items" width="320">

## Features

- Add and delete grocery items.
- Mark items as bought with a checkbox and strike-through.
- Filter by All, To buy, or Bought.
- Clear all bought items in one action.
- Save the list locally with Room.
- Support light and dark themes.

## Architecture

The project groups code by feature. The ingredients feature uses this structure.

```text
features/ingredients/
├── database/
│   ├── DatabaseProvider.kt
│   ├── IngredientDao.kt
│   └── IngredientsDatabase.kt
├── model/
│   ├── Ingredient.kt
│   └── IngredientFilter.kt
├── repository/
│   ├── IngredientsRepository.kt
│   └── IngredientsRepositoryImpl.kt
├── usecase/
│   └── ManageIngredientsUseCase.kt
└── ui/
    ├── IngredientsScreen.kt
    └── IngredientsViewModel.kt
```

User actions follow this path.

```text
Compose screen → ViewModel → Use case → Repository → Room DAO
```

The ViewModel exposes Compose state and runs suspend database operations using coroutines in `viewModelScope`. Use cases coordinate changes through the repository. Filter selections call repository queries from the ViewModel. After a change, the ViewModel reloads the selected filter and updates the screen.

The repository interface declares data operations, and `IngredientsRepositoryImpl` delegates them to the DAO.

## Room concepts practised

- An entity with an automatically generated primary key.
- Insert, read, update, and delete operations.
- SQL queries for filtering and clearing bought items.
- Updating and deleting rows by their IDs.
- A migration from database version 1 to 2 that adds `isBought` while preserving existing rows.
- A shared database instance created with the application context.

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

1. Add a few groceries and check one as bought.
2. Switch between All, To buy, and Bought.
3. Delete an item from a filtered list.
4. Close and reopen the app to confirm the saved items and bought status remain.
5. Clear bought items and confirm the remaining groceries stay in the list.

This is a learning project. It uses one-time suspend queries followed by explicit refreshes. Automated feature tests and database migration tests are future work.
