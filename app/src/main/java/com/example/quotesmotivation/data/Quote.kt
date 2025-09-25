package com.example.quotesmotivation.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "quotes")
data class Quote(
    @PrimaryKey val id: Int,
    val text: String,
    val category: String,
    var isFavorite: Boolean = false
)