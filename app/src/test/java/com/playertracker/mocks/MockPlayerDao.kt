package com.playertracker.mocks

import com.playertracker.data.PlayerDao
import com.playertracker.data.models.Player
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update

class MockPlayerDao(
    initialPlayers: List<Player> = emptyList()
) : PlayerDao {

    private val players = MutableStateFlow(initialPlayers)

    var throwable: Throwable? = null

    override suspend fun insertPlayer(player: Player) {
        throwable?.let { throw it }
        players.update { current ->
            if (player.id == 0) {
                val newId = (current.maxOfOrNull { it.id } ?: 0) + 1
                current + player.copy(id = newId)
            } else {
                current.filterNot { it.id == player.id } + player
            }
        }
    }

    override fun getPlayers(): Flow<List<Player>> = players.map { it.sortedBy { player -> player.id } }

    override suspend fun deletePlayer(player: Player) {
        players.update { current -> current.filterNot { it.id == player.id } }
    }

    override suspend fun getPlayerById(id: Int): Player? = players.value.firstOrNull { it.id == id }
}