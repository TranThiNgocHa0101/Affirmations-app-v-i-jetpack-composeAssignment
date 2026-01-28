package com.example.affirmationsapp.ui.parent_dashboard

import com.example.affirmationsapp.data.model.FamilyMember

data class ParentDashboardUiState(
    val members: List<FamilyMember> = emptyList(),
    val isLoading: Boolean = false
)
