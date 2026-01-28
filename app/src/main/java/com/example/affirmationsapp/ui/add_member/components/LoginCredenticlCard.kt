package com.example.affirmationsapp.ui.add_member.components


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Person

import androidx.compose.ui.Alignment

@Composable
fun LoginCredentialsCard(

    username: String,
    password: String,
    onUsernameChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFFBEB)
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.Lock,
                    contentDescription = null,
                    tint = Color(0xFF92400E)
                )

                Spacer(Modifier.width(8.dp))

                Text(
                    text = "Login Credentials",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF92400E)
                )
            }

            Spacer(Modifier.height(6.dp))

            Text(
                text = "Create login credentials for your child. They will use these to access their app.",
                fontSize = 13.sp,
                color = Color(0xFFB45309),
                lineHeight = 18.sp
            )

            Spacer(Modifier.height(16.dp))

            /* ---------- Username ---------- */
            LabeledTextField(
                label = "Username",
                value = username,
                placeholder = "e.g. sarah123",
                leadingIcon = Icons.Outlined.Person,
                onValueChange = onUsernameChange
            )

            Spacer(Modifier.height(12.dp))

            LabeledTextField(
                label = "Password",
                value = password,
                placeholder = "Create a password",
                leadingIcon = Icons.Outlined.Lock,
                isPassword = true,
                onValueChange = onPasswordChange
            )

            Spacer(Modifier.height(8.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.Info,
                    contentDescription = null,
                    tint = Color(0xFFF59E0B),
                    modifier = Modifier.size(16.dp)
                )

                Spacer(Modifier.width(6.dp))

                Text(
                    text = "Make it easy to remember but secure. You can change it later.",
                    fontSize = 12.sp,
                    color = Color(0xFFB45309),
                    lineHeight = 16.sp
                )
            }

        }
    }
}

