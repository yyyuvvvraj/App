package com.example.croprec.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface RecommendationDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(rec: RecommendationEntity)

    @Query("SELECT * FROM recommendations")
    suspend fun all(): List<RecommendationEntity>
}
