package com.example.mvvmlearning.ui

import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.mvvmlearning.features.ingredients.ui.LIST_ID_ARG
import com.example.mvvmlearning.features.ingredients.ui.detail.IngredientsRoute
import com.example.mvvmlearning.features.ingredients.ui.picker.ShoppingListsRoute
import com.example.mvvmlearning.ui.theme.MVVMLearningTheme

private const val SHOPPING_LISTS_ROUTE = "shopping-lists"
private const val INGREDIENTS_ROUTE = "ingredients"
private const val INGREDIENTS_PATTERN = "$INGREDIENTS_ROUTE/{$LIST_ID_ARG}"

/** Hosts the navigation graph, applies system bar padding, and themes each destination. */
@Composable
internal fun GroceryApp(onSystemBarAppearanceChanged: (useDarkIcons: Boolean) -> Unit) {
    val navController = rememberNavController()
    val currentEntry by navController.currentBackStackEntryAsState()
    val isPicker = currentEntry?.destination?.route != INGREDIENTS_PATTERN

    SideEffect { onSystemBarAppearanceChanged(!isPicker) }

    MVVMLearningTheme(darkTheme = isPicker) {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = SHOPPING_LISTS_ROUTE,
                modifier = Modifier.padding(innerPadding).consumeWindowInsets(innerPadding),
            ) {
                composable(SHOPPING_LISTS_ROUTE) {
                    MVVMLearningTheme(darkTheme = true) {
                        ShoppingListsRoute(
                            onOpenList = { id ->
                                // Ignore another tap once the picker has started navigating away.
                                if (navController.currentDestination?.route == SHOPPING_LISTS_ROUTE) {
                                    navController.navigate("$INGREDIENTS_ROUTE/$id")
                                }
                            },
                        )
                    }
                }
                composable(
                    route = INGREDIENTS_PATTERN,
                    arguments = listOf(navArgument(LIST_ID_ARG) { type = NavType.IntType }),
                ) {
                    MVVMLearningTheme(darkTheme = false) {
                        IngredientsRoute(
                            onBack = {
                                navController.popBackStack(SHOPPING_LISTS_ROUTE, inclusive = false)
                            },
                        )
                    }
                }
            }
        }
    }
}
