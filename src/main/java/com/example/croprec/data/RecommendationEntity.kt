package com.example.croprec.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "recommendations")
data class RecommendationEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val crop: String,
    val profit: Int
)
