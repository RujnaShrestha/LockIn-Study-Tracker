package com.example.lockin_apekshya.view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lockin_apekshya.ui.theme.LockInTheme

class ResetPasswordActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LockInTheme {
                ResetPasswordScreen(
                    onBackClick = { finish() },
                    onLoginClick = { finish() }
                )
            }
        }
    }
}

// Colors used in design
private val CreamBg = Color(0xFFFAF7F2)
private val DarkEspresso = Color(0xFF382C2A)
private val SoftYellow = Color(0xFFFFEEA9)
private val SoftBlue = Color(0xFFD6E6F2)
private val TextGrey = Color(0xFF7A736E)
private val BorderGrey = Color(0xFFEFE8DD)

// ----------------------------------------------------
// RESET PASSWORD SCREEN
// ----------------------------------------------------
@Composable
fun ResetPasswordScreen(
    onBackClick: () -> Unit = {},
    onLoginClick: () -> Unit = {}
) {
    var newPassword by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var newPasswordVisible by remember { mutableStateOf(false) }
    var confirmPasswordVisible by remember { mutableStateOf(false) }

    val hasLength = newPassword.length >= 8
    val hasUpper = newPassword.any { it.isUpperCase() }
    val hasNumber = newPassword.any { it.isDigit() }
    val hasSpecial = newPassword.any { !it.isLetterOrDigit() }
    val score = listOf(hasLength, hasUpper, hasNumber, hasSpecial).count { it }

    Scaffold(
        containerColor = CreamBg
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                // Top Header Bar
                HeaderTopBar(onBackClick = onBackClick)

                // Lock Badge Icon
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = SoftYellow,
                    border = BorderStroke(1.dp, DarkEspresso),
                    modifier = Modifier.size(56.dp)
                ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                        Icon(
                            imageVector = Icons.Outlined.Lock,
                            contentDescription = null,
                            tint = DarkEspresso,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                // Title & Subtitle
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "Reset your\npassword",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkEspresso,
                        lineHeight = 34.sp
                    )
                    Text(
                        text = "Create a new password for your account. Make it different from your old one.",
                        fontSize = 13.sp,
                        color = TextGrey,
                        lineHeight = 18.sp
                    )
                }

                // Field 1: New password
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "New password",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = DarkEspresso
                    )

                    OutlinedTextField(
                        value = newPassword,
                        onValueChange = { newPassword = it },
                        placeholder = { Text("Enter new password", color = Color(0xFFA0A0A0)) },
                        trailingIcon = {
                            IconButton(onClick = { newPasswordVisible = !newPasswordVisible }) {
                                Icon(
                                    imageVector = if (newPasswordVisible) Icons.Outlined.Visibility else Icons.Outlined.VisibilityOff,
                                    contentDescription = "Toggle visibility",
                                    tint = DarkEspresso,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        },
                        visualTransformation = if (newPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedBorderColor = DarkEspresso,
                            unfocusedBorderColor = DarkEspresso
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )

                    // Password Strength Meter
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.padding(top = 4.dp)
                    ) {
                        for (i in 1..4) {
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(4.dp)
                                    .clip(CircleShape)
                                    .background(if (i <= score) DarkEspresso else BorderGrey)
                            )
                        }

                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = if (score == 4) "Strong" else if (score >= 2) "Medium" else "Weak",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkEspresso
                        )
                    }
                }

                // Field 2: Confirm password
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "Confirm password",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = DarkEspresso
                    )

                    OutlinedTextField(
                        value = confirmPassword,
                        onValueChange = { confirmPassword = it },
                        placeholder = { Text("Re-enter password", color = Color(0xFFA0A0A0)) },
                        trailingIcon = {
                            IconButton(onClick = { confirmPasswordVisible = !confirmPasswordVisible }) {
                                Icon(
                                    imageVector = if (confirmPasswordVisible) Icons.Outlined.Visibility else Icons.Outlined.VisibilityOff,
                                    contentDescription = "Toggle visibility",
                                    tint = DarkEspresso,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        },
                        visualTransformation = if (confirmPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedBorderColor = DarkEspresso,
                            unfocusedBorderColor = BorderGrey
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                // Requirement Checklist Box
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = SoftBlue,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        ChecklistItem(text = "At least 8 characters", isChecked = hasLength)
                        ChecklistItem(text = "One uppercase letter", isChecked = hasUpper)
                        ChecklistItem(text = "One number", isChecked = hasNumber)
                        ChecklistItem(text = "One special character", isChecked = hasSpecial)
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(message, color = DarkEspresso)

                // Primary Action Button: Reset password
                Surface(
                    onClick = {
                        message = if (score < 4) "Password does not meet all conditions"
                        else if (newPassword != confirmPassword) "Passwords do not match"
                        else "Password looks good"
                    },
                    shape = CircleShape,
                    color = DarkEspresso,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Text(
                            text = "Reset password",
                            color = Color.White,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            // Bottom Footer
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp, bottom = 8.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Back to ",
                    fontSize = 13.sp,
                    color = TextGrey
                )
                Text(
                    text = "Log in",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkEspresso,
                    textDecoration = TextDecoration.Underline,
                    modifier = Modifier.clickable { onLoginClick() }
                )
            }
        }
    }
}

// ----------------------------------------------------
// HELPER COMPONENTS
// ----------------------------------------------------
@Composable
fun HeaderTopBar(
    onBackClick: () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        // Back Button
        Surface(
            onClick = onBackClick,
            shape = CircleShape,
            color = Color.White,
            border = BorderStroke(1.dp, DarkEspresso),
            modifier = Modifier
                .align(Alignment.CenterStart)
                .size(40.dp)
        ) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = DarkEspresso,
                    modifier = Modifier.size(18.dp)
                )
            }
        }

        // Lockin App Title with Icon
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(22.dp)
                    .clip(RoundedCornerShape(6.dp))
                    .background(DarkEspresso)
            )
            Text(
                text = "Lockin",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = DarkEspresso
            )
        }
    }
}

@Composable
private fun ChecklistItem(
    text: String,
    isChecked: Boolean
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Icon(
            imageVector = if (isChecked) Icons.Outlined.CheckCircle else Icons.Outlined.RadioButtonUnchecked,
            contentDescription = null,
            tint = DarkEspresso,
            modifier = Modifier.size(18.dp)
        )
        Text(
            text = text,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            color = DarkEspresso
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ResetPasswordScreenPreview() {
    LockInTheme {
        ResetPasswordScreen()
    }
}