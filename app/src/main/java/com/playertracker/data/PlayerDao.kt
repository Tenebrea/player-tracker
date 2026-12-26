package com.playertracker.data

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Transaction
import androidx.room3.Update
import com.playertracker.data.models.Note
import com.playertracker.data.models.Player
import com.playertracker.data.models.PlayerWithNotes
import kotlinx.coroutines.flow.Flow

@Dao
interface PlayerDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlayer(player: Player): Long

    @Transaction
    @Query("SELECT * FROM player ORDER BY id DESC")
    fun getPlayers(): Flow<List<PlayerWithNotes>>

    @Delete
    suspend fun deletePlayer(player: Player)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNote(note: Note)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNotes(note: List<Note>)

    @Update
    suspend fun updatePlayer(player: Player)

    @Transaction
    @Query("SELECT * FROM player WHERE id=:id")
    fun getPlayerById(id: Int): Flow<PlayerWithNotes>
}