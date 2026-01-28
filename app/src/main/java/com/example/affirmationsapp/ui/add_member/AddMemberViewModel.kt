package com.example.affirmationsapp.ui.add_member


import androidx.lifecycle.ViewModel
import com.example.affirmationsapp.data.model.Role
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class AddFamilyMemberViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(AddFamilyMemberUiState())
    val uiState: StateFlow<AddFamilyMemberUiState> = _uiState

    fun selectRole(role: Role) {
        _uiState.value = _uiState.value.copy(role = role)
    }

    fun updateFullName(value: String) {
        _uiState.value = _uiState.value.copy(fullName = value)
    }

    fun updateAge(value: String) {
        _uiState.value = _uiState.value.copy(age = value)
    }

    fun updateUsername(value: String) {
        _uiState.value = _uiState.value.copy(username = value)
    }

    fun updatePassword(value: String) {
        _uiState.value = _uiState.value.copy(password = value)
    }
}
