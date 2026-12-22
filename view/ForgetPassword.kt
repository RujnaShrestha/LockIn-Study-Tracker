package com.example.lockinkashyabi.view

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LockReset
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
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

        Column(Modifier.weight(1f).padding(horizontal = 20.dp)) {
            Spacer(Modifier.height(16.dp))
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(LockInColors.Yellow, RoundedCornerShape(14.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Filled.LockReset, null, tint = LockInColors.Brown)
            }
            Spacer(Modifier.height(16.dp))
            Text("Reset password", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = LockInColors.Brown)
            Spacer(Modifier.height(6.dp))
            Text(
                "Enter your email and we'll send you a link to get back into your account.",
                fontSize = 13.sp,
                color = LockInColors.Muted,
                lineHeight = 18.sp
            )
            Spacer(Modifier.height(24.dp))

            if (!state.sent) {
                OutlinedTextField(
                    value = state.email,
                    onValueChange = onEmailChange,
                    label = { Text("Email address") },
                    isError = state.emailError != null,
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    colors = lockInFieldColors(),
                    modifier = Modifier.fillMaxWidth()
                )
                state.emailError?.let {
                    Text(it, fontSize = 11.sp, color = LockInColors.RedText, modifier = Modifier.padding(start = 4.dp, top = 4.dp))
                }
                Spacer(Modifier.height(20.dp))
                PrimaryButton(
                    text = if (state.cooldownSeconds > 0) "Resend link in ${state.cooldownSeconds}s" else "Send reset link",
                    onClick = onSendResetLink,
                    loading = state.loading,
                    enabled = state.cooldownSeconds == 0
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(LockInColors.GreenSoft, RoundedCornerShape(18.dp))
                        .padding(18.dp)
                ) {
                    Text(
                        "If an account exists for ${state.email.trim()}, a reset link is on its way. Check your inbox and spam folder.",
                        fontSize = 13.sp,
                        color = LockInColors.Brown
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
            modifier = Modifier.fillMaxWidth().padding(vertical = 20.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            Text("Remember your password? ", fontSize = 12.sp, color = LockInColors.Muted)
            Text(
                "Sign in",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = LockInColors.Brown,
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
            state = ForgotPasswordUiState(email = "test@example.com"),
            onEmailChange = {},
            onSendResetLink = {},
            onBack = {},
            onSignIn = {}
        )
    }
}
