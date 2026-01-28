package com.example.affirmationsapp.ui.add_member


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.affirmationsapp.ui.add_member.components.AgeTextField
import com.example.affirmationsapp.ui.add_member.components.AvatarPicker
import com.example.affirmationsapp.ui.add_member.components.ChildAccountCreatedDialog
import com.example.affirmationsapp.ui.add_member.components.LabeledTextField
import com.example.affirmationsapp.ui.add_member.components.LoginCredentialsCard
import com.example.affirmationsapp.ui.add_member.components.RoleSelector

@Composable
fun AddFamilyMemberScreen(
    onBackClick: () -> Unit,
    viewModel: AddFamilyMemberViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showDialog by remember { mutableStateOf(false) }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBackClick) {
                Icon(Icons.Default.ArrowBack, contentDescription = null)
            }
            Spacer(Modifier.weight(1f))
            Text(
                text = "Add Family Member",
                style = MaterialTheme.typography.titleLarge,

            )
            Spacer(Modifier.weight(1f))
        }

        Spacer(Modifier.height(32.dp))

        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            AvatarPicker()
        }

        Spacer(Modifier.height(32.dp))

        Text(
            text = "New Member Details",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold
        )


        Spacer(Modifier.height(8.dp))

        RoleSelector(
            selectedRole = state.role,
            onRoleSelected = viewModel::selectRole
        )

        Spacer(Modifier.height(16.dp))

        LabeledTextField(
            label = "Full Name",
            value = state.fullName,
            placeholder = "e.g. Sarah Jones",
            onValueChange = viewModel::updateFullName
        )

        Spacer(Modifier.height(12.dp))

        AgeTextField(
            label = "Age",
            value = state.age,
            placeholder = "e.g. 8",
            onValueChange = viewModel::updateAge
        )


        Spacer(Modifier.height(20.dp))

        LoginCredentialsCard(
            username = username,
            password = password,
            onUsernameChange = { username = it },
            onPasswordChange = { password = it }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = Color(0xFFF0F7FF),
                    shape = RoundedCornerShape(12.dp)
                )
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Outlined.Info,
                contentDescription = null,
                tint = Color(0xFF3B82F6),
                modifier = Modifier.size(20.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = "Children can complete tasks, earn rewards, and have their activity monitored.",
                color = Color(0xFF1E3A8A),
                fontSize = 14.sp,
                lineHeight = 20.sp
            )

            Spacer(Modifier.height(20.dp))

        }

        Spacer(modifier = Modifier.height(80.dp))


        Divider(
            color = Color(0xFFE5E7EB),
            thickness = 1.dp
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                if (username.isNotBlank() && password.isNotBlank()) {
                    showDialog = true
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF2F80ED),
                contentColor = Color.White
            )
        ) {
            Text(
                text = "Create Profile",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
        }


    }
    if (showDialog) {
        ChildAccountCreatedDialog(
            username = username,
            password = password,
            onDone = {
                showDialog = false
                onBackClick()
            }
        )
    }
}

