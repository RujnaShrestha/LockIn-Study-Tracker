package com.example.lockin_apekshya.view

import android.content.Intent
import android.os.Bundle
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import kotlinx.coroutines.delay
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lockin_apekshya.ui.theme.LockInTheme

class VerifyCodeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // the friend's ForgetPassword screen passes the typed email
        val email = intent.getStringExtra("email") ?: "your email"
        setContent {
            LockInTheme {
                VerifyCodeScreen(
                    email = email,
                    onVerifySuccess = {
                        val next = Intent(this@VerifyCodeActivity, ResetPasswordActivity::class.java)
                        startActivity(next)
                    },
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

@Composable
fun VerifyCodeScreen(
    email: String = "your email",
    onVerifySuccess: () -> Unit = {},
    onBackClick: () -> Unit = {},
    onLoginClick: () -> Unit = {}
) {
    var otpDigits by remember { mutableStateOf(listOf("", "", "", "", "")) }
    var message by remember { mutableStateOf("") }
    var secondsLeft by remember { mutableStateOf(300) } // 5 minutes
    var round by remember { mutableStateOf(0) }         // changes on resend
    val canResend = secondsLeft <= 270                  // after 30 seconds

    LaunchedEffect(round) {
        secondsLeft = 300
        while (secondsLeft > 0) {
            delay(1000)
            secondsLeft--
        }
    }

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
                VerifyCodeHeaderTopBar(onBackClick = onBackClick)

                // Mail Badge Icon
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = SoftBlue,
                    border = BorderStroke(1.dp, DarkEspresso),
                    modifier = Modifier.size(56.dp)
                ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                        Icon(
                            imageVector = Icons.Outlined.Email,
                            contentDescription = null,
                            tint = DarkEspresso,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                // Title & Subtitle
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "Check your\nemail",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkEspresso,
                        lineHeight = 34.sp
                    )

                    val annotatedSubtitle = buildAnnotatedString {
                        append("We sent a 5-digit code to ")
                        withStyle(style = SpanStyle(fontWeight = FontWeight.Bold, color = DarkEspresso)) {
                            append(email)
                        }
                        append(". Enter it below to continue.")
                    }

                    Text(
                        text = annotatedSubtitle,
                        fontSize = 13.sp,
                        color = TextGrey,
                        lineHeight = 18.sp
                    )
                }

                // 5-Digit OTP Code Box Input
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    otpDigits.forEachIndexed { index, digit ->
                        OutlinedTextField(
                            value = digit,
                            onValueChange = { typed ->
                                val last = typed.takeLast(1)
                                if (last.all { it.isDigit() }) {
                                    otpDigits = otpDigits.toMutableList().also { it[index] = last }
                                }
                            },
                            singleLine = true,
                            textStyle = TextStyle(
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = DarkEspresso,
                                textAlign = TextAlign.Center
                            ),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            shape = RoundedCornerShape(14.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = SoftYellow,
                                unfocusedContainerColor = Color.White,
                                focusedBorderColor = DarkEspresso,
                                unfocusedBorderColor = BorderGrey
                            ),
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                // Code Expiration Banner
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = SoftYellow,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Code expires in",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            color = DarkEspresso
                        )
                        Text(
                            text = String.format("%02d:%02d", secondsLeft / 60, secondsLeft % 60),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkEspresso
                        )
                    }
                }

                // Resend Code Link
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Didn't get it? ",
                        fontSize = 13.sp,
                        color = TextGrey
                    )
                    Text(
                        text = if (canResend) "Resend code" else "Resend code in ${secondsLeft - 270}s",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (canResend) DarkEspresso else TextGrey,
                        textDecoration = TextDecoration.Underline,
                        modifier = Modifier.clickable(enabled = canResend) {
                            otpDigits = listOf("", "", "", "", "")
                            message = ""
                            round++
                        }
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(message, color = DarkEspresso)

                // Primary Action Button: Verify code
                Surface(
                    onClick = {
                        if (secondsLeft == 0) message = "Code expired, tap Resend code"
                        else if (otpDigits.all { it.isNotEmpty() }) onVerifySuccess()
                        else message = "Enter all 5 digits"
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
                            text = "Verify code",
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
                    text = "Wrong email? ",
                    fontSize = 13.sp,
                    color = TextGrey
                )
                Text(
                    text = "Change it",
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

@Composable
private fun VerifyCodeHeaderTopBar(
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

@Preview(showBackground = true)
@Composable
fun VerifyCodeScreenPreview() {
    LockInTheme {
        VerifyCodeScreen()
    }
}