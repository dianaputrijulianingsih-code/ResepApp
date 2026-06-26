package com.diana.resepapp.data.remote.api

import com.diana.resepapp.data.remote.model.MealDetailResponse
import com.diana.resepapp.data.remote.model.MealListResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface MealDbApi {

    @GET("api/json/v1/1/search.php")
    suspend fun searchMeals(
        @Query("s") query: String = ""
    ): MealListResponse

    @GET("api/json/v1/1/lookup.php")
    suspend fun getMealDetail(
        @Query("i") mealId: String
    ): MealDetailResponse

    @GET("api/json/v1/1/filter.php")
    suspend fun getMealsByCategory(
        @Query("c") category: String
    ): MealListResponse

    @GET("api/json/v1/1/categories.php")
    suspend fun getCategories(): MealDetailResponse

    @GET("api/json/v1/1/filter.php")
    suspend fun getMealsByArea(
        @Query("a") area: String
    ): MealListResponse

    @GET("api/json/v1/1/random.php")
    suspend fun getRandomMeal(): MealDetailResponse
}
