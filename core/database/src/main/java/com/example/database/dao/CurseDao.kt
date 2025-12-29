package com.example.database.dao

import androidx.room.*
import com.example.database.models.CourseEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CourseDao {
    @Query("SELECT * FROM courses ORDER BY publishDate DESC")
    fun getAllCourses(): Flow<List<CourseEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCourses(courses: List<CourseEntity>)

    @Query("DELETE FROM courses")
    suspend fun clearAll()

    @Transaction
    suspend fun refreshCourses(courses: List<CourseEntity>) {
        clearAll()
        insertCourses(courses)
    }
}