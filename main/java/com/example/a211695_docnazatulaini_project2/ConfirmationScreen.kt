package com.example.a211695_docnazatulaini_project2

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.a211695_docnazatulaini_project2.viewmodel.RideViewModel

@Composable
fun ConfirmationScreen(navController: NavController, viewModel: RideViewModel) {

    val state = viewModel.uiState

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        //Icon success
        Icon(
            imageVector = Icons.Default.CheckCircle,
            contentDescription = "Success",
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(80.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            "Ride Booked!",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text("Payment Successful")
        Spacer(modifier = Modifier.height(20.dp))

        // Info
        Text("From: ${state.from}")
        Text("To: ${state.to}")
        Text("Fare: ${state.fare}")
        Text("Payment: ${state.payment}")

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = {
                navController.navigate("main") {
                    popUpTo("main") { inclusive = true }
                }
            }
        ) {
            Text("Back to Home")
        }
    }
}