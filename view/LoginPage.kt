package com.example.lockin_safalta.view

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lockin_safalta.utils.AdminCredentials
import com.example.lockin_safalta.utils.SessionManager
import com.example.lockin_safalta.ui.theme.LockBg
import com.example.lockin_safalta.ui.theme.LockBorder
import com.example.lockin_safalta.ui.theme.LockBrown
import com.example.lockin_safalta.ui.theme.LockInk
import com.example.lockin_safalta.ui.theme.LockMuted
import com.example.lockin_safalta.ui.theme.LockPink
import com.example.lockin_safalta.ui.theme.LockRed
import com.example.lockin_safalta.ui.theme.LockinsafaltaTheme
import com.example.lockin_safalta.viewmodel.UserViewModel

private val LoginError = Color(0xFFBA1A1A)

class LoginPage : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            LockinsafaltaTheme {

                val userViewModel: UserViewModel = viewModel()

                LoginScreen(
                    onBack = {
                        finish()
                    },

                    onLogin = { email, password, onDone ->

                        if (AdminCredentials.matches(email, password)) {

                            SessionManager.setAdminLoggedIn(
                                this@LoginPage,
                                true
                            )

                            onDone(true)

                            Toast.makeText(
                                this@LoginPage,
                                "Welcome, Admin",
                                Toast.LENGTH_SHORT
                            ).show()

                            startActivity(
                                Intent(
                                    this@LoginPage,
                                    AdminDashboardActivity::class.java
                                ).addFlags(
                                    Intent.FLAG_ACTIVITY_NEW_TASK or
                                            Intent.FLAG_ACTIVITY_CLEAR_TASK
                                )
                            )

                            finish()

                        } else {

                            userViewModel.login(
                                email,
                                password
                            ) { success, message, _ ->

                                runOnUiThread {

                                    onDone(success)

                                    if (!success) {

                                        Toast.makeText(
                                            this@LoginPage,
                                            message,
                                            Toast.LENGTH_LONG
                                        ).show()

                                    } else {

                                        SessionManager.setAdminLoggedIn(
                                            this@LoginPage,
                                            false
                                        )

                                        Toast.makeText(
                                            this@LoginPage,
                                            message,
                                            Toast.LENGTH_SHORT
                                        ).show()

                                        startActivity(
                                            Intent(
                                                this@LoginPage,
                                                MotivationAndFocusPage::class.java
                                            ).addFlags(
                                                Intent.FLAG_ACTIVITY_NEW_TASK or
                                                        Intent.FLAG_ACTIVITY_CLEAR_TASK
                                            )
                                        )

                                        finish()
                                    }
                                }
                            }
                        }
                    },

                    onForgotPassword = {

                        Toast.makeText(
                            this@LoginPage,
                            "Forgot password feature coming soon",
                            Toast.LENGTH_SHORT
                        ).show()
                    },

                    onCreateAccount = {

                        startActivity(
                            Intent(
                                this@LoginPage,
                                RegisterPage::class.java
                            )
                        )
                    }
                )
            }
        }
    }
}

