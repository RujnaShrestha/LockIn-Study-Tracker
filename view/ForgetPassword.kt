package com.example.lockinkashyabi.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LockReset
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lockinkashyabi.ui.theme.LockInColors
import com.example.lockinkashyabi.viewmodel.ForgotPasswordUiState
import com.example.lockinkashyabi.viewmodel.ForgotPasswordViewModel

@Composable
fun ForgetPasswordScreen(
    onBack: () -> Unit,
    onSignIn: () -> Unit,
    viewModel: ForgotPasswordViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()
    ForgetPasswordScreenContent(
        state = state,
        onEmailChange = viewModel::onEmailChange,
        onSendResetLink = viewModel::sendResetLink,
        onBack = onBack,
        onSignIn = onSignIn
    )
}

@Composable
fun ForgetPasswordScreenContent(
    state: ForgotPasswordUiState,
    onEmailChange: (String) -> Unit,
    onSendResetLink: () -> Unit,
    onBack: () -> Unit,
    onSignIn: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LockInColors.Background)
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
    ) {
        ScreenHeader(title = "LockIn", onBack = onBack)

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 20.dp)
        ) {
            Spacer(Modifier.height(12.dp))
            Box {
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .background(LockInColors.Yellow, RoundedCornerShape(14.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Filled.LockReset,
                        contentDescription = null,
                        tint = LockInColors.Brown,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .offset(x = 2.dp, y = (-2).dp)
                        .size(10.dp)
                        .clip(CircleShape)
                        .background(LockInColors.Blue)
                )
            }
            Spacer(Modifier.height(16.dp))
            Text(
                "Forgot password?",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = LockInColors.Brown
            )
            Spacer(Modifier.height(6.dp))
            Text(
                "No worries! Enter your student email and we'll send you a reset link.",
                fontSize = 13.sp,
                color = LockInColors.Muted,
                lineHeight = 18.sp
            )
            Spacer(Modifier.height(20.dp))

            // White Card Container enclosing input field and button
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = LockInColors.Card),
                border = BorderStroke(1.dp, LockInColors.Border),
                elevation = CardDefaults.cardElevation(0.dp)
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text(
                        "Student Email",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = LockInColors.Brown
                    )
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = state.email,
                        onValueChange = onEmailChange,
                        placeholder = { Text("student@lockin.app", fontSize = 13.sp, color = LockInColors.Muted) },
                        leadingIcon = {
                            Icon(
                                Icons.Outlined.Email,
                                contentDescription = null,
                                tint = LockInColors.Muted,
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        isError = state.emailError != null,
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = lockInFieldColors(),
                        modifier = Modifier.fillMaxWidth()
                    )
                    state.emailError?.let {
                        Text(
                            it,
                            fontSize = 11.sp,
                            color = LockInColors.RedText,
                            modifier = Modifier.padding(start = 4.dp, top = 4.dp)
                        )
                    }
                    Spacer(Modifier.height(16.dp))
                    PrimaryButton(
                        text = if (state.cooldownSeconds > 0) "Resend link in ${state.cooldownSeconds}s" else "Send Reset Link",
                        onClick = onSendResetLink,
                        loading = state.loading,
                        enabled = state.cooldownSeconds == 0
                    )
                }
            }

            if (state.sent) {
                Spacer(Modifier.height(14.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(LockInColors.GreenSoft, RoundedCornerShape(16.dp))
                        .padding(14.dp)
                ) {
                    Text(
                        "If an account exists for ${state.email.trim().ifEmpty { "your email" }}, a reset link has been sent. Please check your inbox.",
                        fontSize = 13.sp,
                        color = LockInColors.GreenText
                    )
                }
            }
            state.errorMessage?.let {
                Spacer(Modifier.height(14.dp))
                Box(
                    Modifier
                        .fillMaxWidth()
                        .background(LockInColors.RedSoft, RoundedCornerShape(14.dp))
                        .padding(14.dp)
                ) { Text(it, fontSize = 13.sp, color = LockInColors.RedText) }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 20.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Remember your password? ", fontSize = 12.sp, color = LockInColors.Muted)
            Text(
                "Sign in",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = LockInColors.Brown,
                textDecoration = TextDecoration.Underline,
                modifier = Modifier.clickable(onClick = onSignIn)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ForgetPasswordPreview() {
    MaterialTheme {
        ForgetPasswordScreenContent(
            state = ForgotPasswordUiState(
                email = "student@lockin.app"
            ),
            onEmailChange = {},
            onSendResetLink = {},
            onBack = {},
            onSignIn = {}
        )
    }
}
