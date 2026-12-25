package com.playertracker.data.models

import androidx.annotation.NonNull
import androidx.room3.ColumnInfo
import androidx.room3.Embedded
import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.PrimaryKey
import androidx.room3.Relation
import androidx.room3.util.TableInfo

data class PlayerWithNotes(
    @Embedded
    val player: Player,
    @Relation(
        parentColumns = ["id"],
        entityColumns = ["player_id"]
    )
    val notes: List<Note> = emptyList()
)

@Entity(tableName = "player")
data class Player(
    @PrimaryKey(autoGenerate = true)
    val id: Int=0,
    val name: String
)

@Entity(
    foreignKeys = [ForeignKey(
        entity = Player::class,
        parentColumns = ["id"],
        childColumns = ["player_id"],
        onDelete = ForeignKey.CASCADE,
        onUpdate = ForeignKey.CASCADE
    )]
)
data class Note(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    @ColumnInfo(name="player_id")
    val playerId: Int
)