package com.example.lockinsoniya

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PhoneIphone
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val AdminBg = Color(0xFFF6F6FC)
private val AdminInk = Color(0xFF111111)
private val AdminMuted = Color(0xFF8A8A99)
private val AdminField = Color(0xFFF3F3FA)
private val AdminGreen = Color(0xFF16B97A)
private val AdminRed = Color(0xFFE5484D)
private val AdminCoral = Color(0xFFFF5A5F)
private val AdminYellow = Color(0xFFF9D76B)
private val AdminBlue = Color(0xFF3B82F6)
private val AdminDangerBg = Color(0xFFFFF1F1)
private val AdminDangerBorder = Color(0xFFFFC9C9)

@Composable
fun AdminSessionScreen(
    onBack: () -> Unit = {},
    onRevokeAll: () -> Unit = {},
    onLogout: () -> Unit = {},
    onSignOutAll: () -> Unit = {},
    onCancel: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AdminBg)
            .verticalScroll(rememberScrollState())
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 16.dp, vertical = 16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(Color.White)
                    .border(1.dp, Color(0xFFE6E6F0), CircleShape)
                    .clickable(onClick = onBack),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = AdminInk, modifier = Modifier.size(20.dp))
            }
            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Admin Session", fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = AdminInk)
                Text("Security & Authorization", fontSize = 11.sp, color = AdminMuted)
            }
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(Color(0xFFE6F8F0))
                    .border(1.dp, AdminGreen, RoundedCornerShape(50))
                    .padding(horizontal = 10.dp, vertical = 6.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(6.dp).clip(CircleShape).background(AdminGreen))
                    Spacer(Modifier.width(6.dp))
                    Text("SUPER ADMIN", fontSize = 9.sp, fontWeight = FontWeight.ExtraBold, color = AdminGreen)
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        Surface(shape = RoundedCornerShape(24.dp), color = Color.White, modifier = Modifier.fillMaxWidth()) {
            Box {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .offset(x = 36.dp, y = (-36).dp)
                        .size(110.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFFFF4D6))
                )
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box {
                            Box(
                                modifier = Modifier
                                    .size(56.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(AdminInk),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("AC", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = AdminYellow)
                            }
                            Box(
                                modifier = Modifier
                                    .align(Alignment.BottomEnd)
                                    .size(20.dp)
                                    .clip(CircleShape)
                                    .background(AdminYellow)
                                    .border(2.dp, Color.White, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Filled.WorkspacePremium, null, tint = AdminInk, modifier = Modifier.size(12.dp))
                            }
                        }
                        Spacer(Modifier.width(14.dp))
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("Alex Chen", fontSize = 17.sp, fontWeight = FontWeight.ExtraBold, color = AdminInk)
                                Spacer(Modifier.width(4.dp))
                                Icon(Icons.Filled.Verified, null, tint = AdminBlue, modifier = Modifier.size(16.dp))
                            }
                            Text("alex.chen@lockin.app", fontSize = 12.sp, color = AdminMuted)
                            Spacer(Modifier.height(6.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                RoleChip("Lead System Admin", AdminInk, AdminYellow)
                                RoleChip("LockIn Global", Color(0xFFEDEDF5), AdminMuted)
                            }
                        }
                    }

                    Spacer(Modifier.height(14.dp))
                    HorizontalDivider(color = Color(0xFFEDEDF5))
                    Spacer(Modifier.height(14.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        InfoTile("SESSION LENGTH", "4h 22m active", Modifier.weight(1f), Icons.Filled.Schedule)
                        InfoTile("ASSIGNED IP", "192.168.1.42 (US)", Modifier.weight(1f), null)
                    }
                }
            }
        }

        Spacer(Modifier.height(14.dp))

        Surface(shape = RoundedCornerShape(24.dp), color = Color.White, modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("ACTIVE DEVICES", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = AdminInk)
                    Spacer(Modifier.width(6.dp))
                    Box(
                        modifier = Modifier.size(18.dp).clip(CircleShape).background(AdminInk),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("2", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                    Spacer(Modifier.weight(1f))
                    Text(
                        "Revoke All",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = AdminRed,
                        modifier = Modifier.clickable(onClick = onRevokeAll)
                    )
                }
                Spacer(Modifier.height(12.dp))
                DeviceRow(
                    Icons.Filled.PhoneIphone, "iPhone 15 Pro Max",
                    "LockIn Admin iOS • San Francisco, US", true
                )
                Spacer(Modifier.height(8.dp))
                DeviceRow(
                    Icons.Filled.Computer, "MacBook Pro 16\"",
                    "Chrome • Last active 12m ago", false
                )
            }
        }

        Spacer(Modifier.height(14.dp))

        Surface(
            shape = RoundedCornerShape(28.dp),
            color = AdminDangerBg,
            border = BorderStroke(1.dp, AdminDangerBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 18.dp, vertical = 22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(52.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0xFFFFD9D9))
                        .border(1.dp, AdminDangerBorder, RoundedCornerShape(16.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.AutoMirrored.Filled.Logout, null, tint = AdminCoral, modifier = Modifier.size(26.dp))
                }

                Spacer(Modifier.height(14.dp))
                Text("End Admin Session?", fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = AdminInk)
                Spacer(Modifier.height(8.dp))
                Text(
                    buildAnnotatedString {
                        append("You are about to sign out of the ")
                        withStyle(SpanStyle(fontWeight = FontWeight.ExtraBold, color = AdminInk)) {
                            append("LockIn Admin Console")
                        }
                        append(". Any unsaved edits to user moderation, category tags, or motivational quotes will be discarded.")
                    },
                    fontSize = 12.sp,
                    lineHeight = 18.sp,
                    color = Color(0xFF5E5E6E),
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(14.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFFFFE3E3))
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Filled.Warning, null, tint = AdminRed, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(
                        "Requires re-authentication with 2FA authenticator.",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = AdminRed
                    )
                }

                Spacer(Modifier.height(14.dp))
                ActionButton(
                    text = "LOG OUT OF ADMIN CONSOLE",
                    icon = Icons.AutoMirrored.Filled.Logout,
                    container = AdminCoral,
                    content = Color.White,
                    onClick = onLogout
                )
                Spacer(Modifier.height(10.dp))
                ActionButton(
                    text = "Sign Out All Devices & Revoke Keys",
                    icon = Icons.Filled.Lock,
                    container = AdminInk,
                    content = Color.White,
                    iconTint = AdminYellow,
                    onClick = onSignOutAll
                )

                Spacer(Modifier.height(16.dp))
                Text(
                    "Cancel & Return to Dashboard",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF5E5E6E),
                    modifier = Modifier.clickable(onClick = onCancel)
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                buildAnnotatedString {
                    append("Audit log entry ")
                    withStyle(
                        SpanStyle(
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.Bold,
                            background = Color(0xFFEDEDF5),
                            color = AdminInk
                        )
                    ) { append(" AUTH_LOGOUT_SUPER ") }
                    append(" will be generated.")
                },
                fontSize = 10.sp,
                color = AdminMuted,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(2.dp))
            Text(
                "Last login was recorded today at 08:30 AM via FaceID.",
                fontSize = 10.sp,
                color = AdminMuted,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun RoleChip(text: String, container: Color, content: Color) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(6.dp))
            .background(container)
            .padding(horizontal = 8.dp, vertical = 3.dp)
    ) {
        Text(text, fontSize = 9.sp, fontWeight = FontWeight.Bold, color = content)
    }
}

