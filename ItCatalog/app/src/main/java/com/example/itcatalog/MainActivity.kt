package com.example.itcatalog

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import com.example.itcatalog.ui.navigation.NavGraph
import com.example.itcatalog.ui.theme.ItCatalogTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val prefs = getSharedPreferences("settings", Context.MODE_PRIVATE)

        setContent {
            val systemDark = isSystemInDarkTheme()
            val isDark = rememberSaveable {
                mutableStateOf(prefs.getBoolean("dark_theme", systemDark))
            }

            ItCatalogTheme(darkTheme = isDark.value, dynamicColor = false) {
                NavGraph(
                    isDarkTheme = isDark.value,
                    onToggleTheme = {
                        isDark.value = !isDark.value
                        prefs.edit().putBoolean("dark_theme", isDark.value).apply()
                    }
                )
            }
        }
    }
}
