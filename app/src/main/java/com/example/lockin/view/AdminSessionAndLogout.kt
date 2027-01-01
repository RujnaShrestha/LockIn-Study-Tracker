package com.example.lockinsoniya.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val AdminBg = Color(0xFFFAF9F4)
private val AdminDark = Color(0xFF453030)
private val AdminText = Color(0xFF2B1D1D)
private val AdminMuted = Color(0xFF6F5F5F)
private val AdminRed = Color(0xFFBA1A1A)
private val AdminTile = Color(0xFFF6EEEC)
private val AdminBorder = Color(0xFFE8E2DE)
private val AdminYellow = Color(0xFFFFEFB8)
private val AdminBlue = Color(0xFFC9DEEB)
private val AdminPink = Color(0xFFFFDAD6)

@Composable
fun AdminSessionAndLogoutScreen(
    onBack: () -> Unit = {},
    onRevokeAll: () -> Unit = {},
    onRemoveDevice: () -> Unit = {},
    onLogout: () -> Unit = {},
    onSignOutAll: () -> Unit = {},
    onCancel: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AdminBg)
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        AdminHeader(onBack)
        AdminProfileCard()
        AdminDevicesCard(onRevokeAll, onRemoveDevice)
        AdminLogoutCard(onLogout, onSignOutAll, onCancel)
    }
}

@Composable
private fun AdminHeader(onBack: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(Color.White)
                .border(1.dp, AdminBorder, CircleShape)
                .clickable(onClickLabel = "Back", onClick = onBack),
            contentAlignment = Alignment.Center
        ) {
            Text("‹", fontSize = 24.sp, color = AdminText)
        }

        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Admin Session", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = AdminText)
            Text("Security & Authorization", fontSize = 12.sp, color = AdminMuted)
        }

        AdminBadge("SUPER ADMIN", AdminYellow)
    }
}

@Composable
private fun AdminProfileCard() {
    AdminCard {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .background(AdminDark),
                contentAlignment = Alignment.Center

            ) {
                Text("AC", color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.width(12.dp))
            Column {
                Text("Alex Chen", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = AdminText)
                Text("alex.chen@lockin.app", fontSize = 12.sp, color = AdminMuted)
                Spacer(Modifier.height(4.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    AdminBadge("Lead System Admin", AdminYellow)
                    AdminBadge("LockIn Global", AdminBlue)
                }

            }
        }

        Spacer(Modifier.height(14.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            AdminInfoTile("SESSION LENGTH", "4h 22m active", Modifier.weight(1f))
            AdminInfoTile("ASSIGNED IP", "192.168.1.42", Modifier.weight(1f), FontFamily.Monospace)
        }
    }
}

@Composable
private fun AdminDevicesCard(onRevokeAll: () -> Unit, onRemoveDevice: () -> Unit) {
    AdminCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("ACTIVE DEVICES · 2", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = AdminText)
            Text(
                "Revoke All",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = AdminRed,
                modifier = Modifier.clickable(onClick = onRevokeAll)
            )
        }

        Spacer(Modifier.height(10.dp))

        AdminDeviceRow(
            name = "iPhone 15 Pro Max",
            detail = "LockIn Admin iOS · San Francisco",
            isCurrent = true
        )
        Spacer(Modifier.height(8.dp))
        AdminDeviceRow(
            name = "MacBook Pro 16\"",
            detail = "Chrome · Last active 12m ago",
            onRemove = onRemoveDevice
        )
    }
}

@Composable
private fun AdminDeviceRow(
    name: String,
    detail: String,
    isCurrent: Boolean = false,
    onRemove: (() -> Unit)? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(AdminTile, RoundedCornerShape(4.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(name, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = AdminText)
                if (isCurrent) {
                    Spacer(Modifier.width(6.dp))
                    AdminBadge("THIS DEVICE", AdminBlue)
                }
            }
            Text(detail, fontSize = 12.sp, color = AdminMuted)
        }
        if (onRemove != null) {
            Text(
                "✕",
                fontSize = 16.sp,
                color = AdminText,
                modifier = Modifier
                    .clickable(onClickLabel = "Remove device", onClick = onRemove)
                    .padding(8.dp)
            )
        }
    }
}

@Composable
private fun AdminLogoutCard(
    onLogout: () -> Unit,
    onSignOutAll: () -> Unit,
    onCancel: () -> Unit
) {
    AdminCard(borderColor = AdminRed) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .background(AdminPink),
                contentAlignment = Alignment.Center
            ) {
                Text("⇥", fontSize = 22.sp, color = AdminText)
            }
            Spacer(Modifier.height(12.dp))
            Text("End Admin Session?", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = AdminText)
            Spacer(Modifier.height(4.dp))
            Text(
                "You are about to sign out of the LockIn Admin Console. " +
                        "Requires re-authentication with 2FA authenticator.",
                fontSize = 12.sp,
                lineHeight = 16.sp,
                color = AdminMuted,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(14.dp))
            AdminButton("LOG OUT OF ADMIN CONSOLE", AdminRed, onLogout)
            Spacer(Modifier.height(8.dp))
            AdminButton("Sign Out All Devices & Revoke Keys", AdminDark, onSignOutAll)
            Spacer(Modifier.height(8.dp))
            Text(
                "Cancel & Return to Dashboard",
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = AdminMuted,
                modifier = Modifier
                    .clickable(onClick = onCancel)
                    .padding(6.dp)
            )
        }
    }
}

@Composable
private fun AdminCard(
    borderColor: Color = AdminBorder,
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = Color.White,
        border = BorderStroke(1.dp, borderColor)
    ) {
        Column(modifier = Modifier.padding(16.dp), content = content)
    }
}

@Composable
private fun AdminBadge(text: String, color: Color) {
    Text(
        text = text,
        fontSize = 10.sp,
        lineHeight = 14.sp,
        fontWeight = FontWeight.Bold,
        color = AdminText,
        modifier = Modifier
            .background(color, RoundedCornerShape(50))
            .padding(horizontal = 8.dp, vertical = 3.dp)
    )
}

@Composable
private fun AdminInfoTile(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    valueFont: FontFamily = FontFamily.Default
) {
    Column(
        modifier = modifier
            .background(AdminTile, RoundedCornerShape(4.dp))
            .padding(12.dp)
    ) {
        Text(label, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = AdminMuted)
        Text(
            value,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            fontFamily = valueFont,
            color = AdminText
        )
    }
}

@Composable
private fun AdminButton(text: String, color: Color, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(44.dp),
        colors = ButtonDefaults.buttonColors(containerColor = color, contentColor = Color.White)
    ) {
        Text(text, fontSize = 12.sp, fontWeight = FontWeight.Bold)
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 750)
@Composable
fun AdminSessionAndLogoutPreview() {
    AdminSessionAndLogoutScreen()
}