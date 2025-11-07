package com.kreggscode.hungarianalphabets.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    object Home : Screen("home", "Home", Icons.Default.Home)
    object Alphabets : Screen("alphabets", "Alphabets", Icons.Default.TextFields)
    object Scanner : Screen("scanner", "Scanner", Icons.Default.CameraAlt)
    object Chat : Screen("chat", "AI Chat", Icons.Default.Chat)
    object Culture : Screen("culture", "Culture", Icons.Default.Public)
    
    // Detail screens
    object AlphabetDetail : Screen("alphabet_detail/{letter}", "Letter Detail", Icons.Default.Info)
    object AlphabetTracing : Screen("alphabet_tracing/{letter}", "Tracing", Icons.Default.Draw)
    object CultureDetail : Screen("culture_detail/{topicId}", "Culture Detail", Icons.Default.Info)
}

val bottomNavItems = listOf(
    Screen.Home,
    Screen.Alphabets,
    Screen.Scanner,
    Screen.Chat,
    Screen.Culture
)
