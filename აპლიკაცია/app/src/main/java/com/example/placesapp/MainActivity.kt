package com.example.placesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.placesapp.ui.navigation.AppNavigation
import com.example.placesapp.ui.theme.PlacesAppTheme

/**
 * MainActivity — აპლიკაციის ერთადერთი Activity (Single Activity architecture).
 * ყველა ეკრანი Compose-ის NavHost-ის მეშვეობით იმართება.
 *
 * savedInstanceState (Bundle) — Android-ის სისტემური მდგომარეობის შენახვა.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Repository აპლიკაციის კლასიდან (გაზიარებული ინსტანცია)
        val repository = (application as PlacesApplication).repository

        setContent {
            PlacesAppTheme {
                AppNavigation(repository = repository)
            }
        }
    }
}
