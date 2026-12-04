package com.example.lockin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// --- Custom Colors for this UI ---
val BgYellow = Color(0xFFFCD34D) // The main yellow background
val PinkBlob = Color(0xFFFBCFE8) // Top left pink shape
val BlueBlob = Color(0xFFBFDBFE) // Top right blue shape
val GreenBlob = Color(0xFFA7F3D0) // Bottom right green shape
val CreamBlob = Color(0xFFFEF3C7) // Bottom left cream shape
val DarkBtn = Color(0xFF1C1C1E) // The dark login button
val TextGrey = Color(0xFF6B7280)
val BorderGrey = Color(0xFFE5E7EB)
val WarningBg = Color(0xFFFEF3C7)
val WarningText = Color(0xFFB45309)

class AdminLoginActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AdminLoginBody()
        }
    }
}

@Composable
fun AdminLoginBody() {
    var email by remember { mutableStateOf("admin@lockin.app") }
    var password by remember { mutableStateOf("") }
    var isPasswordVisible by remember { mutableStateOf(false) }
    var rememberDevice by remember { mutableStateOf(true) }

    // Main Background container with shapes
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BgYellow)
    ) {
        // --- Decorative Background Blobs ---
        Box(
            modifier = Modifier
                .size(200.dp)
                .padding(top = 50.dp)
                .background(PinkBlob, CircleShape)
                .align(Alignment.TopStart)
                .padding(start = 20.dp, top = 40.dp)
        )
        Box(
            modifier = Modifier
                .size(150.dp)
                .background(BlueBlob, CircleShape)
                .align(Alignment.TopEnd)
                .padding(top = 60.dp)
        )
        Box(
            modifier = Modifier
                .size(150.dp)
                .background(GreenBlob, CircleShape)
                .align(Alignment.BottomEnd)
        )
        Box(
            modifier = Modifier
                .size(120.dp)
                .background(CreamBlob, CircleShape)
                .align(Alignment.BottomStart)
        )

        // --- Main Scrollable Content ---
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 20.dp)
        ) {

            // Top Header (Student App & Secure Node)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Student App Pill
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color.White.copy(alpha = 0.6f))
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("← Student App", fontSize = 12.sp, fontWeight = FontWeight.Medium)
                }

                // Secure Node Pill
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color.White.copy(alpha = 0.6f))
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("🟢 SECURE NODE", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color(0xFF065F46))
                }
            }

            Spacer(modifier = Modifier.height(30.dp))

            // White Card Container
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(32.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(24.dp)) {

                    // Card Header (Icon + Title + Version)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Logo Box
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(BgYellow),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("🔒", fontSize = 24.sp)
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("LockIn Admin", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                            Text("Central Workspace", fontSize = 12.sp, color = TextGrey)
                        }
                        // Version Pill
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color(0xFFF3F4F6))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text("v2.4", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = TextGrey)
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        "Sign in to access admin console & workspace controls.",
                        fontSize = 13.sp,
                        color = TextGrey,
                        lineHeight = 18.sp
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // Warning Box
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(WarningBg)
                            .border(1.dp, WarningBg, RoundedCornerShape(12.dp))
                            .padding(12.dp)
                    ) {
                        Text(
                            "⚠️ Secondary MFA challenge required for roles level 3 and higher.",
                            fontSize = 11.sp,
                            color = WarningText,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Email Input
                    Text("Admin Email / Handle", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        placeholder = { Text("admin@lockin.app", color = Color.Gray, fontSize = 14.sp) },
                        leadingIcon = { Text("✉️", modifier = Modifier.padding(start = 12.dp)) },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedContainerColor = Color.White,
                            focusedContainerColor = Color.White,
                            unfocusedBorderColor = BorderGrey,
                            focusedBorderColor = DarkBtn
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Password Input
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Password", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                        Text("Recovery key?", fontSize = 11.sp, color = TextGrey)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        placeholder = { Text("••••••••••••", color = Color.Gray, fontSize = 14.sp) },
                        leadingIcon = { Text("🔒", modifier = Modifier.padding(start = 12.dp)) },
                        trailingIcon = {
                            IconButton(onClick = { isPasswordVisible = !isPasswordVisible }) {
                                Text(if (isPasswordVisible) "👁️" else "🙈", fontSize = 16.sp)
                            }
                        },
                        visualTransformation = if (isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedContainerColor = Color.White,
                            focusedContainerColor = Color.White,
                            unfocusedBorderColor = BorderGrey,
                            focusedBorderColor = DarkBtn
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Remember Device Checkbox
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.clickable { rememberDevice = !rememberDevice }
                    ) {
                        Box(
                            modifier = Modifier
                                .size(20.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(if (rememberDevice) DarkBtn else Color.Transparent)
                                .border(1.dp, if (rememberDevice) DarkBtn else BorderGrey, RoundedCornerShape(4.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            if (rememberDevice) Text("✓", color = Color.White, fontSize = 12.sp)
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Remember this device (30d)", fontSize = 12.sp, color = TextGrey)
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Login Button
                    Button(
                        onClick = { /* Handle Login */ },
                        colors = ButtonDefaults.buttonColors(containerColor = DarkBtn),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text("Sign In as Administrator", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("→", fontSize = 16.sp)
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Footer Text inside card
                    Text(
                        "🔒 256-bit encrypted authentication • Staff only",
                        fontSize = 11.sp,
                        color = TextGrey,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            // Bottom Footer
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("← Return to Student App", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                Spacer(modifier = Modifier.height(4.dp))
                Text("LockIn Education • Workspace Authorization", fontSize = 10.sp, color = Color.Black.copy(alpha = 0.6f))
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AdminLoginPreview() {
    AdminLoginBody()
}