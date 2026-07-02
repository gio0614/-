package com.example.placesapp.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/**
 * Room Database — ლოკალური მონაცემთა ბაზა.
 * getInstance() — singleton, რომ ერთი ბაზა იყოს მთელ აპში.
 */
@Database(entities = [PlaceEntity::class], version = 1, exportSchema = false)
abstract class PlacesDatabase : RoomDatabase() {

    abstract fun placeDao(): PlaceDao

    companion object {
        @Volatile
        private var INSTANCE: PlacesDatabase? = null

        fun getInstance(context: Context): PlacesDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    PlacesDatabase::class.java,
                    "places.db"
                ).build().also { INSTANCE = it }
            }
    }
}
