package com.example.a216584_drnelson_lab04

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.example.a216584_drnelson_lab04.ui.theme.TransitMateTheme
import kotlinx.coroutines.launch

enum class TransitScreen { Home, RoutePreview, Details }

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TransitMateTheme {
                MainAppContainer()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppContainer(
    navController: NavHostController = rememberNavController(),
    transitViewModel: TransitViewModel = viewModel()
) {
    val uiState by transitViewModel.uiState.collectAsState()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {

            ModalDrawerSheet(
                modifier = Modifier.fillMaxWidth(0.6f),
                drawerContainerColor = Color(0xFFE8F5E9)
            ) {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    "TransitMate Menu",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.titleLarge,
                    color = Color(0xFF1B5E20),
                    fontWeight = FontWeight.Bold
                )
                HorizontalDivider()

                NavigationDrawerItem(
                    label = { Text("Settings") },
                    selected = false,
                    icon = { Icon(Icons.Default.Settings, contentDescription = null) },
                    onClick = { /* Demo Only */ },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
                NavigationDrawerItem(
                    label = { Text("Profile") },
                    selected = false,
                    icon = { Icon(Icons.Default.Person, contentDescription = null) },
                    onClick = { /* Demo Only */ },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
            }
        }
    ) {

        NavHost(
            navController = navController,
            startDestination = TransitScreen.Home.name
        ) {
            composable(route = TransitScreen.Home.name) {
                HomeScreen(
                    onSearchNavigate = { input ->
                        transitViewModel.updateDestination(input)
                        navController.navigate(TransitScreen.RoutePreview.name)
                    },
                    onMenuClick = {
                        scope.launch { drawerState.open() }
                    }
                )
            }
            composable(route = TransitScreen.RoutePreview.name) {
                RoutePreviewScreen(
                    uiState = uiState,
                    onRouteSelected = { terminal, time, dist ->
                        transitViewModel.selectRoute(terminal, time, dist)
                        navController.navigate(TransitScreen.Details.name)
                    },
                    onBackButtonClicked = { navController.popBackStack() }
                )
            }
            composable(route = TransitScreen.Details.name) {
                DetailsScreen(
                    uiState = uiState,
                    onHomeButtonClicked = {
                        navController.popBackStack(TransitScreen.Home.name, inclusive = false)
                    }
                )
            }
        }
    }
}