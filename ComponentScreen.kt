package com.example.composebasicslab

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComponentScreen() {

    Scaffold(

        // TOP APP BAR
        topBar = {
            TopAppBar(
                title = { Text("Components") }
            )
        },

        // FLOATING ACTION BUTTON
        floatingActionButton = {
            FloatingActionButton(
                onClick = { }
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add"
                )
            }
        }

    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
                .fillMaxSize()
        ) {

            // CARD
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                elevation = CardDefaults.cardElevation(6.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Simple Card")
                    Text("Material Components Showcase")
                }
            }

            // BUTTON
            Button(
                onClick = { },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Button")
            }

            Spacer(modifier = Modifier.height(8.dp))

            // OUTLINED BUTTON
            OutlinedButton(
                onClick = { },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Outlined Button")
            }

            Spacer(modifier = Modifier.height(8.dp))

            // TEXT BUTTON
            TextButton(
                onClick = { }
            ) {
                Text("Text Button")
            }
        }
    }
}