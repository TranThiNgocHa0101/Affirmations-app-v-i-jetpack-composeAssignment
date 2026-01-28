package com.example.affirmationsapp.ui.add_member

import com.example.affirmationsapp.data.model.Role

data class AddFamilyMemberUiState(
    val role: Role = Role.CHILD,
    val fullName: String = "",
    val age: String = "",
    val username: String = "",
    val password: String = ""
)

