package com.example.placesapp.ui.screens.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.placesapp.data.repository.PlacesRepository
import com.example.placesapp.domain.model.Place
import com.example.placesapp.ui.state.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * DetailsViewModel — Place Details ეკრანის ლოგიკა.
 * placeId მიიღება ნავიგაციის არგუმენტიდან (Bundle) და ბაზიდან იტვირთება კონკრეტული ადგილი.
 */
class DetailsViewModel(
    private val repository: PlacesRepository,
    private val placeId: Int
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<Place>>(UiState.Loading)
    val uiState: StateFlow<UiState<Place>> = _uiState.asStateFlow()

    init {
        load()
    }

    private fun load() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            val place = repository.getPlace(placeId)
            _uiState.value = if (place != null) {
                UiState.Success(place)
            } else {
                UiState.Error("Place not found")
            }
        }
    }

    class Factory(
        private val repository: PlacesRepository,
        private val placeId: Int
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T =
            DetailsViewModel(repository, placeId) as T
    }
}
