package com.example.affirmationsapp.ui.add_member.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions

@Composable
fun AgeTextField(
    label: String,
    value: String,
    placeholder: String,
    onValueChange: (String) -> Unit,
    minAge: Int = 1,
    maxAge: Int = 18
) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = Color(0xFF64748B)
        )

        Spacer(modifier = Modifier.height(6.dp))

        OutlinedTextField(
            value = value,
            onValueChange = { text ->
                if (text.isEmpty()) {
                    onValueChange("")
                    return@OutlinedTextField
                }

                text.toIntOrNull()?.let { age ->
                    if (age in minAge..maxAge) {
                        onValueChange(text)
                    }
                }
            },
            placeholder = {
                Text(
                    text = placeholder,
                    color = Color(0xFF94A3B8)
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            trailingIcon = {
                Column(
                    modifier = Modifier.padding(end = 8.dp),
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowUp,
                        contentDescription = "Increase age",
                        modifier = Modifier
                            .size(20.dp)
                            .clickable {
                                val current = value.toIntOrNull() ?: minAge
                                if (current < maxAge) {
                                    onValueChange((current + 1).toString())
                                }
                            },
                        tint = Color(0xFF64748B)
                    )
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowDown,
                        contentDescription = "Decrease age",
                        modifier = Modifier
                            .size(20.dp)
                            .clickable {
                                val current = value.toIntOrNull() ?: minAge
                                if (current > minAge) {
                                    onValueChange((current - 1).toString())
                                }
                            },
                        tint = Color(0xFF64748B)
                    )
                }
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF3B82F6),
                unfocusedBorderColor = Color(0xFFE2E8F0),
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                cursorColor = Color(0xFF3B82F6)
            )
        )
    }
}
