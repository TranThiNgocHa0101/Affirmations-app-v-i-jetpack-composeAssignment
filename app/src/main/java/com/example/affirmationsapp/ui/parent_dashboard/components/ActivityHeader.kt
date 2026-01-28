package com.example.affirmationsapp.ui.parent_dashboard.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun ActivityHeader() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "ACTIVITY OVERVIEW",
            letterSpacing = 1.sp,
            fontSize = 13.sp,
            color = Color(0xFF94A3B8),
            modifier = Modifier.weight(1f)
        )

        Text(
            text = "VIEW ALL",
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF3B82F6)
        )
    }
}
