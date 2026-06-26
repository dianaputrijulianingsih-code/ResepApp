package com.diana.resepapp.ui.home;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001a\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u000e0\u001d2\u0006\u0010\u001c\u001a\u00020\u001eJ\u000e\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0011J\u0010\u0010&\u001a\u00020$2\b\b\u0002\u0010\'\u001a\u00020\u0011J\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020\t0\u001d2\u0006\u0010%\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001eJ\u0016\u0010)\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001eJ\u000e\u0010*\u001a\u00020$2\u0006\u0010\'\u001a\u00020\u0011J\u001e\u0010+\u001a\u00020$2\u0006\u0010,\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020\tR\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u000b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001f\u0010\u0016\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R#\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u000b0\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 \u00a8\u0006."}, d2 = {"Lcom/diana/resepapp/ui/home/MealViewModel;", "Landroidx/lifecycle/ViewModel;", "mealRepository", "Lcom/diana/resepapp/data/repository/MealRepository;", "dataStore", "Lcom/diana/resepapp/data/local/UserSessionDataStore;", "(Lcom/diana/resepapp/data/repository/MealRepository;Lcom/diana/resepapp/data/local/UserSessionDataStore;)V", "_bookmarkState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_detailState", "Lcom/diana/resepapp/utils/Result;", "Lcom/diana/resepapp/data/remote/model/Meal;", "_mealsState", "", "Lcom/diana/resepapp/data/remote/model/MealItem;", "_searchQuery", "", "bookmarkState", "Lkotlinx/coroutines/flow/StateFlow;", "getBookmarkState", "()Lkotlinx/coroutines/flow/StateFlow;", "detailState", "getDetailState", "mealsState", "getMealsState", "searchQuery", "getSearchQuery", "userId", "Lkotlinx/coroutines/flow/Flow;", "", "getUserId", "()Lkotlinx/coroutines/flow/Flow;", "getBookmarksByUser", "Lcom/diana/resepapp/data/local/entity/BookmarkEntity;", "getMealDetail", "", "mealId", "loadMeals", "query", "observeBookmarkStatus", "removeBookmark", "searchMeals", "toggleBookmark", "meal", "isCurrentlyBookmarked", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class MealViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.diana.resepapp.data.repository.MealRepository mealRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.diana.resepapp.data.local.UserSessionDataStore dataStore = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<java.lang.Integer> userId = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.diana.resepapp.utils.Result<java.util.List<com.diana.resepapp.data.remote.model.MealItem>>> _mealsState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.diana.resepapp.utils.Result<java.util.List<com.diana.resepapp.data.remote.model.MealItem>>> mealsState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.diana.resepapp.utils.Result<com.diana.resepapp.data.remote.model.Meal>> _detailState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.diana.resepapp.utils.Result<com.diana.resepapp.data.remote.model.Meal>> detailState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _bookmarkState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> bookmarkState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> _searchQuery = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.String> searchQuery = null;
    
    @javax.inject.Inject()
    public MealViewModel(@org.jetbrains.annotations.NotNull()
    com.diana.resepapp.data.repository.MealRepository mealRepository, @org.jetbrains.annotations.NotNull()
    com.diana.resepapp.data.local.UserSessionDataStore dataStore) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.lang.Integer> getUserId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.diana.resepapp.utils.Result<java.util.List<com.diana.resepapp.data.remote.model.MealItem>>> getMealsState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.diana.resepapp.utils.Result<com.diana.resepapp.data.remote.model.Meal>> getDetailState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> getBookmarkState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getSearchQuery() {
        return null;
    }
    
    public final void loadMeals(@org.jetbrains.annotations.NotNull()
    java.lang.String query) {
    }
    
    public final void searchMeals(@org.jetbrains.annotations.NotNull()
    java.lang.String query) {
    }
    
    public final void getMealDetail(@org.jetbrains.annotations.NotNull()
    java.lang.String mealId) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.lang.Boolean> observeBookmarkStatus(@org.jetbrains.annotations.NotNull()
    java.lang.String mealId, int userId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.diana.resepapp.data.local.entity.BookmarkEntity>> getBookmarksByUser(int userId) {
        return null;
    }
    
    public final void toggleBookmark(@org.jetbrains.annotations.NotNull()
    com.diana.resepapp.data.remote.model.Meal meal, int userId, boolean isCurrentlyBookmarked) {
    }
    
    public final void removeBookmark(@org.jetbrains.annotations.NotNull()
    java.lang.String mealId, int userId) {
    }
}