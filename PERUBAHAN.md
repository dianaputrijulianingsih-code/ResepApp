# 📋 Ringkasan Perubahan

## 1. Splash Screen — Diperbaiki & Dipercantik
- Ikon emoji 🍳 dalam lingkaran putih dengan latar oranye (kontras jelas)
- Nama aplikasi "ResepApp" dalam huruf besar, putih tebal
- Tagline "Temukan Resep Terbaik untuk Anda" berwarna putih krem
- Progress bar + teks "Memuat..." di bawah
- Versi aplikasi v1.0.0 di pojok bawah
- **Kontras: latar oranye → tulisan putih ✅**

## 2. Halaman Detail — Bahasa Indonesia Penuh
- Judul seksi menggunakan emoji ikon yang jelas: 🥕 Bahan-bahan / 📝 Cara Membuat
- Bahan-bahan ditampilkan dalam card berwarna krem (#FFF8F5) dengan teks gelap
- Cara Membuat ditampilkan dalam card abu-abu (#F5F5F5) dengan teks gelap
- **Kontras: latar putih/terang → tulisan hitam (#1A1A1A) ✅**
- Tombol "Simpan ke Favorit" diganti ke ExtendedFAB agar teks terlihat jelas
- Tombol YouTube tetap merah dengan teks putih ✅

## 3. Halaman Profil — Identitas Lengkap
Ditambah field identitas baru:
- 👤 Nama Lengkap
- 📧 Alamat Email
- ⚧ Jenis Kelamin (Laki-laki / Perempuan)
- 🎂 Tanggal Lahir
- 📱 Nomor Telepon (dengan prefix +62)
- 🏙️ Kota Asal
- 💬 Tentang Saya (Bio)
- 🖼️ Tempat Foto Profil (dengan fallback inisial)
- Tombol **✏️ Edit Profil**
- Tombol kamera FAB untuk ganti foto profil
- Tombol **🚪 Keluar dari Akun** (merah jelas)

## 4. Halaman Edit Profil — Baru
- Form lengkap untuk mengubah semua data profil
- Dropdown jenis kelamin
- Date picker untuk tanggal lahir
- Counter karakter untuk bio (max 150)
- Tombol **💾 Simpan Perubahan** dan **Batal**

## 5. Database (Room) — Diperbarui
- Tabel `users` ditambah 6 kolom baru: jenisKelamin, nomorTelepon, tanggalLahir, bio, kotaAsal, fotoProfil
- Migrasi database dari versi 1 → 2 (data lama tidak hilang)

## 6. Navigasi
- Ditambah rute baru: profileFragment → editProfileFragment
