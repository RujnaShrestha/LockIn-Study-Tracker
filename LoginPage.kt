
package com.example.lockin_safalta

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lockin_safalta.ui.theme.LockinsafaltaTheme
import com.example.lockin_safalta.viewmodel.UserViewModel


private val LoginPinkBackground = Color(0xFFF5B8DC)
private val LoginErrorCoral = Color(0xFFF2706B)
private val LoginHintGray = Color(0xFF6B6B76)
private val LoginInk = Color(0xFF111111)

class LoginPage : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            LockinsafaltaTheme {
                val userViewModel: UserViewModel = viewModel()

                LoginScreen(
                    onBack = { finish() },

                    onLogin = { email, password, isAdmin ->
                        userViewModel.login(email, password) { success, message ->

                            if (success) {
                                Toast.makeText(
                                    this@LoginPage,
                                    message,
                                    Toast.LENGTH_SHORT
                                ).show()

                                if (isAdmin) {
                                    startActivity(
                                        Intent(
                                            this@LoginPage,
                                            MotivationAndFocusPage::class.java
                                        )
                                    )
                                } else {
                                    // TODO: Navigate to User Home Page
                                    Toast.makeText(
                                        this@LoginPage,
                                        "User login successful. Home page not added yet.",
                                        Toast.LENGTH_LONG
                                    ).show()
                                }

                                finish()
                            } else {
                                Toast.makeText(
                                    this@LoginPage,
                                    message,
                                    Toast.LENGTH_LONG
                                ).show()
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
    onLogin: (String, String, Boolean) -> Unit = { _, _, _ -> },
    onForgotPassword: () -> Unit = {},
    onCreateAccount: () -> Unit = {},
    initialError: Boolean = false
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showError by remember { mutableStateOf(initialError) }
    var isAdmin by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LoginPinkBackground)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 16.dp, vertical = 16.dp)
    ) {

        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(Color.White)
                .clickable { onBack() },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                tint = LoginInk,
                modifier = Modifier.size(18.dp)
            )
        }

        Spacer(Modifier.height(20.dp))

        Text(
            text = "Welcome\nback",
            fontSize = 30.sp,
            lineHeight = 34.sp,
            fontWeight = FontWeight.ExtraBold,
            color = LoginInk
        )

        Spacer(Modifier.height(16.dp))

        if (showError) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color.White)
                    .border(
                        1.5.dp,
                        LoginErrorCoral,
                        RoundedCornerShape(20.dp)
                    )
                    .padding(horizontal = 14.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Filled.Info,
                    contentDescription = null,
                    tint = LoginErrorCoral,
                    modifier = Modifier.size(20.dp)
                )

                Spacer(Modifier.width(10.dp))

                Text(
                    text = "Invalid email or password. Please try again.",
                    fontSize = 13.sp,
                    color = LoginInk
                )
            }

            Spacer(Modifier.height(16.dp))
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(50))
                .background(Color.White)
                .padding(4.dp)
        ) {
            RoleTab(
                text = "User",
                selected = !isAdmin,
                onClick = {
                    isAdmin = false
                    showError = false
                },
                modifier = Modifier.weight(1f)
            )

            RoleTab(
                text = "Admin",
                selected = isAdmin,
                onClick = {
                    isAdmin = true
                    showError = false
                },
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(Modifier.height(16.dp))

        LoginField(
            label = "Email",
            value = email,
            onValueChange = {
                email = it
                showError = false
            },
            placeholder = "alex@university.edu",
            icon = Icons.Filled.Email,
            keyboardType = KeyboardType.Email,
            isError = showError
        )

        Spacer(Modifier.height(14.dp))

        LoginField(
            label = "Password",
            value = password,
            onValueChange = {
                password = it
                showError = false
            },
            placeholder = "••••••••",
            icon = Icons.Filled.Lock,
            keyboardType = KeyboardType.Password,
            isPassword = true,
            isError = showError
        )

        Spacer(Modifier.height(14.dp))

        Text(
            text = "Forgot password?",
            modifier = Modifier.clickable {
                onForgotPassword()
            },
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            color = LoginInk
        )

        Spacer(Modifier.weight(1f))

        Button(
            onClick = {
                if (email.isBlank() || password.isBlank()) {
                    showError = true
                } else {
                    isLoading = true
                    showError = false

                    onLogin(email.trim(), password, isAdmin)

                    isLoading = false
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(
                containerColor = LoginInk,
                contentColor = Color.White
            )
        ) {
            Text(
                text = if (isLoading) "Logging in..." else "Log in",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(Modifier.width(8.dp))

            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
        }

        Spacer(Modifier.height(12.dp))

        Text(
            text = "New here? Create an account",
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .clickable { onCreateAccount() },
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = LoginInk
        )

        Spacer(Modifier.height(8.dp))
    }
}

@Composable
private fun RoleTab(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(40.dp)
            .clip(RoundedCornerShape(50))
            .background(if (selected) LoginInk else Color.Transparent)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = if (selected) Color.White else LoginInk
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
    val borderColor = if (isError) LoginErrorCoral else Color.Transparent

    Column {
        Text(
            text = label,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            color = LoginInk
        )

        Spacer(Modifier.height(6.dp))

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            placeholder = {
                Text(
                    placeholder,
                    color = LoginHintGray,
                    fontSize = 14.sp
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = LoginHintGray,
                    modifier = Modifier.size(20.dp)
                )
            },
            singleLine = true,
            shape = RoundedCornerShape(20.dp),
            visualTransformation = if (isPassword) {
                PasswordVisualTransformation()
            } else {
                VisualTransformation.None
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = keyboardType
            ),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedBorderColor = if (isError) LoginErrorCoral else LoginInk,
                unfocusedBorderColor = borderColor,
                cursorColor = LoginInk
            )
        )
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 740)
@Composable
fun LoginScreenPreview() {
    LockinsafaltaTheme {
        LoginScreen(initialError = true)
    }
}
