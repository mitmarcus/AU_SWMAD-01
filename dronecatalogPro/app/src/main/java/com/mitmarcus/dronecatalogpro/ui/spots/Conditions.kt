package com.mitmarcus.dronecatalogpro.ui.spots

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.mitmarcus.dronecatalogpro.data.weather.FlyVerdict
import com.mitmarcus.dronecatalogpro.data.weather.FlyingConditions
import com.mitmarcus.dronecatalogpro.data.weather.HourForecast
import com.mitmarcus.dronecatalogpro.data.weather.weatherDescription

// Weather part of the spot screen: verdict, weather now, calmest hour and next 12 hours
@Composable
fun Conditions(conditions: FlyingConditions) {
    val now = conditions.current

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = verdictColor(conditions.verdict))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(conditions.verdict.title, style = MaterialTheme.typography.headlineSmall, color = Color.Black)
            Text(conditions.verdict.advice, style = MaterialTheme.typography.bodyMedium, color = Color.Black)
        }
    }

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text("Now (${now.time.substringAfter('T')})", style = MaterialTheme.typography.titleMedium)
            Text(weatherDescription(now.weatherCode))
            Text("Temperature: %.1f °C".format(now.temperature))
            Text("Wind: %.1f m/s, gusts %.1f m/s".format(now.windSpeed, now.windGusts))
            Text("Precipitation: %.1f mm".format(now.precipitation))
        }
    }

    conditions.bestHour?.let { best ->
        Text(
            "Calmest hour in the next 12: ${best.time} (gusts %.1f m/s, %d%% rain)".format(
                best.windGusts, best.rainChance
            ),
            style = MaterialTheme.typography.titleSmall
        )
    }

    Text("Next 12 hours", style = MaterialTheme.typography.titleMedium)
    Card(modifier = Modifier.fillMaxWidth()) {
        conditions.hours.forEachIndexed { index, hour ->
            if (index > 0) HorizontalDivider()
            HourRow(hour)
        }
    }
}

@Composable
private fun HourRow(hour: HourForecast) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(hour.time, style = MaterialTheme.typography.titleSmall)
        Text("%.1f / %.1f m/s".format(hour.windSpeed, hour.windGusts))
        Text("${hour.rainChance}% rain")
    }
}

private fun verdictColor(verdict: FlyVerdict) = when (verdict) {
    FlyVerdict.GOOD -> Color(0xFF81C784)
    FlyVerdict.MARGINAL -> Color(0xFFFFD54F)
    FlyVerdict.NO_FLY -> Color(0xFFE57373)
}
