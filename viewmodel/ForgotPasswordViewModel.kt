package com.example.lockinkashyabi.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lockinkashyabi.repo.AuthRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ForgotPasswordUiState(
    val email: String = "",
    val loading: Boolean = false,
    val emailError: String? = null,
    val errorMessage: String? = null,
    val sent: Boolean = false,
    val cooldownSeconds: Int = 0
)

class ForgotPasswordViewModel(
    private val repo: AuthRepository = AuthRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(ForgotPasswordUiState())
    val uiState: StateFlow<ForgotPasswordUiState> = _uiState.asStateFlow()

    fun onEmailChange(value: String) {
        _uiState.update { it.copy(email = value, emailError = null, errorMessage = null) }
    }

    fun sendResetLink() {
        val current = _uiState.value
        if (current.loading || current.cooldownSeconds > 0) return

        val email = current.email.trim()
        val error = repo.validateEmail(email)
        if (error != null) {
            _uiState.update { it.copy(emailError = error) }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(loading = true, errorMessage = null) }
            repo.sendPasswordReset(email)
                .onSuccess {
                    _uiState.update { it.copy(loading = false, sent = true) }
                    startCooldown()
                }
                .onFailure { e ->
                    _uiState.update { it.copy(loading = false, errorMessage = e.message) }
                }
        }
    }

    private fun startCooldown(seconds: Int = 60) {
        viewModelScope.launch {
            for (left in seconds downTo 1) {
                _uiState.update { it.copy(cooldownSeconds = left) }
                delay(1000)
            }
            _uiState.update { it.copy(cooldownSeconds = 0) }
        }
    }
}
