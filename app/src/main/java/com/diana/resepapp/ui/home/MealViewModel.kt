package com.diana.resepapp.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.diana.resepapp.data.local.UserSessionDataStore
import com.diana.resepapp.data.local.entity.BookmarkEntity
import com.diana.resepapp.data.remote.model.Meal
import com.diana.resepapp.data.remote.model.MealItem
import com.diana.resepapp.data.repository.MealRepository
import com.diana.resepapp.utils.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MealViewModel @Inject constructor(
    private val mealRepository: MealRepository,
    private val dataStore: UserSessionDataStore
) : ViewModel() {

    val userId: Flow<Int> = dataStore.userId

    private val _mealsState = MutableStateFlow<Result<List<MealItem>>>(Result.Loading)
    val mealsState: StateFlow<Result<List<MealItem>>> = _mealsState.asStateFlow()

    private val _detailState = MutableStateFlow<Result<Meal>?>(null)
    val detailState: StateFlow<Result<Meal>?> = _detailState.asStateFlow()

    private val _bookmarkState = MutableStateFlow<Boolean>(false)
    val bookmarkState: StateFlow<Boolean> = _bookmarkState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    init {
        loadMeals()
    }

    fun loadMeals(query: String = "") {
        viewModelScope.launch {
            _mealsState.value = Result.Loading
            _mealsState.value = mealRepository.searchMeals(query)
        }
    }

    fun searchMeals(query: String) {
        _searchQuery.value = query
        loadMeals(query)
    }

    fun getMealDetail(mealId: String) {
        viewModelScope.launch {
            _detailState.value = Result.Loading
            _detailState.value = mealRepository.getMealDetail(mealId)
        }
    }

    fun observeBookmarkStatus(mealId: String, userId: Int): Flow<Boolean> {
        return mealRepository.isBookmarked(mealId, userId)
    }

    fun getBookmarksByUser(userId: Int) = mealRepository.getBookmarksByUser(userId)

    fun toggleBookmark(meal: Meal, userId: Int, isCurrentlyBookmarked: Boolean) {
        viewModelScope.launch {
            if (isCurrentlyBookmarked) {
                mealRepository.removeBookmark(meal.idMeal, userId)
            } else {
                mealRepository.addBookmark(
                    BookmarkEntity(
                        userId = userId,
                        mealId = meal.idMeal,
                        mealName = meal.strMeal,
                        mealThumb = meal.strMealThumb ?: "",
                        category = meal.strCategory ?: "",
                        area = meal.strArea ?: ""
                    )
                )
            }
        }
    }

    fun removeBookmark(mealId: String, userId: Int) {
        viewModelScope.launch {
            mealRepository.removeBookmark(mealId, userId)
        }
    }
}
