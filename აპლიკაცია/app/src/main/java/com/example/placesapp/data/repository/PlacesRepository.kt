package com.example.placesapp.data.repository

import com.example.placesapp.data.local.PlaceDao
import com.example.placesapp.data.remote.ApiService
import com.example.placesapp.domain.model.Place
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Repository — მონაცემების ერთადერთი წყარო (single source of truth).
 *
 * offline-first ლოგიკა:
 *  1. observePlaces() ყოველთვის Room-იდან კითხულობს (Flow), ე.ი. UI ლოკალურ ბაზას უსმენს.
 *  2. refresh() ცდილობს ქსელიდან წამოღებას და ბაზაში ჩაწერას.
 *  3. თუ ქსელი ვერ მოიპოვა და ბაზა ცარიელია — ჩაწერს SeedData-ს,
 *     რომ აპი ინტერნეტის გარეშეც იმუშაოს.
 */
class PlacesRepository(
    private val dao: PlaceDao,
    private val api: ApiService
) {

    fun observePlaces(): Flow<List<Place>> =
        dao.getPlaces().map { list -> list.map { it.toDomain() } }

    suspend fun getPlace(id: Int): Place? =
        dao.getPlaceById(id)?.toDomain()

    /**
     * განაახლებს ლოკალურ ქეშს ქსელიდან.
     * აბრუნებს true — თუ წარმატებით წამოვიდა ქსელიდან,
     * false — თუ fallback (seed/cache) გამოვიყენეთ.
     */
    suspend fun refresh(): Boolean {
        return try {
            val remote = api.getPlaces().map { it.toEntity() }
            if (remote.isNotEmpty()) {
                dao.insertAll(remote)
                true
            } else {
                ensureSeeded()
                false
            }
        } catch (e: Exception) {
            // ქსელი მიუწვდომელია — ვრჩებით offline რეჟიმში
            ensureSeeded()
            false
        }
    }

    /** თუ ბაზა ცარიელია, ჩაწერს საწყის მონაცემს. */
    private suspend fun ensureSeeded() {
        val current = dao.getPlaceById(SeedData.places.first().id)
        if (current == null) {
            dao.insertAll(SeedData.places)
        }
    }
}
