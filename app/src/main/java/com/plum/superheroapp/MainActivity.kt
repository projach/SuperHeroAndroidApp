package com.plum.superheroapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.plum.superheroapp.ui.heroList.HeroListScreen
import com.plum.superheroapp.ui.theme.SuperheroappTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SuperheroappTheme {
                HeroListScreen()
            }
        }
    }
}

