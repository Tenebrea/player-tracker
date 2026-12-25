package com.playertracker.di

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.room3.Room
import com.playertracker.data.PlayerDao
import com.playertracker.data.PlayerDatabase
import com.playertracker.data.migrations.MigrationSpec1To2
import com.playertracker.presentation.players.PlayerViewModel
import org.koin.core.annotation.ComponentScan
import org.koin.core.annotation.Configuration
import org.koin.core.annotation.KoinViewModel
import org.koin.core.annotation.Module
import org.koin.core.annotation.Single
import org.koin.core.annotation.Singleton

@Module
@ComponentScan("com.playertracker")
@Configuration
class DataModule {
    @Singleton
    fun database(applicationContext: Context): PlayerDatabase =
        Room.databaseBuilder<PlayerDatabase>(applicationContext, "PlayerDatabase")
            .build()

    @Singleton
    fun playerDao(db: PlayerDatabase): PlayerDao = db.playerDao()
}