@Composable
private fun InfoTile(label: String, value: String, modifier: Modifier, icon: ImageVector?) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(AdminField)
            .padding(12.dp)
    ) {
        Text(label, fontSize = 9.sp, fontWeight = FontWeight.Bold, color = AdminMuted)
        Spacer(Modifier.height(4.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (icon != null) {
                Icon(icon, null, tint = AdminGreen, modifier = Modifier.size(14.dp))
                Spacer(Modifier.width(4.dp))
            }
            Text(value, fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = AdminInk)
        }
    }
}

@Composable
private fun DeviceRow(icon: ImageVector, name: String, detail: String, isCurrent: Boolean) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(AdminField)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(34.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(Color.White)
                .border(1.dp, Color(0xFFE0E0EC), RoundedCornerShape(10.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, null, tint = AdminInk, modifier = Modifier.size(18.dp))
        }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(name, fontSize = 13.sp, fontWeight = FontWeight.ExtraBold, color = AdminInk)
                if (isCurrent) {
                    Spacer(Modifier.width(6.dp))
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(4.dp))
                            .background(Color(0xFFE6F8F0))
                            .padding(horizontal = 5.dp, vertical = 2.dp)
                    ) {
                        Text("THIS DEVICE", fontSize = 8.sp, fontWeight = FontWeight.ExtraBold, color = AdminGreen)
                    }
                }
            }
            Text(detail, fontSize = 10.sp, color = AdminMuted)
        }
        if (isCurrent) {
            Box(Modifier.size(8.dp).clip(CircleShape).background(AdminGreen))
        } else {
            Icon(Icons.Filled.Close, "Revoke device", tint = AdminMuted, modifier = Modifier.size(16.dp))
        }
    }
}

@Composable
private fun ActionButton(
    text: String,
    icon: ImageVector,
    container: Color,
    content: Color,
    iconTint: Color = content,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(container)
            .clickable(onClick = onClick),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, null, tint = iconTint, modifier = Modifier.size(16.dp))
        Spacer(Modifier.width(8.dp))
        Text(text, fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = content)
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 900)
@Composable
fun AdminSessionPreview() {
    AdminSessionScreen()
}