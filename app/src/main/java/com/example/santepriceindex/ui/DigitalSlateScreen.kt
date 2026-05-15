package com.example.santepriceindex.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun DigitalSlateScreen(viewModel: PriceViewModel = viewModel()) {
    val items by viewModel.items.collectAsState()
    var currentIndex by remember { mutableStateOf(0) }
    
    // High contrast theme: Yellow on Black as requested
    val slateBackground = Color.Black
    val slateText = Color.Yellow

    if (items.isEmpty()) {
        Box(
            modifier = Modifier.fillMaxSize().background(slateBackground),
            contentAlignment = Alignment.Center
        ) {
            Text("No Price Data", color = slateText)
        }
        return
    }

    // Ensure index is valid
    val currentItem = items.getOrElse(currentIndex % items.size) { items[0] }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(slateBackground)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "TODAY'S PRICE",
            color = slateText,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Text(
            text = currentItem.name.uppercase(),
            color = slateText,
            fontSize = 80.sp,
            fontWeight = FontWeight.ExtraBold,
            textAlign = TextAlign.Center,
            lineHeight = 90.sp
        )
        
        Text(
            text = "₹${currentItem.mandiPrice.toInt()}", 
            color = slateText,
            fontSize = 120.sp,
            fontWeight = FontWeight.Black,
            textAlign = TextAlign.Center
        )
        
        Text(
            text = "per kg",
            color = slateText,
            fontSize = 24.sp
        )

        Spacer(modifier = Modifier.height(64.dp))

        Button(
            onClick = { currentIndex = (currentIndex + 1) % items.size },
            colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray, contentColor = Color.Yellow)
        ) {
            Text("NEXT ITEM")
        }
    }
}
