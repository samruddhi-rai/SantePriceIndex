package com.example.santepriceindex

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.Monitor
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.santepriceindex.data.PriceRepository
import com.example.santepriceindex.ui.*
import com.example.santepriceindex.ui.theme.SantePriceIndexTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SantePriceIndexTheme {
                val authViewModel: AuthViewModel = viewModel()
                val user by authViewModel.user.collectAsState()

                if (user == null) {
                    LoginScreen(authViewModel)
                } else {
                    MainAppContent(authViewModel)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppContent(authViewModel: AuthViewModel) {
    var currentScreen by remember { mutableStateOf(0) }
    val priceRepository = remember { PriceRepository() }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Sante Price Index") },
                actions = {
                    // Button to initialize Firestore data
                    IconButton(onClick = { priceRepository.uploadMockData() }) {
                        Icon(
                            imageVector = Icons.Default.CloudUpload,
                            contentDescription = "Initialize Data"
                        )
                    }
                    IconButton(onClick = { authViewModel.signOut() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Logout,
                            contentDescription = "Sign Out"
                        )
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = currentScreen == 0,
                    onClick = { currentScreen = 0 },
                    icon = { Icon(Icons.Default.ShowChart, "Price Watch") },
                    label = { Text("Prices") }
                )
                NavigationBarItem(
                    selected = currentScreen == 1,
                    onClick = { currentScreen = 1 },
                    icon = { Icon(Icons.Default.Calculate, "Calculator") },
                    label = { Text("Calc") }
                )
                NavigationBarItem(
                    selected = currentScreen == 2,
                    onClick = { currentScreen = 2 },
                    icon = { Icon(Icons.Default.Monitor, "Slate") },
                    label = { Text("Board") }
                )
            }
        }
    ) { innerPadding ->
        Surface(modifier = Modifier.padding(innerPadding)) {
            when (currentScreen) {
                0 -> PriceWatchScreen()
                1 -> ProfitCalculatorScreen()
                2 -> DigitalSlateScreen()
            }
        }
    }
}
