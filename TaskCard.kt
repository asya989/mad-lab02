package com.example.composebasicslab

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// ======================
// TASK CARD COMPONENT
// ======================
@Composable
fun TaskCard(
    title: String,
    description: String,
    priority: String
) {

    val priorityColor = when (priority) {
        "High" -> Color.Red
        "Medium" -> Color(0xFFFF9800)
        "Low" -> Color(0xFF4CAF50)
        else -> Color.Gray
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth()
        ) {

            // LEFT COLORED BORDER
            Box(
                modifier = Modifier
                    .width(10.dp)
                    .height(90.dp)
                    .background(priorityColor)
            )

            Column(
                modifier = Modifier
                    .padding(12.dp)
            ) {

                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Priority: $priority",
                    color = priorityColor,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

// ======================
// SCREEN (3 TASK CARDS)
// ======================
@Composable
fun TaskScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
    ) {

        TaskCard(
            title = "Mobile Application Developer",
            description = "Learning how to develop mobile application",
            priority = "High"
        )

        TaskCard(
            title = "Study Kotlin",
            description = "Revise composables and modifiers",
            priority = "Medium"
        )

        TaskCard(
            title = "Final project",
            description = "Developing mobile app as my final project of the course",
            priority = "Low"
        )
    }
}
@Preview(showBackground = true)
@Composable
fun TaskScreenPreview() {
    TaskScreen()
}