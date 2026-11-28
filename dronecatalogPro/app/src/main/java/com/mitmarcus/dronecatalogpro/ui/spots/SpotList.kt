package com.mitmarcus.dronecatalogpro.ui.spots

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mitmarcus.dronecatalogpro.data.FlyingSpot

// Spot list in the map's bottom sheet
@Composable
fun SpotList(spots: List<FlyingSpot>, onSpotClick: (FlyingSpot) -> Unit) {
    LazyColumn(modifier = Modifier.fillMaxWidth()) {
        item {
            Text(
                if (spots.size == 1) "1 flying spot" else "${spots.size} flying spots",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
        }
        if (spots.isEmpty()) {
            item {
                Text(
                    "No spots yet. Go to a field and tap \"Save my location\".",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
        items(spots, key = { it.id }) { spot ->
            ListItem(
                headlineContent = { Text(spot.name) },
                supportingContent = { Text("%.5f, %.5f".format(spot.latitude, spot.longitude)) },
                leadingContent = { Icon(Icons.Default.Place, contentDescription = null) },
                // Same color as the sheet instead of the default surface color
                colors = ListItemDefaults.colors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                modifier = Modifier.fillMaxWidth().clickable { onSpotClick(spot) }
            )
        }
    }
}
