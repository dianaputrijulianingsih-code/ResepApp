package com.diana.resepapp.data.repository

import com.diana.resepapp.data.local.dao.BookmarkDao
import com.diana.resepapp.data.local.entity.BookmarkEntity
import com.diana.resepapp.data.remote.api.MealDbApi
import com.diana.resepapp.data.remote.model.Meal
import com.diana.resepapp.data.remote.model.MealItem
import com.diana.resepapp.utils.Result
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MealRepository @Inject constructor(
    private val api: MealDbApi,
    private val bookmarkDao: BookmarkDao
) {
    suspend fun searchMeals(query: String = ""): Result<List<MealItem>> {
        return try {
            val response = api.searchMeals(query)
            val meals = response.meals?.map {
                MealItem(it.idMeal, it.strMeal, it.strMealThumb, it.strCategory, it.strArea)
            } ?: emptyList()
            Result.Success(meals)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Gagal memuat data")
        }
    }

    suspend fun getMealDetail(mealId: String): Result<Meal> {
        return try {
            val response = api.getMealDetail(mealId)
            val meal = response.meals?.firstOrNull()
            if (meal != null) Result.Success(meal)
            else Result.Error("Detail tidak ditemukan")
        } catch (e: Exception) {
            Result.Error(e.message ?: "Gagal memuat detail")
        }
    }

    fun getBookmarksByUser(userId: Int): Flow<List<BookmarkEntity>> =
        bookmarkDao.getBookmarksByUser(userId)

    fun isBookmarked(mealId: String, userId: Int): Flow<Boolean> =
        bookmarkDao.isBookmarked(mealId, userId)

    suspend fun addBookmark(bookmark: BookmarkEntity) {
        bookmarkDao.insertBookmark(bookmark)
    }

    suspend fun removeBookmark(mealId: String, userId: Int) {
        bookmarkDao.deleteBookmark(mealId, userId)
    }
}
