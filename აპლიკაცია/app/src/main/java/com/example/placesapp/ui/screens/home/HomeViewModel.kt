package com.example.placesapp.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.placesapp.data.repository.PlacesRepository
import com.example.placesapp.domain.model.Place
import com.example.placesapp.domain.model.PlaceCategory
import com.example.placesapp.ui.state.UiState
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * HomeViewModel — Home ეკრანის ლოგიკა.
 *
 * - _uiState (MutableStateFlow) — ეკრანის მდგომარეობა: Loading / Success / Error.
 * - _events (MutableSharedFlow) — ერთჯერადი ივენთები (მაგ. toast შეტყობინება offline-ზე).
 * - selectedCategory (MutableStateFlow) — არჩეული ფილტრი (Enum).
 */
class HomeViewModel(
    private val repository: PlacesRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<List<Place>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<Place>>> = _uiState.asStateFlow()

    private val _selectedCategory = MutableStateFlow(PlaceCategory.ALL)
    val selectedCategory: StateFlow<PlaceCategory> = _selectedCategory.asStateFlow()

    private val _events = MutableSharedFlow<String>()
    val events: SharedFlow<String> = _events.asSharedFlow()

    private var allPlaces: List<Place> = emptyList()

    init {
        observe()
        refresh()
    }

    private fun observe() {
        viewModelScope.launch {
            repository.observePlaces().collect { places ->
                allPlaces = places
                applyFilter()
            }
        }
    }

    fun refresh() {
        viewModelScope.launch {
            if (allPlaces.isEmpty()) _uiState.value = UiState.Loading
            try {
                val online = repository.refresh()
                if (!online) _events.emit("Offline mode — showing saved data")
            } catch (e: Exception) {
                if (allPlaces.isEmpty()) {
                    _uiState.value = UiState.Error("Failed to load places")
                }
            }
        }
    }

    fun selectCategory(category: PlaceCategory) {
        _selectedCategory.value = category
        applyFilter()
    }

    private fun applyFilter() {
        val filtered = if (_selectedCategory.value == PlaceCategory.ALL) {
            allPlaces
        } else {
            allPlaces.filter { it.category == _selectedCategory.value }
        }
        _uiState.value = UiState.Success(filtered)
    }

    /** Factory — ViewModel-ს რომ Repository გადავცეთ (DI ბიბლიოთეკის გარეშე). */
    class Factory(private val repository: PlacesRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T =
            HomeViewModel(repository) as T
    }
}
