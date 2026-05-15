package com.example.santepriceindex.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.santepriceindex.data.MandiItem
import com.example.santepriceindex.logic.PriceCalculator

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfitCalculatorScreen(viewModel: PriceViewModel = viewModel()) {
    val items by viewModel.items.collectAsState()
    
    var selectedItem by remember { mutableStateOf<MandiItem?>(null) }
    var transportCost by remember { mutableStateOf("5") }
    var profitMargin by remember { mutableStateOf("20") } // Entered as percentage
    var wastePercent by remember { mutableStateOf("5") } // New: Variable waste
    var expanded by remember { mutableStateOf(false) }

    // Update selectedItem once items are loaded if not already set
    LaunchedEffect(items) {
        if (selectedItem == null && items.isNotEmpty()) {
            selectedItem = items[0]
        }
    }

    val rrp = selectedItem?.let {
        PriceCalculator.calculateRRP(
            mandiPrice = it.mandiPrice,
            transportPerKg = transportCost.toDoubleOrNull() ?: 0.0,
            profitMarginPercentage = profitMargin.toDoubleOrNull() ?: 0.0,
            wastePercentage = wastePercent.toDoubleOrNull() ?: 0.0
        )
    } ?: 0.0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text("Profit Calculator", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text("Set your costs to find the best selling price.", style = MaterialTheme.typography.bodyMedium)
        
        Spacer(modifier = Modifier.height(24.dp))

        if (items.isEmpty()) {
            Text("Loading commodities...")
        } else {
            // Commodity Selector
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = selectedItem?.name ?: "Select Commodity",
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Select Commodity") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    modifier = Modifier.menuAnchor(MenuAnchorType.PrimaryNotEditable).fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    items.forEach { item ->
                        DropdownMenuItem(
                            text = { Text(item.name) },
                            onClick = {
                                selectedItem = item
                                expanded = false
                            }
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Input Fields
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = transportCost,
                onValueChange = { transportCost = it },
                label = { Text("Transport (₹/kg)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.weight(1f)
            )
            OutlinedTextField(
                value = wastePercent,
                onValueChange = { wastePercent = it },
                label = { Text("Waste Loss (%)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = profitMargin,
            onValueChange = { profitMargin = it },
            label = { Text("Desired Profit Margin (%)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Result Card - "Rugged" and Clear
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text("Recommended Retail Price", color = MaterialTheme.colorScheme.onPrimary)
                Text("₹$rrp", style = MaterialTheme.typography.displayLarge, color = MaterialTheme.colorScheme.onPrimary, fontWeight = FontWeight.Black)
                Text("per kg (covers cost + profit)", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.7f))
            }
        }
        
        selectedItem?.let {
            Spacer(modifier = Modifier.height(16.dp))
            Text("Mandi Base Price: ₹${it.mandiPrice}/kg", style = MaterialTheme.typography.labelLarge)
        }
    }
}
