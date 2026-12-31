package com.example.lockinkashyabi.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lockinkashyabi.repo.AuthRepo
import com.example.lockinkashyabi.repo.AuthRepoImpl
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ForgotPasswordUiState(
    val email: String = "",
    val emailError: String? = null,
    val loading: Boolean = false,
    val sent: Boolean = false,
    val cooldownSeconds: Int = 0,
    val errorMessage: String? = null
)

class ForgotPasswordViewModel(
    val authRepo: AuthRepo = AuthRepoImpl()
) : ViewModel() {

    private val _uiState = MutableStateFlow(ForgotPasswordUiState())
    val uiState: StateFlow<ForgotPasswordUiState> = _uiState.asStateFlow()

    fun onEmailChange(v: String) = _uiState.update { it.copy(email = v, emailError = null, errorMessage = null) }

    fun sendResetLink() {
        val email = _uiState.value.email.trim()
        if (email.isBlank() || !email.contains("@")) {
            _uiState.update { it.copy(emailError = "Enter a valid email address") }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(loading = true, errorMessage = null) }
            authRepo.sendPasswordReset(email)
            _uiState.update { it.copy(loading = false, sent = true, cooldownSeconds = 30) }
            startCooldown()
        }
    }

    private fun startCooldown() {
        viewModelScope.launch {
            while (_uiState.value.cooldownSeconds > 0) {
                delay(1000)
                _uiState.update { it.copy(cooldownSeconds = (it.cooldownSeconds - 1).coerceAtLeast(0)) }
            }
        }
    }
}
