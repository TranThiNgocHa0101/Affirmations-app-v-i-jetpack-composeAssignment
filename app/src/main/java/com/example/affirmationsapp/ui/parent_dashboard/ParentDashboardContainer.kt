package com.example.affirmationsapp.ui.parent_dashboard
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavHostController
import com.example.affirmationsapp.ui.navigation.DashboardTab

@Composable
fun ParentDashboardContainer(
    navController: NavHostController
) {
    var selectedTab by rememberSaveable { mutableStateOf(DashboardTab.HOME) }

    Scaffold(
        bottomBar = {
            ParentBottomBar(
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it }
            )
        }
    ) { innerPadding ->
        when (selectedTab) {
            DashboardTab.HOME ->
                ParentDashboardScreen(
                    modifier = Modifier.padding(innerPadding),
                    navController = navController
                )

            DashboardTab.TASKS ->
                PlaceholderScreen("Tasks", Modifier.padding(innerPadding))

            DashboardTab.REWARDS ->
                PlaceholderScreen("Rewards", Modifier.padding(innerPadding))

            DashboardTab.SETTINGS ->
                PlaceholderScreen("Settings", Modifier.padding(innerPadding))
        }
    }
}



@Composable
private fun ParentBottomBar(
    selectedTab: DashboardTab,
    onTabSelected: (DashboardTab) -> Unit
) {
    NavigationBar {
        DashboardTab.values().forEach { tab ->
            NavigationBarItem(
                selected = selectedTab == tab,
                onClick = { onTabSelected(tab) },
                icon = { Icon(tab.icon, contentDescription = tab.label) },
                label = { Text(tab.label) }
            )
        }
    }
}

@Composable
private fun PlaceholderScreen(title: String, modifier: Modifier = Modifier) {
    Surface(modifier = modifier) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge
        )
    }
}
