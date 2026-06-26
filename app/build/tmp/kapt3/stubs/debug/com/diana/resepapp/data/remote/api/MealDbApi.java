package com.diana.resepapp.data.remote.api;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\bJ\u0018\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u000b\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\bJ\u0018\u0010\f\u001a\u00020\n2\b\b\u0001\u0010\r\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\u000e\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0004J\u0018\u0010\u000f\u001a\u00020\n2\b\b\u0003\u0010\u0010\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\b\u00a8\u0006\u0011"}, d2 = {"Lcom/diana/resepapp/data/remote/api/MealDbApi;", "", "getCategories", "Lcom/diana/resepapp/data/remote/model/MealDetailResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMealDetail", "mealId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMealsByArea", "Lcom/diana/resepapp/data/remote/model/MealListResponse;", "area", "getMealsByCategory", "category", "getRandomMeal", "searchMeals", "query", "app_debug"})
public abstract interface MealDbApi {
    
    @retrofit2.http.GET(value = "api/json/v1/1/search.php")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object searchMeals(@retrofit2.http.Query(value = "s")
    @org.jetbrains.annotations.NotNull()
    java.lang.String query, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.diana.resepapp.data.remote.model.MealListResponse> $completion);
    
    @retrofit2.http.GET(value = "api/json/v1/1/lookup.php")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getMealDetail(@retrofit2.http.Query(value = "i")
    @org.jetbrains.annotations.NotNull()
    java.lang.String mealId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.diana.resepapp.data.remote.model.MealDetailResponse> $completion);
    
    @retrofit2.http.GET(value = "api/json/v1/1/filter.php")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getMealsByCategory(@retrofit2.http.Query(value = "c")
    @org.jetbrains.annotations.NotNull()
    java.lang.String category, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.diana.resepapp.data.remote.model.MealListResponse> $completion);
    
    @retrofit2.http.GET(value = "api/json/v1/1/categories.php")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCategories(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.diana.resepapp.data.remote.model.MealDetailResponse> $completion);
    
    @retrofit2.http.GET(value = "api/json/v1/1/filter.php")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getMealsByArea(@retrofit2.http.Query(value = "a")
    @org.jetbrains.annotations.NotNull()
    java.lang.String area, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.diana.resepapp.data.remote.model.MealListResponse> $completion);
    
    @retrofit2.http.GET(value = "api/json/v1/1/random.php")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getRandomMeal(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.diana.resepapp.data.remote.model.MealDetailResponse> $completion);
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}