# 🍽️ Aplikasi Katalog Resep Makanan

Aplikasi Android katalog resep makanan berbasis data dari **TheMealDB API**. Pengguna dapat mendaftar, login, menjelajahi daftar resep, melihat detail resep lengkap, dan menyimpan resep favorit mereka.

---

## 📋 Fitur Aplikasi

- **Splash Screen** — Mengecek status login dari DataStore, mengarahkan ke Home atau Login
- **Register** — Pendaftaran akun baru, data disimpan lokal di Room Database
- **Login** — Validasi kredensial dengan data di Room Database
- **Home Screen** — Menampilkan daftar resep dari TheMealDB API (hanya bisa diakses setelah login)
- **Detail Screen** — Menampilkan detail lengkap resep beserta tombol Bookmark/Favorit
- **Favorit Screen** — Daftar resep yang telah di-bookmark, difilter berdasarkan akun yang login
- **Profile Screen** — Menampilkan data profil pengguna yang sedang login

---

## 🛠️ Teknologi yang Digunakan

| Teknologi | Kegunaan |
|---|---|
| **Kotlin** | Bahasa pemrograman utama |
| **MVVM Architecture** | Pola arsitektur aplikasi |
| **Room Database** | Penyimpanan lokal (User & Bookmark) |
| **Jetpack DataStore** | Menyimpan status sesi login (`isLoggedIn`, `userId`) |
| **Retrofit + Gson** | Koneksi ke TheMealDB API |
| **Kotlin Coroutines** | Operasi asynchronous |
| **StateFlow** | Manajemen state UI di ViewModel |
| **Hilt** | Dependency Injection |
| **Glide** | Load gambar dari URL |
| **Navigation Component** | Single-Activity navigation antar Fragment |
| **ViewBinding** | Akses view secara type-safe |

---

## 🌐 API yang Digunakan

**TheMealDB API** — https://www.themealdb.com/api.php

| Endpoint | Kegunaan |
|---|---|
| `/api/json/v1/1/search.php?s=` | Mengambil daftar resep / pencarian |
| `/api/json/v1/1/lookup.php?i={id}` | Mengambil detail resep berdasarkan ID |
| `/api/json/v1/1/filter.php?c={category}` | Filter resep berdasarkan kategori |

> Tidak memerlukan API Key — TheMealDB adalah **free & public API**.

---

## 🗄️ Struktur Database Room

### Tabel `User`
| Kolom | Tipe |
|---|---|
| id | Int (Primary Key, Auto Increment) |
| name | String |
| email | String |
| password | String |

### Tabel `Bookmark`
| Kolom | Tipe |
|---|---|
| id | Int (Primary Key, Auto Increment) |
| userId | Int (Foreign Key → User.id) |
| mealId | String |
| mealName | String |
| mealThumb | String |
| category | String |
| area | String |

> `mealId + userId` bersifat **UNIQUE** — satu pengguna tidak bisa menyimpan resep yang sama dua kali.

---

## 💾 DataStore (Sesi Login)

| Key | Tipe | Kegunaan |
|---|---|---|
| `isLoggedIn` | Boolean | Menentukan arah navigasi saat splash |
| `userId` | Int | ID pengguna aktif untuk filter bookmark |

---

## 🏗️ Arsitektur (MVVM)

```
app/
├── data/
│   ├── local/
│   │   ├── dao/                  # UserDao, BookmarkDao
│   │   ├── entity/               # UserEntity, BookmarkEntity
│   │   ├── AppDatabase.kt
│   │   └── UserSessionDataStore.kt
│   ├── remote/
│   │   ├── api/                  # MealDbApi (Retrofit)
│   │   └── model/                # MealModels, MealItem, Meal
│   └── repository/               # AuthRepository, MealRepository
├── di/
│   └── AppModule.kt              # Hilt Dependency Injection
├── ui/
│   ├── auth/                     # AuthViewModel, LoginFragment, RegisterFragment
│   ├── splash/                   # SplashFragment
│   ├── home/                     # HomeFragment, MealViewModel, MealAdapter
│   ├── detail/                   # DetailFragment
│   ├── favorite/                 # FavoriteFragment, FavoriteViewModel, BookmarkAdapter
│   └── profile/                  # ProfileFragment, ProfileViewModel
├── utils/
│   ├── Result.kt                 # Sealed class: Success / Error / Loading
│   └── Extensions.kt             # Helper functions
└── MainActivity.kt
```

---

## 🔐 Alur Navigasi

```
Buka App
    ↓
SplashFragment → cek DataStore (isLoggedIn)
    ├── true  → HomeFragment
    └── false → LoginFragment
                    ↓
              [Belum punya akun?] → RegisterFragment
                    ↓ (simpan ke Room)
              LoginFragment → validasi dengan Room
                    ↓ (berhasil) simpan sesi ke DataStore
              HomeFragment ←→ DetailFragment
                    ↓
         ┌──────────┼──────────┐
      [Home]   [Favorit]   [Profil]
                                ↓
                           [Logout] → LoginFragment
```

---

## ✅ Validasi Form

### Register
- Nama tidak boleh kosong
- Email tidak boleh kosong & harus format valid
- Password tidak boleh kosong & minimal 6 karakter
- Email yang sudah terdaftar ditolak dengan pesan error

### Login
- Email dan password tidak boleh kosong
- Kombinasi email + password yang tidak cocok menampilkan pesan error

---

## 🚀 Cara Menjalankan Proyek

### Prerequisites
- Android Studio Hedgehog (2023.1.1) atau lebih baru
- JDK 17
- Android SDK 34
- Koneksi internet (untuk TheMealDB API)

### Langkah-langkah

1. Extract file `ResepApp.zip`
2. Buka **Android Studio** → **Open** → pilih folder `ResepApp`
3. Tunggu proses **Gradle Sync** selesai
4. Klik **▶ Run** atau tekan `Shift + F10`

---

## 📅 Progress Pengerjaan

| Minggu | Target | Status |
|---|---|---|
| **Minggu 1** | Penentuan ide & API, Penyusunan flow & arsitektur | ✅ Selesai |
| **Minggu 2** | Setup project, desain UI, implementasi Room & DataStore, halaman Login & Register | ✅ Selesai |
| **Minggu 3** | Implementasi API (Home & Detail), fitur Bookmark, halaman Favorit & Profile, testing | ✅ Selesai |

---

## 👩‍💻 Developer

**Nama:** Diana  
**Project:** Capstone — Aplikasi Katalog Resep Makanan  
**API:** [TheMealDB](https://www.themealdb.com)
