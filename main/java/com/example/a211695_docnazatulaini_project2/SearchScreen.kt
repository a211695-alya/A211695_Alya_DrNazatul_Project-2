package com.example.a211695_docnazatulaini_project2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import android.Manifest
import android.content.pm.PackageManager
import androidx.core.content.ContextCompat
import androidx.compose.ui.platform.LocalContext
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import com.example.a211695_docnazatulaini_project2.viewmodel.RideViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    navController: NavController,
    viewModel: RideViewModel
) {

    var fromLocation by remember { mutableStateOf("") }
    var toLocation by remember { mutableStateOf("") }
    var resultText by remember { mutableStateOf("") }
    val context = LocalContext.current

    val locationHelper = remember {
        LocationHelper(context)
    }

    val permissionLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.RequestPermission()
        ) { isGranted ->

            if (isGranted) {

                locationHelper.getCurrentLocation {
                    fromLocation = it
                }

            } else {

                resultText = "Location permission denied"
            }
        }

    Scaffold(

        topBar = {
            TopAppBar(
                title = {Text("Search Location") },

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
                .background(MaterialTheme.colorScheme.background)
                .padding(paddingValues)
                .padding(16.dp)
        ) {

            OutlinedTextField(
                value = fromLocation,
                onValueChange = { fromLocation = it },
                label = { Text("From") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = toLocation,
                onValueChange = { toLocation = it },
                label = { Text("To") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {

                    if (
                        ContextCompat.checkSelfPermission(
                            context,
                            Manifest.permission.ACCESS_FINE_LOCATION
                        ) == PackageManager.PERMISSION_GRANTED
                    ) {

                        locationHelper.getCurrentLocation {
                            fromLocation = it
                        }
                    }else {
                        permissionLauncher.launch(
                            Manifest.permission.ACCESS_FINE_LOCATION
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Use Current Location")
            }

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = {

                    if (fromLocation.isNotBlank() &&
                        toLocation.isNotBlank()
                    ) {
                        viewModel.updateRide(fromLocation,toLocation)
                        navController.navigate("offer")
                    } else {
                        resultText = "Please fill both fields"
                    }
                },

                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Confirm")
            }

            if (resultText.isNotEmpty()) {

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = resultText,
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}