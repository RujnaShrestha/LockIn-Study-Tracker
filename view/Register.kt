package com.example.lockin_safalta.view

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.util.Patterns
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lockin_safalta.utils.AdminCredentials
import com.example.lockin_safalta.ui.theme.LockBg
import com.example.lockin_safalta.ui.theme.LockBorder
import com.example.lockin_safalta.ui.theme.LockBrown
import com.example.lockin_safalta.ui.theme.LockInk
import com.example.lockin_safalta.ui.theme.LockMuted
import com.example.lockin_safalta.ui.theme.LockinsafaltaTheme
import com.example.lockin_safalta.viewmodel.UserViewModel


private val ErrorRed = Color(0xFFB3261E)

class RegisterPage : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LockinsafaltaTheme {
                RegisterScreen(
                    onBack = { finish() },

                    onSignUp = { _, _, _, _ ->
                        startActivity(Intent(this@RegisterPage, LoginPage::class.java))
                        finish()
                    },
                    onLoginClick = {
                        startActivity(Intent(this@RegisterPage, LoginPage::class.java))
                    }
                )
            }
        }
    }
}

@Composable
fun RegisterScreen(
    onBack: () -> Unit = {},
    onSignUp: (String, String, String, String) -> Unit = { _, _, _, _ -> },
    onLoginClick: () -> Unit = {}
) {
    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    val context = LocalContext.current

    val userViewModel = remember { lazy { UserViewModel() } }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LockBg)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 20.dp, vertical = 16.dp)
    ) {

        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(Color.White)
                .border(1.dp, LockBorder, CircleShape)
                .clickable { onBack() },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Filled.ChevronLeft,
                contentDescription = "Back",
                tint = LockInk,
                modifier = Modifier.size(22.dp)
            )
        }

        Spacer(Modifier.height(20.dp))

        Text(
            text = "Create your account",
            fontSize = 26.sp,
            lineHeight = 30.sp,
            fontWeight = FontWeight.ExtraBold,
            color = LockInk
        )

        Spacer(Modifier.height(8.dp))

        Text(
            text = "Valid name, email and password are required.",
            fontSize = 12.sp,
            color = LockMuted
        )

        Spacer(Modifier.height(20.dp))

        LabeledField(
            label = "Full name",
            value = fullName,
            onValueChange = {
                fullName = it
                errorMessage = null
            },
            placeholder = "Alex Rivera",
            icon = Icons.Outlined.Person
        )

        Spacer(Modifier.height(14.dp))

        LabeledField(
            label = "Email",
            value = email,
            onValueChange = {
                email = it
                errorMessage = null
            },
            placeholder = "alex@university.edu",
            icon = Icons.Outlined.Email,
            keyboardType = KeyboardType.Email
        )

        Spacer(Modifier.height(14.dp))

        LabeledField(
            label = "Password",
            value = password,
            onValueChange = {
                password = it
                errorMessage = null
            },
            placeholder = "••••••••",
            icon = Icons.Outlined.Lock,
            keyboardType = KeyboardType.Password,
            isPassword = true
        )

        errorMessage?.let { message ->
            Spacer(Modifier.height(12.dp))
            Text(
                text = message,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = ErrorRed
            )
        }

        Spacer(Modifier.weight(1f))
        Spacer(Modifier.height(16.dp))

        Button(
            onClick = {
                val problem = when {
                    fullName.isBlank() -> "Please enter your full name."
                    !Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches() ->
                        "Please enter a valid email address."
                    // Admin email is reserved: nobody can register it as a normal user
                    email.trim().equals(AdminCredentials.EMAIL, ignoreCase = true) ->
                        "This email is reserved. Please use another email."
                    password.length < 6 -> "Password must be at least 6 characters."
                    else -> null
                }
                errorMessage = problem
                if (problem == null) {
                    val role = "user"

                    userViewModel.value.signUp(
                        fullName.trim(),
                        email.trim(),
                        password,
                        role
                    ) { success, message ->
                        if (success) {
                            Toast.makeText(
                                context,
                                "Account created! Please log in.",
                                Toast.LENGTH_SHORT
                            ).show()
                            onSignUp(fullName.trim(), email.trim(), password, role)
                        } else {
                            Log.d("SIGNUP", message)
                            errorMessage = message
                        }
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(
                containerColor = LockBrown,
                contentColor = Color.White
            )
        ) {
            Text("Sign up", fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.width(8.dp))
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
        }

        Spacer(Modifier.height(14.dp))

        Row(
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .clickable { onLoginClick() }
        ) {
            Text(
                text = "Already a member? ",
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = LockInk
            )
            Text(
                text = "Log in",
                fontSize = 12.sp,
                fontWeight = FontWeight.ExtraBold,
                color = LockInk
            )
        }

        Spacer(Modifier.height(8.dp))
    }
}

@Composable
private fun LabeledField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    icon: ImageVector,
    keyboardType: KeyboardType = KeyboardType.Text,
    isPassword: Boolean = false
) {
    Column {
        Text(
            text = label,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = LockInk
        )
        Spacer(Modifier.height(6.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            placeholder = { Text(placeholder, color = LockMuted, fontSize = 13.sp) },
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
            visualTransformation = if (isPassword) PasswordVisualTransformation() else VisualTransformation.None,
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedBorderColor = LockBrown,
                unfocusedBorderColor = LockBorder,
                focusedTextColor = LockInk,
                unfocusedTextColor = LockInk,
                cursorColor = LockInk
            )
        )
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 740)
@Composable
fun RegisterScreenPreview() {
    LockinsafaltaTheme {
        RegisterScreen()
    }
}