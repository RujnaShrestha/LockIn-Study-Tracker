package com.example.lockin_safalta

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.util.Patterns
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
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
import com.example.lockin_safalta.ui.theme.LockinsafaltaTheme
import com.example.lockin_safalta.viewmodel.UserViewModel

private val CreamBackground = Color(0xFFFBF3E0)
private val FieldBorder = Color(0xFFE8E0CC)
private val HintGray = Color(0xFF6B6B76)
private val Ink = Color(0xFF111111)
private val ErrorCoral = Color(0xFFF2706B)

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
    var isAdmin by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    val context = LocalContext.current

    val userViewModel = remember { lazy { UserViewModel() } }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground)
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
                tint = Ink,
                modifier = Modifier.size(18.dp)
            )
        }

        Spacer(Modifier.height(20.dp))

        Text(
            text = "Create your\naccount",
            fontSize = 30.sp,
            lineHeight = 34.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Ink
        )

        Spacer(Modifier.height(10.dp))

        Text(
            text = "Valid name, email and password are required.",
            fontSize = 13.sp,
            color = HintGray
        )

        Spacer(Modifier.height(16.dp))


        RoleToggle(
            isAdmin = isAdmin,
            onRoleChange = {
                isAdmin = it
                errorMessage = null
            }
        )

        Spacer(Modifier.height(16.dp))

        LabeledField(
            label = "Full name",
            value = fullName,
            onValueChange = {
                fullName = it
                errorMessage = null
            },
            placeholder = "Alex Rivera",
            icon = Icons.Filled.Person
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
            icon = Icons.Filled.Email,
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
            icon = Icons.Filled.Lock,
            keyboardType = KeyboardType.Password,
            isPassword = true
        )

        errorMessage?.let { message ->
            Spacer(Modifier.height(12.dp))
            Text(
                text = message,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = ErrorCoral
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
                    password.length < 6 -> "Password must be at least 6 characters."
                    else -> null
                }
                errorMessage = problem
                if (problem == null) {
                    val role = if (isAdmin) "admin" else "user"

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
                .height(56.dp),
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(
                containerColor = Ink,
                contentColor = Color.White
            )
        ) {
            Text("Sign up", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.width(8.dp))
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
        }

        Spacer(Modifier.height(12.dp))

        Text(
            text = "Already a member? Log in",
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .clickable { onLoginClick() },
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = Ink
        )

        Spacer(Modifier.height(8.dp))
    }
}

@Composable
private fun RoleToggle(
    isAdmin: Boolean,
    onRoleChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
            .clip(RoundedCornerShape(50))
            .background(Color.White)
            .padding(4.dp)
    ) {
        RoleOption(
            text = "User",
            selected = !isAdmin,
            modifier = Modifier.weight(1f),
            onClick = { onRoleChange(false) }
        )
        RoleOption(
            text = "Admin",
            selected = isAdmin,
            modifier = Modifier.weight(1f),
            onClick = { onRoleChange(true) }
        )
    }
}

@Composable
private fun RoleOption(
    text: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .clip(RoundedCornerShape(50))
            .background(if (selected) Ink else Color.Transparent)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = if (selected) Color.White else Ink
        )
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
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            color = Ink
        )
        Spacer(Modifier.height(6.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            placeholder = { Text(placeholder, color = HintGray, fontSize = 14.sp) },
            leadingIcon = {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = HintGray,
                    modifier = Modifier.size(20.dp)
                )
            },
            singleLine = true,
            shape = RoundedCornerShape(20.dp),
            visualTransformation = if (isPassword) PasswordVisualTransformation() else VisualTransformation.None,
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedBorderColor = Ink,
                unfocusedBorderColor = FieldBorder,
                cursorColor = Ink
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