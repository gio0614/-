package com.example.placesapp.data.repository

import com.example.placesapp.data.local.PlaceEntity
import com.example.placesapp.data.remote.PlaceDto
import com.example.placesapp.domain.model.Place
import com.example.placesapp.domain.model.PlaceCategory

/**
 * Mappers — გარდაქმნის ერთ მოდელს მეორედ.
 * DTO (ქსელი) → Entity (ბაზა) → Place (UI).
 * ეს არჩევს ფენებს ერთმანეთისგან.
 */

fun PlaceDto.toEntity(): PlaceEntity = PlaceEntity(
    id = id,
    name = name,
    location = location,
    imageUrl = imageUrl,
    rating = rating,
    reviews = reviews,
    description = description,
    category = category,
    travelTime = travelTime,
    price = price
)

fun PlaceEntity.toDomain(): Place = Place(
    id = id,
    name = name,
    location = location,
    imageUrl = imageUrl,
    rating = rating,
    reviews = reviews,
    description = description,
    category = PlaceCategory.fromLabel(category),
    travelTime = travelTime,
    price = price
)
