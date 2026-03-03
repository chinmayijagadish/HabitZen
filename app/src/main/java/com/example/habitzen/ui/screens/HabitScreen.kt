package com.example.habitzen.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.habitzen.model.Habit

@Composable
fun HabitScreen() {

    var habits by remember {
        mutableStateOf(
            listOf(
                Habit("Exercise", "Health"),
                Habit("Reading", "Learning"),
                Habit("Meditation", "Mindfulness")
            )
        )
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {

        items(habits) { habit ->

            var expanded by remember { mutableStateOf(false) }
            var favorite by remember { mutableStateOf(false) }

            val animatedColor by animateColorAsState(
                targetValue = if (favorite) Color.Red else Color.Gray,
                label = ""
            )

            Card(
                modifier = Modifier
                    .padding(12.dp)
                    .fillMaxWidth()
                    .animateContentSize(),
                shape = MaterialTheme.shapes.medium
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {

                        Text(
                            text = habit.name,
                            style = MaterialTheme.typography.titleLarge
                        )

                        IconButton(
                            onClick = { favorite = !favorite }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Favorite,
                                contentDescription = null,
                                tint = animatedColor
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = { expanded = !expanded },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary
                        )
                    ) {
                        Text("Toggle Details")
                    }

                    if (expanded) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Category: ${habit.category}",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }
    }
}