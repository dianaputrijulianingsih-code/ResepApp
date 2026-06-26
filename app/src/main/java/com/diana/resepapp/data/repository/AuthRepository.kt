package com.diana.resepapp.data.repository

import com.diana.resepapp.data.local.UserSessionDataStore
import com.diana.resepapp.data.local.dao.UserDao
import com.diana.resepapp.data.local.entity.UserEntity
import com.diana.resepapp.utils.Result
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepository @Inject constructor(
    private val userDao: UserDao,
    private val dataStore: UserSessionDataStore
) {
    val isLoggedIn: Flow<Boolean> = dataStore.isLoggedIn
    val userId: Flow<Int> = dataStore.userId

    suspend fun register(name: String, email: String, password: String): Result<Unit> {
        return try {
            val existingUser = userDao.getUserByEmail(email)
            if (existingUser != null) {
                Result.Error("Email sudah terdaftar")
            } else {
                val rowId = userDao.insertUser(UserEntity(name = name, email = email, password = password))
                if (rowId > 0) Result.Success(Unit)
                else Result.Error("Registrasi gagal, coba lagi")
            }
        } catch (e: Exception) {
            Result.Error(e.message ?: "Terjadi kesalahan")
        }
    }

    suspend fun login(email: String, password: String): Result<Unit> {
        return try {
            val user = userDao.loginUser(email, password)
            if (user != null) {
                dataStore.saveLoginSession(user.id)
                Result.Success(Unit)
            } else {
                Result.Error("Email atau password salah")
            }
        } catch (e: Exception) {
            Result.Error(e.message ?: "Terjadi kesalahan")
        }
    }

    suspend fun logout() {
        dataStore.clearSession()
    }

    suspend fun getUserById(userId: Int): UserEntity? {
        return userDao.getUserById(userId)
    }

    /** Reaktif: Flow yang emit ulang saat data user berubah */
    fun observeUserById(userId: Int): Flow<UserEntity?> {
        return userDao.observeUserById(userId)
    }

    suspend fun updateUser(user: UserEntity) {
        userDao.updateUser(user)
    }
}
