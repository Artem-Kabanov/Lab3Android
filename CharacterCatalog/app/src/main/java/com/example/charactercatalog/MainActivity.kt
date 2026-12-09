package com.example.charactercatalog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.view.WindowCompat
import com.example.charactercatalog.ui.navigation.AppNavigation
import com.example.charactercatalog.ui.theme.CharacterCatalogTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, true)
        setContent { CharacterCatalogTheme { AppNavigation() } }
    }
}
