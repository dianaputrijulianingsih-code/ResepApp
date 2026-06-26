package com.diana.resepapp.ui.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.diana.resepapp.R
import com.diana.resepapp.databinding.FragmentProfileBinding
import com.diana.resepapp.ui.auth.AuthViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    // activityViewModels() → berbagi instance yang sama dengan EditProfileFragment
    private val authViewModel: AuthViewModel by activityViewModels()
    private val profileViewModel: ProfileViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Observe dan tampilkan data user
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                profileViewModel.userState.collect { user ->
                    user?.let {
                        // Header
                        binding.tvInitial.text =
                            it.name.firstOrNull()?.uppercaseChar()?.toString() ?: "?"
                        binding.tvNameHeader.text = it.name
                        binding.tvEmailHeader.text = it.email

                        // Kartu informasi pribadi
                        binding.tvName.text = it.name
                        binding.tvEmail.text = it.email
                        binding.tvGender.text = it.jenisKelamin.ifEmpty { "—" }
                        binding.tvBirthdate.text = it.tanggalLahir.ifEmpty { "—" }
                        binding.tvPhone.text =
                            if (it.nomorTelepon.isNotEmpty()) "+62 ${it.nomorTelepon}" else "—"
                        binding.tvCity.text = it.kotaAsal.ifEmpty { "—" }
                        binding.tvBio.text = it.bio.ifEmpty { "—" }

                        // Foto profil
                        if (it.fotoProfil.isNotEmpty()) {
                            try {
                                val uri = android.net.Uri.parse(it.fotoProfil)
                                binding.ivProfilePhoto.setImageURI(uri)
                                binding.ivProfilePhoto.visibility = View.VISIBLE
                                binding.tvInitial.visibility = View.GONE
                            } catch (e: Exception) {
                                binding.ivProfilePhoto.visibility = View.GONE
                                binding.tvInitial.visibility = View.VISIBLE
                            }
                        }
                    }
                }
            }
        }

        // Edit profil
        binding.btnEditProfile.setOnClickListener {
            findNavController().navigate(R.id.action_profileFragment_to_editProfileFragment)
        }

        // Edit foto
        binding.fabEditPhoto.setOnClickListener { }

        // Logout
        binding.btnLogout.setOnClickListener {
            authViewModel.logout()
            findNavController().navigate(R.id.action_profileFragment_to_loginFragment)
        }
    }

    override fun onResume() {
        super.onResume()
        // Reload data setiap kali kembali ke halaman ini (misal: setelah dari EditProfile)
        viewLifecycleOwner.lifecycleScope.launch {
            val userId = authViewModel.userId.first()
            profileViewModel.loadUser(userId)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
