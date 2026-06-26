package com.diana.resepapp.data.repository;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u000bJ\u001a\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0010J\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0086@\u00a2\u0006\u0002\u0010\u0016J\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\r2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0010J\u001e\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u001aJ$\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u000e0\u00122\b\b\u0002\u0010\u001d\u001a\u00020\u0015H\u0086@\u00a2\u0006\u0002\u0010\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2 = {"Lcom/diana/resepapp/data/repository/MealRepository;", "", "api", "Lcom/diana/resepapp/data/remote/api/MealDbApi;", "bookmarkDao", "Lcom/diana/resepapp/data/local/dao/BookmarkDao;", "(Lcom/diana/resepapp/data/remote/api/MealDbApi;Lcom/diana/resepapp/data/local/dao/BookmarkDao;)V", "addBookmark", "", "bookmark", "Lcom/diana/resepapp/data/local/entity/BookmarkEntity;", "(Lcom/diana/resepapp/data/local/entity/BookmarkEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBookmarksByUser", "Lkotlinx/coroutines/flow/Flow;", "", "userId", "", "getMealDetail", "Lcom/diana/resepapp/utils/Result;", "Lcom/diana/resepapp/data/remote/model/Meal;", "mealId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isBookmarked", "", "removeBookmark", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "searchMeals", "Lcom/diana/resepapp/data/remote/model/MealItem;", "query", "app_debug"})
public final class MealRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.diana.resepapp.data.remote.api.MealDbApi api = null;
    @org.jetbrains.annotations.NotNull()
    private final com.diana.resepapp.data.local.dao.BookmarkDao bookmarkDao = null;
    
    @javax.inject.Inject()
    public MealRepository(@org.jetbrains.annotations.NotNull()
    com.diana.resepapp.data.remote.api.MealDbApi api, @org.jetbrains.annotations.NotNull()
    com.diana.resepapp.data.local.dao.BookmarkDao bookmarkDao) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object searchMeals(@org.jetbrains.annotations.NotNull()
    java.lang.String query, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.diana.resepapp.utils.Result<? extends java.util.List<com.diana.resepapp.data.remote.model.MealItem>>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getMealDetail(@org.jetbrains.annotations.NotNull()
    java.lang.String mealId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.diana.resepapp.utils.Result<com.diana.resepapp.data.remote.model.Meal>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.diana.resepapp.data.local.entity.BookmarkEntity>> getBookmarksByUser(int userId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.lang.Boolean> isBookmarked(@org.jetbrains.annotations.NotNull()
    java.lang.String mealId, int userId) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object addBookmark(@org.jetbrains.annotations.NotNull()
    com.diana.resepapp.data.local.entity.BookmarkEntity bookmark, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object removeBookmark(@org.jetbrains.annotations.NotNull()
    java.lang.String mealId, int userId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}