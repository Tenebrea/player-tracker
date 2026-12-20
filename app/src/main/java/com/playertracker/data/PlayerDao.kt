package com.playertracker.data

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import com.playertracker.data.models.Player
import kotlinx.coroutines.flow.Flow

@Dao
interface PlayerDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlayer(player: Player)

    @Query("SELECT * FROM Player ORDER BY id DESC")
    fun getPlayers(): Flow<List<Player>>

    @Delete
    suspend fun deletePlayer(player: Player)

    @Query("SELECT * FROM Player WHERE id=:id")
    suspend fun getPlayerById(id: Int): Player?
}