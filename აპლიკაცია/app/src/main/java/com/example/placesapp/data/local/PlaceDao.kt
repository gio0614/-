package com.example.placesapp.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

/**
 * DAO — ბაზასთან მუშაობის ინტერფეისი.
 * getPlaces() აბრუნებს Flow-ს: ცხრილის ცვლილება ავტომატურად აისახება UI-ზე.
 */
@Dao
interface PlaceDao {

    @Query("SELECT * FROM places")
    fun getPlaces(): Flow<List<PlaceEntity>>

    @Query("SELECT * FROM places WHERE id = :id")
    suspend fun getPlaceById(id: Int): PlaceEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(places: List<PlaceEntity>)

    @Query("DELETE FROM places")
    suspend fun clearAll()
}
