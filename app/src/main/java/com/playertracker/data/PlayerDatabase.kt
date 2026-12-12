package com.playertracker.data

import androidx.room3.Database
import androidx.room3.RoomDatabase
import com.playertracker.data.models.Player

@Database(entities = [Player::class], version = 1, exportSchema = true)
abstract class PlayerDatabase : RoomDatabase() {
    abstract fun playerDao(): PlayerDao
}