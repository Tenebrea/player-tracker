package com.playertracker.data.migrations

import androidx.room3.RenameTable
import androidx.room3.migration.AutoMigrationSpec

@RenameTable(fromTableName = "Player", toTableName = "player")
internal class MigrationSpec1To2 : AutoMigrationSpec