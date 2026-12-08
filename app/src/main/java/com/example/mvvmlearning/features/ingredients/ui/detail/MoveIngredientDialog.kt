package com.example.mvvmlearning.features.ingredients.ui.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.mvvmlearning.R
import com.example.mvvmlearning.features.ingredients.ui.MoveIngredientUiState

@Composable
internal fun MoveIngredientDialog(
    state: MoveIngredientUiState,
    onDismiss: () -> Unit,
    onMove: (Int) -> Unit,
) {
    // The ViewModel supplies destinations and tracks the save while the dialog renders that state.
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.move_item_title, state.ingredient.name)) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                val error = state.error
                if (error != null) {
                    Text(stringResource(error), color = MaterialTheme.colorScheme.error)
                }
                if (state.isLoading || state.isMoving) {
                    LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
                }
                if (state.destinations.isEmpty() && !state.isLoading && error == null) {
                    Text(stringResource(R.string.move_no_other_lists))
                }
                if (state.destinations.isNotEmpty()) {
                    LazyColumn(modifier = Modifier.heightIn(max = 240.dp)) {
                        items(state.destinations, key = { it.id }) { destination ->
                            Surface(
                                onClick = { onMove(destination.id) },
                                enabled = !state.isMoving,
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                            ) {
                                Text(destination.name, modifier = Modifier.padding(12.dp))
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss, enabled = !state.isMoving) {
                Text(stringResource(android.R.string.cancel))
            }
        },
    )
}
