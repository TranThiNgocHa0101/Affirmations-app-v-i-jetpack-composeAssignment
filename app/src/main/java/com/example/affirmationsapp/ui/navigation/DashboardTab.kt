package com.example.affirmationsapp.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

enum class DashboardTab(
    val label: String,
    val icon: ImageVector
) {
    HOME("Home", Icons.Default.Home),
    TASKS("Tasks", Icons.Default.List),
    REWARDS("Rewards", Icons.Default.Star),
    SETTINGS("Settings", Icons.Default.Settings)
}
