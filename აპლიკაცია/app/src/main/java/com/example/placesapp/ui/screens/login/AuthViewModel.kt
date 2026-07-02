package com.example.placesapp.ui.screens.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * AuthViewModel — Login და Sign up ეკრანების საერთო ლოგიკა.
 *
 * isLoading (MutableStateFlow) — ღილაკის loading მდგომარეობა.
 * successEvent (MutableSharedFlow) — წარმატებული ავტორიზაცია → ნავიგაცია Home-ზე.
 * error (MutableStateFlow) — ვალიდაციის შეცდომა.
 */
class AuthViewModel : ViewModel() {

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    private val _successEvent = MutableSharedFlow<Unit>()
    val successEvent: SharedFlow<Unit> = _successEvent.asSharedFlow()

    fun login(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            _error.value = "Please fill in all fields"
            return
        }
        submit()
    }

    fun signup(name: String, email: String, password: String, confirm: String) {
        when {
            name.isBlank() || email.isBlank() || password.isBlank() -> {
                _error.value = "Please fill in all fields"
                return
            }
            password != confirm -> {
                _error.value = "Passwords do not match"
                return
            }
        }
        submit()
    }

    private fun submit() {
        viewModelScope.launch {
            _error.value = null
            _isLoading.value = true
            delay(800) // ავტორიზაციის სიმულაცია
            _isLoading.value = false
            _successEvent.emit(Unit)
        }
    }

    fun clearError() { _error.value = null }
}
