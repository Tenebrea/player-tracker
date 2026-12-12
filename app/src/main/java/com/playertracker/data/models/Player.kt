package com.playertracker.data.models

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity
data class Player(
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val name: String,
)
