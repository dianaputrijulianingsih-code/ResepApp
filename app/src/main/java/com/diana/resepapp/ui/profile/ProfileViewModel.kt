package com.diana.resepapp.ui.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.diana.resepapp.data.local.entity.UserEntity
import com.diana.resepapp.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _userState = MutableStateFlow<UserEntity?>(null)
    val userState: StateFlow<UserEntity?> = _userState.asStateFlow()

    private var currentUserId: Int = -1

    /**
     * Gunakan Flow reaktif agar UI otomatis refresh ketika data user
     * diperbarui (misalnya setelah kembali dari EditProfileFragment).
     */
    fun loadUser(userId: Int) {
        if (userId <= 0) return
        currentUserId = userId
        viewModelScope.launch {
            authRepository.observeUserById(userId).collect { user ->
                _userState.value = user
            }
        }
    }

    fun updateProfile(
        userId: Int,
        name: String,
        jenisKelamin: String,
        tanggalLahir: String,
        nomorTelepon: String,
        kotaAsal: String,
        bio: String,
        fotoProfil: String = ""
    ) {
        viewModelScope.launch {
            val currentUser = authRepository.getUserById(userId) ?: return@launch
            val updatedUser = currentUser.copy(
                name = name,
                jenisKelamin = jenisKelamin,
                tanggalLahir = tanggalLahir,
                nomorTelepon = nomorTelepon,
                kotaAsal = kotaAsal,
                bio = bio,
                fotoProfil = if (fotoProfil.isNotEmpty()) fotoProfil else currentUser.fotoProfil
            )
            authRepository.updateUser(updatedUser)
            // _userState akan otomatis terupdate karena pakai Flow dari Room
        }
    }
}
