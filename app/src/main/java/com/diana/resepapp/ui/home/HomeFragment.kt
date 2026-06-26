package com.diana.resepapp.ui.home

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.widget.SearchView
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.diana.resepapp.R
import com.diana.resepapp.databinding.FragmentHomeBinding
import com.diana.resepapp.utils.Result
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val mealViewModel: MealViewModel by activityViewModels()
    private lateinit var adapter: MealAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        setupSearch()
        observeMeals()

        binding.swipeRefresh.setOnRefreshListener {
            mealViewModel.loadMeals(mealViewModel.searchQuery.value)
        }
    }

    private fun setupRecyclerView() {
        adapter = MealAdapter { meal ->
            findNavController().navigate(
                R.id.action_homeFragment_to_detailFragment,
                bundleOf("mealId" to meal.idMeal)
            )
        }
        binding.rvMeals.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.rvMeals.adapter = adapter
    }

    private fun setupSearch() {
        // Paksa warna teks di SearchView menjadi hitam agar terlihat di background putih
        val searchEditText = binding.searchView.findViewById<EditText>(
            androidx.appcompat.R.id.search_src_text
        )
        searchEditText?.apply {
            setTextColor(Color.parseColor("#1A1A1A"))
            setHintTextColor(Color.parseColor("#9E9E9E"))
        }

        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                mealViewModel.searchMeals(query ?: "")
                return true
            }
            override fun onQueryTextChange(newText: String?): Boolean {
                if (newText.isNullOrEmpty()) mealViewModel.loadMeals()
                return true
            }
        })
    }

    private fun observeMeals() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                mealViewModel.mealsState.collect { state ->
                    when (state) {
                        is Result.Loading -> {
                            binding.progressBar.visibility = View.VISIBLE
                            binding.rvMeals.visibility = View.GONE
                            binding.tvEmpty.visibility = View.GONE
                        }
                        is Result.Success -> {
                            binding.swipeRefresh.isRefreshing = false
                            binding.progressBar.visibility = View.GONE
                            if (state.data.isEmpty()) {
                                binding.tvEmpty.visibility = View.VISIBLE
                                binding.rvMeals.visibility = View.GONE
                            } else {
                                binding.tvEmpty.visibility = View.GONE
                                binding.rvMeals.visibility = View.VISIBLE
                                adapter.submitList(state.data)
                            }
                        }
                        is Result.Error -> {
                            binding.swipeRefresh.isRefreshing = false
                            binding.progressBar.visibility = View.GONE
                            binding.tvEmpty.visibility = View.VISIBLE
                            Toast.makeText(requireContext(), state.message, Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
