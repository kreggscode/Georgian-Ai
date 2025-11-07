package com.kreggscode.hungarianalphabets.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kreggscode.hungarianalphabets.data.model.GeorgianCultureData
import com.kreggscode.hungarianalphabets.ui.components.*

@Composable
fun CultureScreen(
    onTopicClick: (String) -> Unit
) {
    val topics = GeorgianCultureData.topics

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        contentPadding = PaddingValues(top = 60.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item {
            Column {
                Text(
                    text = "Georgian Culture",
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Explore 3000+ years of heritage",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
                )
            }
        }

        items(topics) { topic ->
            val icon = when (topic.id) {
                "history" -> Icons.Default.Public
                "cuisine" -> Icons.Default.Restaurant
                "traditions" -> Icons.Default.Celebration
                "grammar" -> Icons.Default.MenuBook
                else -> Icons.Default.Info
            }

            CategoryCard(
                icon = icon,
                title = topic.title,
                description = topic.description,
                onClick = { onTopicClick(topic.id) }
            )
        }

        item {
            PremiumCard {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Column {
                            Text(
                                text = "Did you know?",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Georgia is home to the world's oldest wine-making tradition, dating back 8,000 years! The traditional Qvevri method is recognized by UNESCO.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CultureDetailScreen(
    topicId: String,
    onBack: () -> Unit
) {
    val topic = GeorgianCultureData.topics.find { it.id == topicId }

    if (topic == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = androidx.compose.ui.Alignment.Center
        ) {
            Text("Topic not found")
        }
        return
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        contentPadding = PaddingValues(top = 60.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item {
            Column {
                Text(
                    text = topic.title,
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = topic.description,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
                )
            }
        }

        item {
            PremiumCard {
                Text(
                    text = topic.content,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    lineHeight = MaterialTheme.typography.bodyLarge.lineHeight
                )
            }
        }

        item {
            AnimatedGradientButton(
                text = "Ask AI About This",
                onClick = { /* Navigate to chat with pre-filled question */ },
                icon = Icons.Default.Chat,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
