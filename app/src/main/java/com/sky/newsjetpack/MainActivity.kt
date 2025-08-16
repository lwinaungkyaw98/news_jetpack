package com.sky.newsjetpack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import com.sky.newsjetpack.ui.screens.MainScreen
import com.sky.newsjetpack.ui.theme.NewsJetpackTheme
import com.sky.newsjetpack.ui.viewmodel.ThemeViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val themeViewModel: ThemeViewModel = hiltViewModel()
            val isDark by themeViewModel.isDarkMode.collectAsState()
            NewsJetpackTheme(darkTheme = isDark) {
                MainScreen(
                    onToggleDarkMode = { themeViewModel.toggleDarkMode(it) },
                    isDarkMode = isDark
                )
            }
        }
    }
}