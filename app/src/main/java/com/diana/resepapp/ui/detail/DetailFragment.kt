package com.diana.resepapp.ui.detail

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.bumptech.glide.Glide
import com.diana.resepapp.data.remote.model.Meal
import com.diana.resepapp.databinding.FragmentDetailBinding
import com.diana.resepapp.ui.home.MealViewModel
import com.diana.resepapp.utils.Result
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

@AndroidEntryPoint
class DetailFragment : Fragment() {

    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!
    private val mealViewModel: MealViewModel by activityViewModels()

    private var currentMeal: Meal? = null
    private var currentUserId: Int = -1
    private var isBookmarked: Boolean = false

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val mealId = arguments?.getString("mealId") ?: return
        mealViewModel.getMealDetail(mealId)

        viewLifecycleOwner.lifecycleScope.launch {
            currentUserId = mealViewModel.userId.first()

            // Observe bookmark status
            mealViewModel.observeBookmarkStatus(mealId, currentUserId).collect { bookmarked ->
                isBookmarked = bookmarked
                if (bookmarked) {
                    binding.fabBookmark.text = "Tersimpan di Favorit"
                    binding.fabBookmark.setIconResource(android.R.drawable.btn_star_big_on)
                } else {
                    binding.fabBookmark.text = "Simpan ke Favorit"
                    binding.fabBookmark.setIconResource(android.R.drawable.btn_star_big_off)
                }
            }
        }

        binding.fabBookmark.setOnClickListener {
            currentMeal?.let { meal ->
                mealViewModel.toggleBookmark(meal, currentUserId, isBookmarked)
                val msg = if (!isBookmarked) "✅ Ditambahkan ke Favorit" else "🗑️ Dihapus dari Favorit"
                Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
            }
        }

        observeDetail()
    }

    private fun observeDetail() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                mealViewModel.detailState.collect { state ->
                    when (state) {
                        is Result.Loading -> {
                            binding.progressBar.visibility = View.VISIBLE
                            binding.scrollView.visibility = View.GONE
                        }
                        is Result.Success -> {
                            binding.progressBar.visibility = View.GONE
                            binding.scrollView.visibility = View.VISIBLE
                            currentMeal = state.data
                            bindMeal(state.data)
                        }
                        is Result.Error -> {
                            binding.progressBar.visibility = View.GONE
                            Toast.makeText(requireContext(), state.message, Toast.LENGTH_SHORT).show()
                        }
                        null -> {}
                    }
                }
            }
        }
    }

    private fun bindMeal(meal: Meal) {
        binding.tvMealName.text = meal.strMeal
        binding.tvCategory.text = "Kategori: ${meal.strCategory ?: "-"}"
        binding.tvArea.text = "Asal: ${meal.strArea ?: "-"}"
        binding.tvTags.text = if (!meal.strTags.isNullOrBlank()) "Tag: ${meal.strTags}" else ""

        // Instruksi dari API (Bahasa Inggris) — tampilkan apa adanya
        // Judul "Cara Membuat" dan "Bahan-bahan" sudah dalam Bahasa Indonesia di layout XML
        val instruksi = meal.strInstructions ?: "-"
        binding.tvInstructions.text = instruksi

        Glide.with(this)
            .load(meal.strMealThumb)
            .centerCrop()
            .into(binding.ivMealThumb)

        // Daftar bahan-bahan
        val ingredients = meal.getIngredientList()
        val ingredientText = ingredients.joinToString("\n") { (ing, measure) ->
            "• $measure $ing".trim()
        }
        binding.tvIngredients.text = if (ingredientText.isNotBlank()) ingredientText else "-"

        // Tombol YouTube
        if (!meal.strYoutube.isNullOrBlank()) {
            binding.btnYoutube.visibility = View.VISIBLE
            binding.btnYoutube.setOnClickListener {
                startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(meal.strYoutube)))
            }
        } else {
            binding.btnYoutube.visibility = View.GONE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
