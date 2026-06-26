package com.diana.resepapp.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.diana.resepapp.data.repository.AuthRepository
import com.diana.resepapp.utils.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    val isLoggedIn = authRepository.isLoggedIn
    val userId = authRepository.userId

    private val _loginState = MutableStateFlow<Result<Unit>?>(null)
    val loginState: StateFlow<Result<Unit>?> = _loginState.asStateFlow()

    private val _registerState = MutableStateFlow<Result<Unit>?>(null)
    val registerState: StateFlow<Result<Unit>?> = _registerState.asStateFlow()

    fun login(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            _loginState.value = Result.Error("Email dan password tidak boleh kosong")
            return
        }
        viewModelScope.launch {
            _loginState.value = Result.Loading
            _loginState.value = authRepository.login(email, password)
        }
    }

    fun register(name: String, email: String, password: String) {
        when {
            name.isBlank() -> {
                _registerState.value = Result.Error("Nama tidak boleh kosong")
                return
            }
            email.isBlank() -> {
                _registerState.value = Result.Error("Email tidak boleh kosong")
                return
            }
            !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                _registerState.value = Result.Error("Format email tidak valid")
                return
            }
            password.isBlank() -> {
                _registerState.value = Result.Error("Password tidak boleh kosong")
                return
            }
            password.length < 6 -> {
                _registerState.value = Result.Error("Password minimal 6 karakter")
                return
            }
        }
        viewModelScope.launch {
            _registerState.value = Result.Loading
            _registerState.value = authRepository.register(name, email, password)
        }
    }

    fun logout() {
        viewModelScope.launch {
            authRepository.logout()
        }
    }

    fun resetLoginState() {
        _loginState.value = null
    }

    fun resetRegisterState() {
        _registerState.value = null
    }
}
