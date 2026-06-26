package com.diana.resepapp.ui.profile

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.diana.resepapp.databinding.FragmentEditProfileBinding
import com.diana.resepapp.ui.auth.AuthViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.util.Calendar

@AndroidEntryPoint
class EditProfileFragment : Fragment() {

    private var _binding: FragmentEditProfileBinding? = null
    private val binding get() = _binding!!

    // activityViewModels() → berbagi instance yang sama dengan ProfileFragment
    private val authViewModel: AuthViewModel by activityViewModels()
    private val profileViewModel: ProfileViewModel by activityViewModels()

    private var formAlreadyPopulated = false

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEditProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Setup dropdown jenis kelamin
        val genderOptions = arrayOf("Laki-laki", "Perempuan")
        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            genderOptions
        )
        binding.actvGender.setAdapter(adapter)

        // Load data user (pakai instance bersama, sudah ada datanya dari ProfileFragment)
        viewLifecycleOwner.lifecycleScope.launch {
            val userId = authViewModel.userId.first()
            if (userId > 0) {
                profileViewModel.loadUser(userId)
            }
        }

        // Isi form — hanya sekali agar tidak override input user
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                profileViewModel.userState.collect { user ->
                    if (user != null && !formAlreadyPopulated) {
                        formAlreadyPopulated = true
                        binding.etName.setText(user.name)
                        binding.actvGender.setText(user.jenisKelamin, false)
                        binding.etBirthdate.setText(user.tanggalLahir)
                        binding.etPhone.setText(user.nomorTelepon)
                        binding.etCity.setText(user.kotaAsal)
                        binding.etBio.setText(user.bio)
                    }
                }
            }
        }

        // Date picker untuk tanggal lahir
        binding.etBirthdate.setOnClickListener {
            val cal = Calendar.getInstance()
            val existingDate = binding.etBirthdate.text.toString().trim()
            var initYear = cal.get(Calendar.YEAR) - 20
            var initMonth = cal.get(Calendar.MONTH)
            var initDay = cal.get(Calendar.DAY_OF_MONTH)
            if (existingDate.length == 10) {
                try {
                    val parts = existingDate.split("/")
                    initDay = parts[0].toInt()
                    initMonth = parts[1].toInt() - 1
                    initYear = parts[2].toInt()
                } catch (_: Exception) {}
            }
            DatePickerDialog(
                requireContext(),
                { _, year, month, day ->
                    binding.etBirthdate.setText(
                        String.format("%02d/%02d/%04d", day, month + 1, year)
                    )
                },
                initYear, initMonth, initDay
            ).apply {
                datePicker.maxDate = System.currentTimeMillis()
                show()
            }
        }

        // Simpan perubahan
        binding.btnSave.setOnClickListener {
            val nama = binding.etName.text.toString().trim()
            if (nama.isEmpty()) {
                binding.tilName.error = "Nama tidak boleh kosong"
                return@setOnClickListener
            }
            binding.tilName.error = null

            viewLifecycleOwner.lifecycleScope.launch {
                val userId = authViewModel.userId.first()
                // Update ke DB — ProfileFragment akan otomatis refresh via Flow reaktif
                profileViewModel.updateProfile(
                    userId = userId,
                    name = nama,
                    jenisKelamin = binding.actvGender.text.toString().trim(),
                    tanggalLahir = binding.etBirthdate.text.toString().trim(),
                    nomorTelepon = binding.etPhone.text.toString().trim(),
                    kotaAsal = binding.etCity.text.toString().trim(),
                    bio = binding.etBio.text.toString().trim()
                )
                Toast.makeText(requireContext(), "✅ Profil berhasil diperbarui!", Toast.LENGTH_SHORT).show()
                findNavController().navigateUp()
            }
        }

        // Batal
        binding.btnCancel.setOnClickListener {
            findNavController().navigateUp()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
