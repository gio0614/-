package com.example.placesapp.domain.model

/**
 * Enum class — ადგილების კატეგორიები.
 * გამოიყენება Home ეკრანზე ფილტრის ჩიპებისთვის (All / Restaurants / Parks / Entertainment).
 */
enum class PlaceCategory(val label: String) {
    ALL("All"),
    RESTAURANTS("Restaurants"),
    PARKS("Parks"),
    ENTERTAINMENT("Entertainment");

    companion object {
        fun fromLabel(label: String): PlaceCategory =
            entries.firstOrNull { it.label.equals(label, ignoreCase = true) } ?: ALL
    }
}
