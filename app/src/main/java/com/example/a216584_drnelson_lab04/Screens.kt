package com.example.a216584_drnelson_lab04

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(onSearchNavigate: (String) -> Unit, onMenuClick: () -> Unit) {
    var searchInput by remember { mutableStateOf("") }
    Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF1B5E20)) {
        Column(modifier = Modifier.fillMaxSize()) {


            IconButton(
                onClick = onMenuClick,
                modifier = Modifier.padding(16.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = "Open Sidebar",
                    tint = Color.White
                )
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("TransitMate", style = MaterialTheme.typography.headlineLarge, color = Color.White, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(32.dp))
                TextField(
                    value = searchInput,
                    onValueChange = { searchInput = it },
                    placeholder = { Text("Where are you going?") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = { onSearchNavigate(searchInput) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
                ) {
                    Text("Find Route")
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                HorizontalDivider(modifier = Modifier.padding(bottom = 8.dp), thickness = 0.5.dp, color = Color.White.copy(alpha = 0.5f))
                Text("Inspired by TransitMate", style = MaterialTheme.typography.labelMedium, color = Color.White.copy(alpha = 0.7f), fontWeight = FontWeight.Light)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RoutePreviewScreen(uiState: TransitUiState, onRouteSelected: (String, String, String) -> Unit, onBackButtonClicked: () -> Unit) {
    val routes = listOf(
        Triple("Terminal Larkin", "25 min", "18.2 km"),
        Triple("Terminal Kempas", "15 min", "10.5 km"),
        Triple("Terminal JB Sentral", "40 min", "22.1 km"),
        Triple("Terminal Skudai", "10 min", "5.2 km"),
        Triple("Terminal Perling", "20 min", "12.8 km")
    )
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Available Routes", color = Color.White) },
                navigationIcon = { IconButton(onClick = onBackButtonClicked) { Icon(Icons.Default.ArrowBack, contentDescription = null, tint = Color.White) } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFF1B5E20))
            )
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding).fillMaxSize().padding(16.dp)) {
            Text("To: ${uiState.destination}", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF1B5E20))
            Spacer(modifier = Modifier.height(16.dp))
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(routes) { route ->
                    Card(
                        modifier = Modifier.fillMaxWidth().clickable { onRouteSelected(route.first, route.second, route.third) },
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9)),
                        elevation = CardDefaults.cardElevation(4.dp)
                    ) {
                        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Column(modifier = Modifier.weight(1f)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(route.first, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF1B5E20))
                                    Icon(
                                        Icons.AutoMirrored.Filled.ArrowForward,
                                        contentDescription = null,
                                        tint = Color(0xFF1B5E20),
                                        modifier = Modifier.size(24.dp).padding(horizontal = 4.dp)
                                    )
                                    Text(uiState.destination, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF1B5E20))
                                }
                                Text("${route.second} | ${route.third}", color = Color.Gray, fontSize = 14.sp)
                            }
                            Icon(Icons.Default.Place, contentDescription = null, tint = Color(0xFF1B5E20))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DetailsScreen(uiState: TransitUiState, onHomeButtonClicked: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Icon(Icons.Default.CheckCircle, contentDescription = null, modifier = Modifier.size(80.dp), tint = Color(0xFF1B5E20))
        Spacer(modifier = Modifier.height(16.dp))
        Text("Trip Confirmed!", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = Color(0xFF1B5E20))
        Card(modifier = Modifier.fillMaxWidth().padding(vertical = 24.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F8E9))) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Route: ${uiState.selectedTerminal} → ${uiState.destination}", fontWeight = FontWeight.Bold)
                Text("Travel Time: ${uiState.estimatedTime}")
                Text("Distance: ${uiState.estimatedDistance}")
            }
        }
        Button(onClick = onHomeButtonClicked, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B5E20))) {
            Text("Finish")
        }
    }
}