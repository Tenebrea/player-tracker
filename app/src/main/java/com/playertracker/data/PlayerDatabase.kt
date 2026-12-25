package com.playertracker.data

import androidx.room3.AutoMigration
import androidx.room3.Database
import androidx.room3.RoomDatabase
import com.playertracker.data.migrations.MigrationSpec1To2
import com.playertracker.data.models.Note
import com.playertracker.data.models.Player

@Database(
    entities = [Player::class, Note::class],
    version = 2,
    exportSchema = true,
    autoMigrations = [
        AutoMigration(
            from = 1,
            to = 2,
            spec = MigrationSpec1To2::class
        )
    ]
)
abstract class PlayerDatabase : RoomDatabase() {
    abstract fun playerDao(): PlayerDao
}