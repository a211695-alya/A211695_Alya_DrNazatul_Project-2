package com.example.a211695_docnazatulaini_project2

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.foundation.clickable
import com.example.a211695_docnazatulaini_project2.viewmodel.RideViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OfferScreen(
    navController: NavController,
    viewModel: RideViewModel
) {

    val state = viewModel.uiState

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Ride Offer") },

                navigationIcon = {
                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text("Trip Information",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    Text("From: ${state.from}",)
                    Text("To: ${state.to}")

                }
            }
            Spacer(modifier = Modifier.height(20.dp))

            Text(
                "Choose Ride",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(10.dp))

            RideOption(
                type = "Ride",
                price = calculateDisplayFare(state.distance, "Ride")
            ) {
                /*process selected ride*/
                viewModel.selectRide("Ride")
                navController.navigate("payment")
            }
            RideOption(
                type = "Comfort",
                price = calculateDisplayFare(state.distance, "Comfort")
            ) {
                viewModel.selectRide("Comfort")
                navController.navigate("payment")
            }
            RideOption(
                type = "6-Seater",
                price = calculateDisplayFare(state.distance, "6-Seater")
            ) {
                viewModel.selectRide("6-Seater")
                navController.navigate("payment")
            }
        }
    }
}
fun calculateDisplayFare(distanceKm: Double,rideType: String): String {

    val baseFare = when (rideType) {
        "Comfort" -> 8.0
        "6-Seater" -> 12.0
        else -> 5.0
    }
    val ratePerKm = 0.8
    val totalFare = baseFare + (distanceKm * ratePerKm)
    return "RM%.2f".format(totalFare)
}

@Composable
fun RideOption(
    type: String,
    price: String,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .clickable {
                onClick()
            },

        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {

        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                type, color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                price, color = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}