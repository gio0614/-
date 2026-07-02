package com.example.placesapp.ui.navigation

/**
 * Routes — ნავიგაციის მარშრუტების ცენტრალიზებული აღწერა.
 * Details მარშრუტი იღებს placeId არგუმენტს (ეს არგუმენტები Bundle-ში ინახება).
 */
object Routes {
    const val LOGIN = "login"
    const val SIGNUP = "signup"
    const val HOME = "home"
    const val DETAILS = "details/{placeId}"

    fun details(placeId: Int) = "details/$placeId"
}