@Composable
fun LoginScreen(
    onBack: () -> Unit = {},
    onLogin: (String, String, (Boolean) -> Unit) -> Unit =
        { _, _, _ -> },
    onForgotPassword: () -> Unit = {},
    onCreateAccount: () -> Unit = {},
    initialError: Boolean = false
) {

    var email by remember {
        mutableStateOf("")
    }

    var password by remember {
        mutableStateOf("")
    }

    var showError by remember {
        mutableStateOf(initialError)
    }

    var isLoading by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LockBg)
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
            .padding(
                horizontal = 20.dp,
                vertical = 16.dp
            )
            .verticalScroll(rememberScrollState())
    ) {

        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(Color.White)
                .border(
                    1.dp,
                    LockBorder,
                    CircleShape
                )
                .clickable {
                    onBack()
                },
            contentAlignment = Alignment.Center
        ) {

            Icon(
                imageVector = Icons.Filled.ChevronLeft,
                contentDescription = "Back",
                tint = LockInk,
                modifier = Modifier.size(22.dp)
            )
        }

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Text(
            text = "Welcome back",
            fontSize = 26.sp,
            lineHeight = 30.sp,
            fontWeight = FontWeight.ExtraBold,
            color = LockInk
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        if (showError) {

            val bannerShape = RoundedCornerShape(18.dp)

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(bannerShape)
                    .background(LockPink)
                    .border(
                        1.dp,
                        LoginError,
                        bannerShape
                    )
                    .padding(
                        horizontal = 14.dp,
                        vertical = 12.dp
                    ),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = Icons.Outlined.Info,
                    contentDescription = null,
                    tint = LoginError,
                    modifier = Modifier.size(18.dp)
                )

                Spacer(
                    modifier = Modifier.width(10.dp)
                )

                Text(
                    text = "Invalid email or password. Please try again.",
                    fontSize = 12.sp,
                    color = LockRed
                )
            }

            Spacer(
                modifier = Modifier.height(16.dp)
            )
        }

        LoginField(
            label = "Email",
            value = email,
            onValueChange = {
                email = it
                showError = false
            },
            placeholder = "alex@university.edu",
            icon = Icons.Outlined.Email,
            keyboardType = KeyboardType.Email,
            isError = showError
        )

        Spacer(
            modifier = Modifier.height(14.dp)
        )

        LoginField(
            label = "Password",
            value = password,
            onValueChange = {
                password = it
                showError = false
            },
            placeholder = "••••••••",
            icon = Icons.Outlined.Lock,
            keyboardType = KeyboardType.Password,
            isPassword = true,
            isError = showError
        )

        Spacer(
            modifier = Modifier.height(14.dp)
        )

        Text(
            text = "Forgot password?",
            modifier = Modifier.clickable {
                onForgotPassword()
            },
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = LockInk,
            textDecoration = TextDecoration.Underline
        )

        Spacer(
            modifier = Modifier.height(80.dp)
        )

        Button(
            onClick = {

                if (email.isBlank() || password.isBlank()) {

                    showError = true

                } else {

                    isLoading = true
                    showError = false

                    onLogin(
                        email.trim(),
                        password
                    ) { success ->

                        isLoading = false
                        showError = !success
                    }
                }
            },

            enabled = !isLoading,

            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),

            shape = CircleShape,

            colors = ButtonDefaults.buttonColors(
                containerColor = LockBrown,
                contentColor = Color.White,
                disabledContainerColor = LockBrown.copy(
                    alpha = 0.6f
                ),
                disabledContentColor = Color.White
            )
        ) {

            Text(
                text = if (isLoading) {
                    "Logging in..."
                } else {
                    "Log in"
                },
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(
                modifier = Modifier.width(8.dp)
            )

            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
        }

        Spacer(
            modifier = Modifier.height(14.dp)
        )

        Row(
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .clickable {
                    onCreateAccount()
                }
        ) {

            Text(
                text = "New here? ",
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = LockInk
            )

            Text(
                text = "Create an account",
                fontSize = 12.sp,
                fontWeight = FontWeight.ExtraBold,
                color = LockInk,
                textDecoration = TextDecoration.Underline
            )
        }

        Spacer(
            modifier = Modifier.height(8.dp)
        )
    }
}

@Composable
private fun LoginField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    icon: ImageVector,
    keyboardType: KeyboardType = KeyboardType.Text,
    isPassword: Boolean = false,
    isError: Boolean = false
) {

    Column {

        Text(
            text = label,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = LockInk
        )

        Spacer(
            modifier = Modifier.height(6.dp)
        )

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,

            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),

            placeholder = {
                Text(
                    text = placeholder,
                    color = LockMuted,
                    fontSize = 13.sp
                )
            },

            leadingIcon = {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = LockInk,
                    modifier = Modifier.size(18.dp)
                )
            },

            singleLine = true,

            shape = RoundedCornerShape(50),

            visualTransformation = if (isPassword) {
                PasswordVisualTransformation()
            } else {
                VisualTransformation.None
            },

            keyboardOptions = KeyboardOptions(
                keyboardType = keyboardType
            ),

            isError = isError,

            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedBorderColor = if (isError) {
                    LoginError
                } else {
                    LockBrown
                },
                unfocusedBorderColor = if (isError) {
                    LoginError
                } else {
                    LockBorder
                },
                focusedTextColor = LockInk,
                unfocusedTextColor = LockInk,
                cursorColor = LockInk
            )
        )
    }
}

@Preview(
    showBackground = true,
    widthDp = 360,
    heightDp = 740
)
@Composable
fun LoginScreenPreview() {

    LockinsafaltaTheme {

        LoginScreen(
            initialError = true
        )
    }
}