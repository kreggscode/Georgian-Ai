package com.kreggscode.hungarianalphabets.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kreggscode.hungarianalphabets.ui.components.*
import com.kreggscode.hungarianalphabets.ui.theme.*

@Composable
fun ScannerScreen() {
    val isDark = MaterialTheme.colorScheme.background == BackgroundDark

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Header
        Column(
            modifier = Modifier.padding(top = 60.dp, bottom = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Georgian Scanner",
                style = MaterialTheme.typography.displaySmall,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = "Scan objects and get Georgian names",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        // Camera Placeholder
        GlassmorphicCard(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                PulsingIcon(
                    icon = Icons.Default.CameraAlt,
                    modifier = Modifier.size(80.dp),
                    tint = if (isDark) PrimaryDark else PrimaryLight
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Camera View",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Point camera at objects to identify",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Instructions
        PremiumCard {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "How to use:",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                listOf(
                    "📸 Point your camera at any object",
                    "🔍 AI will identify the object",
                    "🇬🇪 Get the Georgian name and pronunciation",
                    "🗣️ Tap to hear pronunciation"
                ).forEach { instruction ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = instruction,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        // Scan Button
        AnimatedGradientButton(
            text = "Start Scanning",
            onClick = { /* Camera permission and launch */ },
            icon = Icons.Default.CameraAlt,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 100.dp)
        )
    }
}
