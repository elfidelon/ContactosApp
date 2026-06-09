package com.example.contactosapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.contactosapp.navigation.AppNavigation
import com.example.contactosapp.ui.theme.ContactosAppTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            ContactosAppTheme {

                AppNavigation()
            }
        }
    }
}
