package com.diana.resepapp.data.local.dao

import androidx.room.*
import com.diana.resepapp.data.local.entity.BookmarkEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BookmarkDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBookmark(bookmark: BookmarkEntity)

    @Query("DELETE FROM bookmarks WHERE mealId = :mealId AND userId = :userId")
    suspend fun deleteBookmark(mealId: String, userId: Int)

    @Query("SELECT * FROM bookmarks WHERE userId = :userId ORDER BY id DESC")
    fun getBookmarksByUser(userId: Int): Flow<List<BookmarkEntity>>

    @Query("SELECT COUNT(*) > 0 FROM bookmarks WHERE mealId = :mealId AND userId = :userId")
    fun isBookmarked(mealId: String, userId: Int): Flow<Boolean>
}
