package com.example.affirmationsapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.affirmationsapp.ui.parent_dashboard.ParentDashboardScreen
import com.example.affirmationsapp.ui.add_member.AddFamilyMemberScreen
import com.example.affirmationsapp.ui.parent_dashboard.ParentDashboardContainer

@Composable
fun AppNavGraph(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = "parent_dashboard"
    ) {

        composable("parent_dashboard") {
            ParentDashboardContainer(navController)
        }


        composable("add_member") {
            AddFamilyMemberScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
