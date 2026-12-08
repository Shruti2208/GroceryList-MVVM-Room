package com.example.mvvmlearning

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.mvvmlearning.features.ingredients.ui.IngredientsScreen
import com.example.mvvmlearning.features.ingredients.ui.IngredientsViewModel
import com.example.mvvmlearning.features.ingredients.ui.LIST_ID_ARG
import com.example.mvvmlearning.features.ingredients.ui.ShoppingListsScreen
import com.example.mvvmlearning.features.ingredients.ui.ShoppingListsViewModel
import com.example.mvvmlearning.ui.theme.MVVMLearningTheme

private const val SHOPPING_LISTS_ROUTE = "shopping-lists"
private const val INGREDIENTS_ROUTE = "ingredients"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MVVMLearningTheme {
                val navController = rememberNavController()
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = SHOPPING_LISTS_ROUTE,
                        modifier = Modifier.padding(innerPadding).consumeWindowInsets(innerPadding),
                    ) {
                        composable(SHOPPING_LISTS_ROUTE) {
                            val listsViewModel: ShoppingListsViewModel = viewModel()
                            ShoppingListsScreen(
                                state = listsViewModel.uiState,
                                onNameChanged = listsViewModel::onNameChanged,
                                onCreateList = listsViewModel::createList,
                                onOpenList = { id ->
                                    if (navController.currentDestination?.route == SHOPPING_LISTS_ROUTE) {
                                        navController.navigate("$INGREDIENTS_ROUTE/$id")
                                    }
                                },
                                onRetry = listsViewModel::loadLists,
                            )
                        }
                        composable(
                            route = "$INGREDIENTS_ROUTE/{$LIST_ID_ARG}",
                            arguments = listOf(navArgument(LIST_ID_ARG) { type = NavType.IntType }),
                        ) {
                            IngredientsDestination(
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
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun IngredientsDestination(onBack: () -> Unit) {
    val ingredientsViewModel: IngredientsViewModel = viewModel()
    val list = ingredientsViewModel.shoppingList
    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = {},
            navigationIcon = {
                TextButton(onClick = onBack) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            painter = painterResource(R.drawable.ic_arrow_back),
                            contentDescription = null,
                        )
                        Text(
                            text = stringResource(R.string.all_lists),
                            modifier = Modifier.padding(start = 4.dp),
                        )
                    }
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            ),
            windowInsets = WindowInsets(0, 0, 0, 0),
        )
        when {
            ingredientsViewModel.isLoadingList -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            list == null -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(stringResource(R.string.list_unavailable))
                }
            }
            else -> IngredientsScreen(
                listName = list.name,
                itemsList = ingredientsViewModel.itemsList,
                onAdd = ingredientsViewModel::addItem,
                onDelete = ingredientsViewModel::removeItem,
                moveIngredientState = ingredientsViewModel.moveIngredientState,
                onOpenMovePicker = ingredientsViewModel::openMovePicker,
                onDismissMovePicker = ingredientsViewModel::dismissMovePicker,
                onMoveIngredient = ingredientsViewModel::moveIngredient,
                onBoughtChanged = ingredientsViewModel::setBought,
                onClearBought = ingredientsViewModel::clearBought,
                selectedFilter = ingredientsViewModel.selectedFilter,
                onFilterChanged = ingredientsViewModel::selectFilter,
                hasBoughtItems = ingredientsViewModel.hasBoughtItems,
            )
        }
    }
}
