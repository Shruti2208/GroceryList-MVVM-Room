package com.example.mvvmlearning

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.mvvmlearning.features.ingredients.ui.IngredientsScreen
import com.example.mvvmlearning.features.ingredients.ui.IngredientsViewModel
import com.example.mvvmlearning.ui.theme.MVVMLearningTheme

class MainActivity : ComponentActivity() {
    private val ingredientsViewModel: IngredientsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MVVMLearningTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    IngredientsScreen(
                        itemsList = ingredientsViewModel.itemsList,
                        onAdd = ingredientsViewModel::addItem,
                        onDelete = ingredientsViewModel::removeItem,
                        modifier = Modifier.padding(innerPadding),
                        onBoughtChanged = ingredientsViewModel::setBought,
                        onClearBought = ingredientsViewModel::clearBought,
                        selectedFilter = ingredientsViewModel.selectedFilter,
                        onFilterChanged = ingredientsViewModel::selectFilter,
                        hasBoughtItems = ingredientsViewModel.hasBoughtItems,
                    )
                }
            }
        }
    }
}
