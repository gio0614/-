package com.example.placesapp.data.repository

import com.example.placesapp.data.local.PlaceEntity

/**
 * SeedData — საწყისი მონაცემი offline-first-ისთვის.
 * თუ ბაზა ცარიელია და ქსელი მიუწვდომელია, ეს მონაცემი ჩაიწერება,
 * რომ აპლიკაცია ინტერნეტის გარეშეც ამუშავდეს პირველივე გაშვებაზე.
 */
object SeedData {
    val places = listOf(
        PlaceEntity(
            id = 1,
            name = "Milano Park",
            location = "Sant Paulo, Milan, Italy",
            imageUrl = "https://images.unsplash.com/photo-1502082553048-f009c37129b9",
            rating = 4.0,
            reviews = 36,
            description = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. " +
                "Vitae sapien viverra laoreet fusce cras nibh.",
            category = "Parks",
            travelTime = "30 min by car",
            price = "\$40.0/night"
        ),
        PlaceEntity(
            id = 2,
            name = "Milano Mountains",
            location = "Sant Paulo, Milan, Italy",
            imageUrl = "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b",
            rating = 4.0,
            reviews = 36,
            description = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. " +
                "Vitae sapien viverra laoreet fusce cras nibh.",
            category = "Parks",
            travelTime = "30 min by car",
            price = "\$40.0/night"
        ),
        PlaceEntity(
            id = 3,
            name = "Milano Cafe",
            location = "Sant Paulo, Milan, Italy",
            imageUrl = "https://images.unsplash.com/photo-1554118811-1e0d58224f24",
            rating = 4.0,
            reviews = 36,
            description = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. " +
                "Vitae sapien viverra laoreet fusce cras nibh.",
            category = "Restaurants",
            travelTime = "15 min by car",
            price = "\$40.0/night"
        ),
        PlaceEntity(
            id = 4,
            name = "City Theater",
            location = "Sant Paulo, Milan, Italy",
            imageUrl = "https://images.unsplash.com/photo-1503095396549-807759245b35",
            rating = 4.5,
            reviews = 52,
            description = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. " +
                "Vitae sapien viverra laoreet fusce cras nibh.",
            category = "Entertainment",
            travelTime = "20 min by car",
            price = "\$25.0/night"
        )
    )
}
