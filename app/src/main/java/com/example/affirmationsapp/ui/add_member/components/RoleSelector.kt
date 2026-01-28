package com.example.affirmationsapp.ui.add_member.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.affirmationsapp.data.model.Role


@Composable
fun RoleSelector(
    selectedRole: Role,
    onRoleSelected: (Role) -> Unit
) {
    Column {
        Text(
            text = "Role",
            style = MaterialTheme.typography.labelMedium,
            color = Color(0xFF64748B)
        )

        Spacer(Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            RoleCard(
                modifier = Modifier.weight(1f),
                title = "Child",
                selected = selectedRole == Role.CHILD,
                onClick = { onRoleSelected(Role.CHILD) },
                icon = Icons.Outlined.Person
            )

            RoleCard(
                modifier = Modifier.weight(1f),
                title = "Parent",
                selected = selectedRole == Role.PARENT,
                onClick = { onRoleSelected(Role.PARENT) },
                icon = Icons.Outlined.Person
            )
        }
    }
}

