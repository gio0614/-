package com.example.placesapp.domain.model

/**
 * მთავარი დომენური მოდელი — ერთი ადგილი (Place).
 * ეს არის აპლიკაციის "სუფთა" მოდელი, დამოუკიდებელი Room-ისა და Retrofit-ისგან.
 */
data class Place(
    val id: Int,
    val name: String,
    val location: String,
    val imageUrl: String,
    val rating: Double,
    val reviews: Int,
    val description: String,
    val category: PlaceCategory,
    val travelTime: String,
    val price: String
)
