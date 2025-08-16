package com.sky.newsjetpack.ui.navigation

import android.graphics.drawable.Icon
import android.net.Uri
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector
import com.sky.newsjetpack.data.Article
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json


sealed class BottomNavScreen(val route: String, val title: String, val icon: ImageVector) {
    data object Home : BottomNavScreen("home", "Home", Icons.Default.Home)
    data object Search : BottomNavScreen("search", "Search", Icons.Default.Search)
    data object BookMark : BottomNavScreen("bookmark", "Bookmark", Icons.Default.Favorite)
    data object Settings : BottomNavScreen("setting", "Settings", Icons.Default.Settings)
    data object Notification: BottomNavScreen("notification","Notification",Icons.Default.Notifications)

    data object Detail : BottomNavScreen("detail/{article}", "Detail", Icons.Default.Info) {
        fun createRoute(article: Article): String {
            val json = Json.encodeToString(article) // uses extension function
            return "detail/${Uri.encode(json)}"
        }
    }

    data object ViewAll : BottomNavScreen("viewall/{type}","viewall", Icons.Default.Info){
        fun createRoute(type: String): String {
            return "viewall/$type"
        }
    }

}