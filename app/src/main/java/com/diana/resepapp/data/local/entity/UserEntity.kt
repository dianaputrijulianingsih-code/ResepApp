package com.diana.resepapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val email: String,
    val password: String,
    val jenisKelamin: String = "",       // "Laki-laki" atau "Perempuan"
    val nomorTelepon: String = "",
    val tanggalLahir: String = "",       // format: DD/MM/YYYY
    val bio: String = "",
    val kotaAsal: String = "",
    val fotoProfil: String = ""          // path lokal ke foto profil (URI string)
)
