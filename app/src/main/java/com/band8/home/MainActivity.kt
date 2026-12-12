package com.band8.home

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.band8.home.ui.HomeScreen
import com.band8.home.ui.Skins

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var palette by remember { mutableStateOf(Skins.first()) }
            val scheme = if (palette.dark) {
                darkColorScheme(primary = palette.accent, background = palette.background, surface = palette.surface)
            } else {
                lightColorScheme(primary = palette.accent, background = palette.background, surface = palette.surface)
            }
            MaterialTheme(colorScheme = scheme) {
                HomeScreen(palette = palette, current = palette.skin, onSkin = { palette = it })
            }
        }
    }
}
