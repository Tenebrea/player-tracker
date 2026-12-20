package com.playertracker.presentation

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.playertracker.navigation.AppNavigation

@Composable
fun PlayerTrackerApp() {
    Scaffold {
        AppNavigation(
            modifier = Modifier
                .fillMaxWidth()
                .padding(it)
        )
    }
}