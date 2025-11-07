package com.kreggscode.hungarianalphabets.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import com.kreggscode.hungarianalphabets.ui.components.*
import com.kreggscode.hungarianalphabets.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigateToAlphabets: () -> Unit,
    onNavigateToScanner: () -> Unit,
    onNavigateToChat: () -> Unit,
    onNavigateToCulture: (String) -> Unit,
    isDarkMode: Boolean,
    onThemeToggle: () -> Unit
) {
    val isDark = MaterialTheme.colorScheme.background == BackgroundDark

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        contentPadding = PaddingValues(top = 60.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // Header with theme toggle
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "გამარჯობა!",
                        style = MaterialTheme.typography.displaySmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Welcome to Georgian AI",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
                    )
                }
                IconButton(
                    onClick = onThemeToggle,
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(
                        imageVector = if (isDarkMode) Icons.Default.LightMode else Icons.Default.DarkMode,
                        contentDescription = "Toggle theme",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }

        // Stats Cards
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard(
                    icon = Icons.Default.TextFields,
                    label = "Letters",
                    value = "33",
                    modifier = Modifier.weight(1f)
                )
                StatCard(
                    icon = Icons.Default.Star,
                    label = "Progress",
                    value = "0%",
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Quick Actions
        item {
            Text(
                text = "Quick Actions",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                GlassmorphicCard(
                    modifier = Modifier.weight(1f),
                    onClick = onNavigateToScanner
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            PulsingIcon(
                                icon = Icons.Default.CameraAlt,
                                modifier = Modifier.size(40.dp)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Scan",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                GlassmorphicCard(
                    modifier = Modifier.weight(1f),
                    onClick = onNavigateToChat
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            PulsingIcon(
                                icon = Icons.Default.Chat,
                                modifier = Modifier.size(40.dp),
                                tint = if (isDark) SecondaryDark else SecondaryLight
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "AI Chat",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }

        // Learning Categories
        item {
            Text(
                text = "Learning Categories",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        item {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                CategoryCard(
                    icon = Icons.Default.TextFields,
                    title = "Georgian Alphabet",
                    description = "Learn all 33 letters of Mkhedruli script",
                    onClick = onNavigateToAlphabets
                )

                CategoryCard(
                    icon = Icons.Default.Public,
                    title = "Georgian Culture",
                    description = "Explore 3000+ years of rich history",
                    onClick = { onNavigateToCulture("history") }
                )

                CategoryCard(
                    icon = Icons.Default.Restaurant,
                    title = "Georgian Cuisine",
                    description = "UNESCO Intangible Cultural Heritage",
                    onClick = { onNavigateToCulture("cuisine") }
                )

                CategoryCard(
                    icon = Icons.Default.MenuBook,
                    title = "Georgian Grammar",
                    description = "Unique linguistic structure",
                    onClick = { onNavigateToCulture("grammar") }
                )

                CategoryCard(
                    icon = Icons.Default.Celebration,
                    title = "Georgian Traditions",
                    description = "Ancient customs and celebrations",
                    onClick = { onNavigateToCulture("traditions") }
                )
            }
        }

        // AI Assistant Card
        item {
            PremiumCard(
                onClick = onNavigateToChat
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    PulsingIcon(
                        icon = Icons.Default.AutoAwesome,
                        modifier = Modifier.size(48.dp),
                        tint = if (isDark) TertiaryDark else TertiaryLight
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "AI Language Assistant",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Ask me anything about Georgian!",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                        )
                    }
                    Icon(
                        imageVector = Icons.Default.ArrowForward,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}
