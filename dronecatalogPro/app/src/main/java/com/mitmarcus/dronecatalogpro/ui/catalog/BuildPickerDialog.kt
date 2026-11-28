package com.mitmarcus.dronecatalogpro.ui.catalog

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.mitmarcus.dronecatalogpro.data.DroneBuild

// Pick a build to add the part to, or start a new one
@Composable
fun BuildPickerDialog(
    builds: List<DroneBuild>,
    onPick: (DroneBuild) -> Unit,
    onNewBuild: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add to which build?") },
        text = {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                if (builds.isEmpty()) Text("You have no builds yet.")
                builds.forEach { build ->
                    ListItem(
                        headlineContent = { Text(build.name) },
                        supportingContent = { Text("${build.partCount} parts, €${build.totalPrice}") },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                        trailingContent = {
                            TextButton(onClick = { onPick(build) }) { Text("Add") }
                        }
                    )
                }
            }
        },
        confirmButton = { TextButton(onClick = onNewBuild) { Text("New build") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}
