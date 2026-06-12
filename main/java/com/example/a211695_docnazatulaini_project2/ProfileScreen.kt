package com.example.a211695_docnazatulaini_project2

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(navController: NavController) {

    var name by remember { mutableStateOf("Seroja") }
    var phone by remember {
        mutableStateOf("01123456789")
    }
    var email by remember {
        mutableStateOf("seroja12@gmail.com")
    }
    /*edit mode*/
    var isEditing by remember {
        mutableStateOf(false)
    }
    Scaffold(

        topBar = {
            TopAppBar(
                title = { Text("Profile") },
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
                .padding(20.dp),

            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(20.dp))

            // Profile Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),

                colors = CardDefaults.cardColors(
                    containerColor =
                        MaterialTheme.colorScheme.surfaceContainer
                )
            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        "Personal Information",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    /*profile info*/
                    OutlinedTextField(
                        value = name,
                        onValueChange = {
                            name = it
                        },
                        label = {
                            Text("Name")
                        },
                        enabled = isEditing,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    // Phone
                    OutlinedTextField(
                        value = phone,

                        onValueChange = {
                            phone = it
                        },
                        label = {
                            Text("Phone Number")
                        },
                        enabled = isEditing,

                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Email
                    OutlinedTextField(
                        value = email,

                        onValueChange = {
                            email = it
                        },
                        label = {
                            Text("Email")
                        },
                        enabled = isEditing,

                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // Button
                    Button(
                        onClick = {
                            isEditing = !isEditing
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        if (isEditing) {
                            Text("Save Profile")
                        } else {
                            Icon(
                                Icons.Default.Edit,
                                contentDescription = "Edit"
                            )
                            Spacer(
                                modifier = Modifier.width(8.dp)
                            )
                            Text("Edit Profile")
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(20.dp))

            // Preview Info
            Card(
                modifier = Modifier.fillMaxWidth(),

                shape = RoundedCornerShape(20.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    Text(
                        "Profile Preview",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text("Name: $name")
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Phone: $phone")
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Email: $email")
                }
            }
        }
    }
}