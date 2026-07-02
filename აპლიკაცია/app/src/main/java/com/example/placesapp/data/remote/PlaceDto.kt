package com.example.placesapp.data.remote

import com.google.gson.annotations.SerializedName

/**
 * DTO — ქსელის პასუხის მოდელი (Mock API-დან JSON-ის შესაბამისი).
 * ცალკეა Entity-სგან, რომ ქსელისა და ბაზის ფენები ერთმანეთზე არ იყოს მიბმული.
 */
data class PlaceDto(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("location") val location: String,
    @SerializedName("imageUrl") val imageUrl: String,
    @SerializedName("rating") val rating: Double,
    @SerializedName("reviews") val reviews: Int,
    @SerializedName("description") val description: String,
    @SerializedName("category") val category: String,
    @SerializedName("travelTime") val travelTime: String,
    @SerializedName("price") val price: String
)
