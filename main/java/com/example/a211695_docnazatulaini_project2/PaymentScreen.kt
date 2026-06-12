package com.example.a211695_docnazatulaini_project2

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.a211695_docnazatulaini_project2.viewmodel.RideViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaymentScreen(navController: NavController, viewModel: RideViewModel) {

    val state = viewModel.uiState
    var showDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Payment Method") },
                navigationIcon = {
                    IconButton(onClick = {
                        navController.popBackStack()
                    }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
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
            // Trip Summary
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {

                    Text("Trip Summary",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold)

                    Spacer(modifier = Modifier.height(10.dp))
                    Text("From: ${state.from}")
                    Text("To: ${state.to}")
                    Text("Ride: ${state.rideType}")
                    Text("Fare: ${state.fare}")
                }
            }

            Spacer(modifier = Modifier.height(30.dp))

            Text(
                "Select Payment Method",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(10.dp))

            //Payment options
            listOf("Cash", "Card", "E-Wallet").forEach { method ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                        .clickable {
                            viewModel.updatePayment(method)
                        },
                    colors = CardDefaults.cardColors(
                        containerColor = if (state.payment == method)
                            MaterialTheme.colorScheme.primaryContainer
                        else
                            MaterialTheme.colorScheme.surfaceContainer
                    )
                ) {
                    Row(modifier = Modifier.padding(12.dp)) {

                        RadioButton(
                            selected = state.payment == method,
                            onClick = {
                                viewModel.updatePayment(method)
                            }
                        )
                        Text(method, modifier = Modifier.padding(start = 8.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Confirm Button
            Button(
                onClick = { showDialog = true },
                enabled = state.payment.isNotEmpty(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Confirm Payment")
            }
            // dialog confirm bayar
            if (showDialog) {
                AlertDialog(
                    onDismissRequest = { showDialog = false },

                    title = { Text("Confirm Payment") },
                    text = { Text("Proceed with ${state.payment}?")
                    },

                    confirmButton = {
                        TextButton(onClick = {
                            showDialog = false
                            viewModel.saveRideToHistory()
                            viewModel.saveRideToCloud()

                            navController.navigate("confirm")
                        }) {
                            Text("Yes")
                        }
                    },

                    dismissButton = {
                        TextButton(onClick = {
                            showDialog = false
                        }) {
                            Text("Cancel")
                        }
                    }
                )
            }
        }
    }
}