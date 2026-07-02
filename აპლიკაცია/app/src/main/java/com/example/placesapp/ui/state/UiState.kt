package com.example.placesapp.ui.state

/**
 * UiState — უნივერსალური მდგომარეობის კონტეინერი.
 * ყველა ეკრანი ამ სამი მდგომარეობით მუშაობს: Loading / Success / Error.
 * sealed interface უზრუნველყოფს, რომ when(...) ამომწურავი იყოს.
 */
sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}
