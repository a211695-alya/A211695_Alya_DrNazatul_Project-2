package com.example.a211695_docnazatulaini_project2

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(navController: NavController) {

    var notificationEnabled by remember {
        mutableStateOf(true)
    }

    var selectedTheme by remember {
        mutableStateOf("System Default")
    }

    var showThemeDialog by remember {
        mutableStateOf(false)
    }

    var showDeleteDialog by remember {
        mutableStateOf(false)
    }

    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        "Settings",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                },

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

            // 🔹 Appearance
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        showThemeDialog = true
                    },

                shape = RoundedCornerShape(16.dp)
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),

                    horizontalArrangement =
                        Arrangement.SpaceBetween,

                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Column {

                        Text(
                            "Appearance",
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text(
                            selectedTheme,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }

                    Icon(
                        Icons.Default.KeyboardArrowRight,
                        contentDescription = "Arrow"
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 🔹 Notifications
            Card(
                modifier = Modifier.fillMaxWidth(),

                shape = RoundedCornerShape(16.dp)
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),

                    horizontalArrangement =
                        Arrangement.SpaceBetween,

                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        "Notifications",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Switch(
                        checked = notificationEnabled,

                        onCheckedChange = {
                            notificationEnabled = it
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // 🔹 Account Section
            Text(
                "Account",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            // 🔹 Logout
            OutlinedButton(
                onClick = {

                    navController.navigate("main") {

                        popUpTo("main") {
                            inclusive = true
                        }
                    }
                },

                modifier = Modifier.fillMaxWidth()
            ) {

                Text("Logout")
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 🔹 Delete Account
            Button(
                onClick = {
                    showDeleteDialog = true
                },

                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error
                ),

                modifier = Modifier.fillMaxWidth()
            ) {

                Text("Delete Account")
            }
        }

        // 🔹 Theme Dialog
        if (showThemeDialog) {

            AlertDialog(

                onDismissRequest = {
                    showThemeDialog = false
                },

                title = {
                    Text("Choose Theme")
                },

                text = {

                    Column {

                        listOf(
                            "Light Mode",
                            "Dark Mode",
                            "System Default"
                        ).forEach { theme ->

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {

                                        selectedTheme = theme

                                        showThemeDialog = false
                                    }
                                    .padding(12.dp)
                            ) {

                                RadioButton(
                                    selected =
                                        selectedTheme == theme,

                                    onClick = {

                                        selectedTheme = theme

                                        showThemeDialog = false
                                    }
                                )

                                Spacer(
                                    modifier = Modifier.width(8.dp)
                                )

                                Text(theme)
                            }
                        }
                    }
                },

                confirmButton = {}
            )
        }

        // 🔹 Delete Dialog
        if (showDeleteDialog) {

            AlertDialog(

                onDismissRequest = {
                    showDeleteDialog = false
                },

                title = {
                    Text("Delete Account")
                },

                text = {
                    Text(
                        "Are you sure you want to delete your account?"
                    )
                },

                confirmButton = {

                    TextButton(
                        onClick = {

                            showDeleteDialog = false

                            navController.navigate("main")
                        }
                    ) {

                        Text("Delete")
                    }
                },

                dismissButton = {

                    TextButton(
                        onClick = {
                            showDeleteDialog = false
                        }
                    ) {

                        Text("Cancel")
                    }
                }
            )
        }
    }
}