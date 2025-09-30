package com.example.pruebaspotify

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.pruebaspotify.ui.theme.PruebaSpotifyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PruebaSpotifyTheme {
                Scaffold(containerColor = MaterialTheme.colorScheme.background) { _ ->
                    HomeScreen(modifier = Modifier)
                }
            }
        }
    }
}
