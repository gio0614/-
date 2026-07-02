package com.example.placesapp.data.remote

import retrofit2.http.GET

/**
 * Retrofit ApiService — Mock API-ს endpoint-ების აღწერა.
 * suspend fun — coroutine-ში ეშვება, ე.ი. UI thread-ს არ ბლოკავს.
 */
interface ApiService {

    @GET("places")
    suspend fun getPlaces(): List<PlaceDto>
}
