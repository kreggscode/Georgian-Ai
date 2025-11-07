package com.kreggscode.hungarianalphabets.ui.screens

import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kreggscode.hungarianalphabets.data.model.GeorgianAlphabetData
import com.kreggscode.hungarianalphabets.ui.components.*
import com.kreggscode.hungarianalphabets.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlphabetsScreen(
    onLetterClick: (String) -> Unit,
    onTracingClick: (String) -> Unit
) {
    val letters = GeorgianAlphabetData.mkhedruli

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp)
    ) {
        // Header
        Column(
            modifier = Modifier.padding(top = 60.dp, bottom = 20.dp)
        ) {
            Text(
                text = "Georgian Alphabet",
                style = MaterialTheme.typography.displaySmall,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = "Mkhedruli Script - 33 Letters",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
            )
        }

        // Practice Mode Button
        AnimatedGradientButton(
            text = "Practice Tracing",
            onClick = { onTracingClick(letters.first().character) },
            icon = Icons.Default.Draw,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Alphabet Grid
        LazyVerticalGrid(
            columns = GridCells.Fixed(4),
            contentPadding = PaddingValues(bottom = 100.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(letters) { letter ->
                LetterCard(
                    letter = letter.character,
                    name = letter.name,
                    onClick = { onLetterClick(letter.character) }
                )
            }
        }
    }
}

@Composable
private fun LetterCard(
    letter: String,
    name: String,
    onClick: () -> Unit
) {
    val isDark = MaterialTheme.colorScheme.background == BackgroundDark

    GlassmorphicCard(
        onClick = onClick,
        modifier = Modifier
            .aspectRatio(1f)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = letter,
                fontSize = 32.sp,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = name,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                textAlign = TextAlign.Center
            )
        }
    }
}
