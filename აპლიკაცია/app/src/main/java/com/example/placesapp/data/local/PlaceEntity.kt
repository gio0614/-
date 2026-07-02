package com.example.placesapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room Entity — ცხრილის ერთი მწკრივი (ლოკალური ქეში).
 * ესაა offline-first-ის საფუძველი: ქსელიდან წამოღებული მონაცემი აქ ინახება
 * და ინტერნეტის გარეშეც იკითხება.
 */
@Entity(tableName = "places")
data class PlaceEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val location: String,
    val imageUrl: String,
    val rating: Double,
    val reviews: Int,
    val description: String,
    val category: String,
    val travelTime: String,
    val price: String
)
