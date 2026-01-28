package com.example.affirmationsapp.ui.parent_dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.affirmationsapp.ui.parent_dashboard.components.ActivityHeader
import com.example.affirmationsapp.ui.parent_dashboard.components.ActivityOverviewRow
import com.example.affirmationsapp.ui.parent_dashboard.components.AddMemberCard
import com.example.affirmationsapp.ui.parent_dashboard.components.FamilyMemberCard
import com.example.affirmationsapp.ui.parent_dashboard.components.TopBar


@Composable
fun ParentDashboardScreen(
    navController: NavController,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {

        item { TopBar() }

        item {
            FamilyMemberCard(
                name = "Alex Johnson",
                subtitle = "Family Organizer",
                tag = "OWNER",
                isChild = false
            )
        }

        item {
            FamilyMemberCard(
                name = "Leo Skywalker",
                subtitle = "450 Points • 4 Active Tasks",
                tag = "CHILD",
                isChild = true
            )
        }


        item {
            AddMemberCard(
                onClick = {
                    navController.navigate("add_member")
                }
            )
        }

        item { ActivityHeader() }

        item { ActivityOverviewRow() }

    }
}
