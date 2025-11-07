package com.kreggscode.hungarianalphabets

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.core.view.WindowCompat
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.kreggscode.hungarianalphabets.data.model.GeorgianAlphabetData
import com.kreggscode.hungarianalphabets.navigation.Screen
import com.kreggscode.hungarianalphabets.navigation.bottomNavItems
import com.kreggscode.hungarianalphabets.ui.components.FloatingNavigationBar
import com.kreggscode.hungarianalphabets.ui.screens.*
import com.kreggscode.hungarianalphabets.ui.theme.GeorgianAlphabetsAITheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        WindowCompat.setDecorFitsSystemWindows(window, false)
        
        setContent {
            var isDarkMode by remember { mutableStateOf(false) }
            
            GeorgianAlphabetsAITheme(darkTheme = isDarkMode) {
                MainScreen(
                    isDarkMode = isDarkMode,
                    onThemeToggle = { isDarkMode = !isDarkMode }
                )
            }
        }
    }
}

@Composable
fun MainScreen(
    isDarkMode: Boolean,
    onThemeToggle: () -> Unit
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: Screen.Home.route
    
    // Handle back button to navigate to home
    BackHandler {
        if (currentRoute != Screen.Home.route) {
            navController.navigate(Screen.Home.route) {
                popUpTo(Screen.Home.route) { inclusive = false }
            }
        }
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            // Hide navigation bar on Chat screen for better keyboard handling
            if (currentRoute != Screen.Chat.route && 
                !currentRoute.startsWith("alphabet_tracing") &&
                !currentRoute.startsWith("culture_detail")) {
                FloatingNavigationBar(
                    currentRoute = currentRoute,
                    onNavigate = { route ->
                        navController.navigate(route) {
                            popUpTo(Screen.Home.route) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.systemBars)
        ) {
            NavHost(
                navController = navController,
                startDestination = Screen.Home.route
            ) {
                composable(Screen.Home.route) {
                    HomeScreen(
                        onNavigateToAlphabets = {
                            navController.navigate(Screen.Alphabets.route)
                        },
                        onNavigateToScanner = {
                            navController.navigate(Screen.Scanner.route)
                        },
                        onNavigateToChat = {
                            navController.navigate(Screen.Chat.route)
                        },
                        onNavigateToCulture = { topicId ->
                            navController.navigate("culture_detail/$topicId")
                        },
                        isDarkMode = isDarkMode,
                        onThemeToggle = onThemeToggle
                    )
                }

                composable(Screen.Alphabets.route) {
                    AlphabetsScreen(
                        onLetterClick = { letter ->
                            // Navigate to letter detail or tracing
                            navController.navigate("alphabet_tracing/$letter")
                        },
                        onTracingClick = { letter ->
                            navController.navigate("alphabet_tracing/$letter")
                        }
                    )
                }

                composable(Screen.Scanner.route) {
                    ScannerScreen()
                }

                composable(Screen.Chat.route) {
                    ChatScreen()
                }

                composable(Screen.Culture.route) {
                    CultureScreen(
                        onTopicClick = { topicId ->
                            navController.navigate("culture_detail/$topicId")
                        }
                    )
                }

                composable(
                    route = "alphabet_tracing/{letter}",
                    arguments = listOf(navArgument("letter") { type = NavType.StringType })
                ) { backStackEntry ->
                    val letter = backStackEntry.arguments?.getString("letter") ?: "ა"
                    val currentIndex = GeorgianAlphabetData.mkhedruli.indexOfFirst { it.character == letter }
                    
                    AlphabetTracingScreen(
                        letter = letter,
                        onNext = {
                            val nextIndex = (currentIndex + 1) % GeorgianAlphabetData.mkhedruli.size
                            val nextLetter = GeorgianAlphabetData.mkhedruli[nextIndex].character
                            navController.navigate("alphabet_tracing/$nextLetter") {
                                popUpTo("alphabet_tracing/$letter") { inclusive = true }
                            }
                        },
                        onBack = {
                            navController.popBackStack()
                        }
                    )
                }

                composable(
                    route = "culture_detail/{topicId}",
                    arguments = listOf(navArgument("topicId") { type = NavType.StringType })
                ) { backStackEntry ->
                    val topicId = backStackEntry.arguments?.getString("topicId") ?: ""
                    CultureDetailScreen(
                        topicId = topicId,
                        onBack = {
                            navController.popBackStack()
                        }
                    )
                }
            }
        }
    }
}
