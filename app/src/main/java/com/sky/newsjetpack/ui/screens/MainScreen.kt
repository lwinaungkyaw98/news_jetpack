package com.sky.newsjetpack.ui.screens

import android.net.Uri
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.sky.newsjetpack.data.Article
import com.sky.newsjetpack.ui.navigation.BottomNavScreen
import com.sky.newsjetpack.ui.navigation.CustomBottomNavigation
import kotlinx.serialization.json.Json

@Composable
fun MainScreen(
    onToggleDarkMode: (Boolean) -> Unit,
    isDarkMode: Boolean
) {
    val navController = rememberNavController()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val screens = listOf(
        BottomNavScreen.Home,
        BottomNavScreen.BookMark,
        BottomNavScreen.Settings
    )

    val shouldShowBottomBar = screens.any { it.route == currentRoute }

    Scaffold(
        bottomBar = {
            if (shouldShowBottomBar) {
                CustomBottomNavigation(navController = navController, items = screens)
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = BottomNavScreen.Home.route,
            modifier = Modifier.padding(paddingValues)
        ) {
            composable(BottomNavScreen.Home.route) { HomeScreen(navController) }
            composable(BottomNavScreen.Search.route) { SearchScreen(navController) }
            composable(BottomNavScreen.BookMark.route){ BookMarkScreen(navController) }
            composable(BottomNavScreen.Settings.route) { SettingScreen(
                isDarkMode = isDarkMode,
                onToggleDarkMode = onToggleDarkMode
            ) }
            composable(BottomNavScreen.Notification.route){ NotificationScreen(navController) }
            composable(
                route = BottomNavScreen.Detail.route,
                arguments = listOf(navArgument("article") { type = NavType.StringType })
            ) { backStackEntry ->
                val json = backStackEntry.arguments?.getString("article")
                val article = json?.let { Json.decodeFromString<Article>(Uri.decode(it)) }
                if (article != null) {
                    DetailScreen(
                        article = article,
                        onBackClick = { navController.popBackStack()
                        }
                    )
                }
            }

            composable(
                route = BottomNavScreen.ViewAll.route,
                arguments = listOf(navArgument("type") { type = NavType.StringType })
            ) { backStackEntry ->
                val type = backStackEntry.arguments?.getString("type")
                if (type != null) {
                    ViewAllScreen(
                        type = type,
                        onBackClick = { navController.popBackStack()
                        }
                    )
                }
            }


        }
    }

}
