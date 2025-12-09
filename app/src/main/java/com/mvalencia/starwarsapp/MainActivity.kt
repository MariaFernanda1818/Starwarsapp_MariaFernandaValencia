package com.mvalencia.starwarsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.mvalencia.starwarsapp.ui.navigation.AppNavHost
import com.mvalencia.starwarsapp.ui.theme.StarWarsAppTheme
import com.mvalencia.starwarsapp.utils.MusicPlayer

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        MusicPlayer.start(this)

        setContent {
            StarWarsAppTheme {
                AppNavHost()
            }
        }
    }

    override fun onResume() {
        super.onResume()
        MusicPlayer.resume()
    }

    override fun onPause() {
        super.onPause()
        MusicPlayer.pause()
    }

    override fun onDestroy() {
        super.onDestroy()
        MusicPlayer.stop()
    }
}
