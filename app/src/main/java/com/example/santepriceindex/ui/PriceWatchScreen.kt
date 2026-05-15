package com.example.santepriceindex.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.santepriceindex.data.MandiItem

@Composable
fun PriceWatchScreen(viewModel: PriceViewModel = viewModel()) {
    val items by viewModel.items.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Market Price Watch", style = MaterialTheme.typography.headlineMedium)
            Button(onClick = { viewModel.refreshPrices() }) {
                Text("Refresh")
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        if (items.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("No data found in Firestore. Make sure to upload mock data.")
            }
        } else {
            LazyColumn {
                items(items) { item ->
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp).fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(item.name, style = MaterialTheme.typography.titleLarge)
                                Text("Mandi Price: ₹${item.mandiPrice}/kg", style = MaterialTheme.typography.bodyMedium)
                            }
                            TrendIndicator(item.trend)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TrendIndicator(trend: String) {
    val (text, color) = when (trend.uppercase()) {
        "UP" -> "▲ Rising" to Color.Red
        "DOWN" -> "▼ Falling" to Color.Green
        else -> "● Stable" to Color.Gray
    }
    Text(text, color = color, style = MaterialTheme.typography.labelLarge)
}
