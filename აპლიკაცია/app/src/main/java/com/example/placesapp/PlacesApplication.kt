package com.example.placesapp

import android.app.Application
import com.example.placesapp.data.local.PlacesDatabase
import com.example.placesapp.data.remote.RetrofitClient
import com.example.placesapp.data.repository.PlacesRepository

/**
 * Application — აპლიკაციის შესვლის წერტილი (entry point).
 * აქ იქმნება Repository ერთხელ, applicationContext-ის გამოყენებით,
 * და ხელმისაწვდომია ყველა ViewModel-ისთვის (მარტივი DI ბიბლიოთეკის გარეშე).
 */
class PlacesApplication : Application() {

    lateinit var repository: PlacesRepository
        private set

    override fun onCreate() {
        super.onCreate()
        val db = PlacesDatabase.getInstance(this)
        repository = PlacesRepository(
            dao = db.placeDao(),
            api = RetrofitClient.apiService
        )
    }
}
