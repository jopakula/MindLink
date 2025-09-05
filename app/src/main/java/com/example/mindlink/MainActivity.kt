package com.example.mindlink

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.example.mindlink.ui.navigation.Navigation
import com.example.mindlink.ui.navigation.Screens
import com.example.mindlink.ui.theme.MindLinkTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
        //test 2
            MindLinkTheme {

                val navHostController = rememberNavController()
                Navigation(
                    navigationController = navHostController,
                    startDestination = Screens.Splash.screen
                )
            }
        }
    }
}
