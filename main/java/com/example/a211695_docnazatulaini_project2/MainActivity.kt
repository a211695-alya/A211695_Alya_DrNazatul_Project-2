package com.example.a211695_docnazatulaini_project2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Icon
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.navigation.NavController
import androidx.navigation.compose.*
import androidx.navigation.compose.rememberNavController
import com.example.a211695_docnazatulaini_project2.data.RideDatabase
import androidx.activity.viewModels
import com.example.a211695_docnazatulaini_project2.viewmodel.RideViewModelFactory
import com.example.a211695_docnazatulaini_project2.repository.RideRepository
import com.example.a211695_docnazatulaini_project2.ui.theme.A211695_DocNazatulAini_Project2Theme
import com.example.a211695_docnazatulaini_project2.viewmodel.RideViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: RideViewModel by viewModels {
        val database = RideDatabase.getDatabase(applicationContext)
        val repository = RideRepository(database.rideDao())
        RideViewModelFactory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            A211695_DocNazatulAini_Project2Theme {
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = "main"
                ) {

                    composable("main") {
                        MainScreen(navController, viewModel)
                    }

                    composable("search") {
                        SearchScreen(navController, viewModel)
                    }

                    composable("offer") {
                        OfferScreen(navController, viewModel)
                    }

                    composable("payment") {
                        PaymentScreen(navController, viewModel)
                    }

                    composable("confirm") {
                        ConfirmationScreen(navController, viewModel)
                    }

                    composable("profile") {
                        ProfileScreen(navController)
                    }

                    composable("history") {
                        HistoryScreen(navController, viewModel)
                    }
                    composable("weather") {
                        WeatherScreen(navController, viewModel)
                    }

                    composable("settings") {
                        SettingsScreen(navController)
                    }
                }
            }
        }
    }
}
@Composable
fun MainScreen(
    navController: NavController,
    viewModel: RideViewModel,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Map
        Box(
            modifier = Modifier
                .weight(5f)
                .fillMaxWidth()
        ) {
            Image(
                painter = painterResource(R.drawable.map2),
                contentDescription = "Map View",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            Box(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(20.dp)
                    .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(8.dp))
                    .clickable {
                        navController.navigate("search")
                    }
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.LocationOn, contentDescription = "Location",
                        tint = MaterialTheme.colorScheme.primary)
                    Text(
                        text = " Pickup: Jalan Pintar 5 1",
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight= FontWeight.Bold,
                        fontSize = 16.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            var expandedMenu by remember { mutableStateOf(false) }

            Box(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(16.dp)
            ) {

                IconButton(
                    onClick = { expandedMenu = true },
                    modifier = Modifier
                        .background(
                            MaterialTheme.colorScheme.surface,
                            RoundedCornerShape(50.dp)
                        )
                ) {
                    Icon(
                        Icons.Default.Menu,
                        contentDescription = "Menu",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }

                DropdownMenu(
                    expanded = expandedMenu,
                    onDismissRequest = { expandedMenu = false
                    }
                ) {

                    DropdownMenuItem(
                        text = { Text("Profile") },
                        onClick = {
                            expandedMenu = false
                            navController.navigate("profile")
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Ride History") },
                        onClick = {
                            expandedMenu = false
                            navController.navigate("history")
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Weather") },
                        onClick = {
                            expandedMenu = false
                            navController.navigate("weather")
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Settings") },
                        onClick = {
                            expandedMenu = false
                            navController.navigate("settings")
                        }
                    )
                }
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Default.LocalTaxi, contentDescription = "Ride",
                    tint = MaterialTheme.colorScheme.primary)
                Text("Ride", color = MaterialTheme.colorScheme.onSurface, style = MaterialTheme.typography.titleMedium)
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Default.DirectionsCar, contentDescription = "Comfort",
                    tint = MaterialTheme.colorScheme.primary)
                Text("Comfort", color = MaterialTheme.colorScheme.onSurface, style = MaterialTheme.typography.titleMedium)
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Default.AirportShuttle, contentDescription = "6-Seater",
                    tint = MaterialTheme.colorScheme.primary)
                Text("6-Seater",color = MaterialTheme.colorScheme.onSurface, style = MaterialTheme.typography.titleMedium)
            }
        }
        // Bahagian bawah box + senarai lokasi
        Column(
            modifier = Modifier
                .weight(2f)
                .fillMaxWidth()
                .padding(8.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.Top
        ) {
            // Search box
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp)
                    .background(
                        MaterialTheme.colorScheme.surfaceContainer,
                        RoundedCornerShape(12.dp)
                    )
                    .clickable {
                        navController.navigate("search")
                    }
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(12.dp)
                ) {
                    Icon(Icons.Default.Search, contentDescription = "Search",
                        tint = MaterialTheme.colorScheme.primary)
                    Text(
                        text = " Where to & for how much?",
                        style = MaterialTheme.typography.titleMedium,
                        fontSize = 19.sp,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                }
            }
            // lokasi
            val locations = listOf(
                "Shaftsbury Putrajaya",
                "IOI City Mall",
                "MRT Kajang"
            )
            locations.forEach { location ->

                var expanded by remember { mutableStateOf(false) }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                        .clickable { expanded = !expanded }
                        .animateContentSize(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainer
                    )
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.Place,
                                contentDescription = "Location",
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                " $location",
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        if (expanded) {
                            Text(
                                text = "Estimated fare: RM10 - RM20",
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.padding(top = 8.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
}
