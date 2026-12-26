package com.playertracker.navigation

import kotlinx.serialization.Serializable

@Serializable
data object PlayerList

@Serializable
data class PlayerRoute(val playerId: Int, val create: Boolean)