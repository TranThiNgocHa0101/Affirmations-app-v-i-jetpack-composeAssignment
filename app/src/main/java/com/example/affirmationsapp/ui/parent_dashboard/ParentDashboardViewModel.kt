package com.example.affirmationsapp.ui.parent_dashboard

import androidx.lifecycle.ViewModel
import com.example.affirmationsapp.data.model.FamilyMember
import com.example.affirmationsapp.data.model.Role
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class ParentDashboardViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ParentDashboardUiState())
    val uiState: StateFlow<ParentDashboardUiState> = _uiState

    fun addChild(username: String) {
        val newChild = FamilyMember(
            name = username,
            points = 0,
            activeTasks = 0,
            role = Role.CHILD
        )

        _uiState.value = _uiState.value.copy(
            members = _uiState.value.members + newChild
        )
    }
}
