package com.example.affirmationsapp.ui.parent_dashboard.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.outlined.CheckCircleOutline
import androidx.compose.material.icons.outlined.RadioButtonUnchecked


@Composable
fun ActivityOverviewRow() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        ActivityOverviewCard(
            modifier = Modifier.weight(1f),
            title = "Tasks Pending",
            value = "4 Tasks",
            valueColor = Color(0xFF111827),
            icon = Icons.Outlined.RadioButtonUnchecked,
            iconColor = Color(0xFF3B82F6)
        )

        ActivityOverviewCard(
            modifier = Modifier.weight(1f),
            title = "Done Today",
            value = "1 Tasks",
            valueColor = Color(0xFF22C55E),
            icon = Icons.Outlined.CheckCircleOutline,
            iconColor = Color(0xFF22C55E)
        )

    }
}
