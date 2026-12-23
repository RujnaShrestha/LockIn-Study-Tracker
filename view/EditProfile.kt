package com.example.lockin.view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import com.example.lockin.R
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LocalMinimumInteractiveComponentSize
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lockin.ui.theme.Blue
import com.example.lockin.ui.theme.Butter
import com.example.lockin.ui.theme.CardBorder
import com.example.lockin.ui.theme.Chocopie
import com.example.lockin.ui.theme.CreamLight
import com.example.lockin.ui.theme.LockInTheme

class EditProfile : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LockInTheme {
                EditProfileBody(onBack = { finish() })
            }
        }
    }
}

@Composable
fun EditProfileBody(
    onBack: () -> Unit = {},
    onChangePhoto: () -> Unit = {},
    onSave: () -> Unit = {},
    onLogout: () -> Unit = {}
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var university by remember { mutableStateOf("") }
    var goal by remember { mutableStateOf("") }

    CompositionLocalProvider(LocalMinimumInteractiveComponentSize provides Dp.Unspecified) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = CreamLight)
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(modifier = Modifier.height(48.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 10.dp)
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.size(50.dp).border(1.dp, CardBorder, CircleShape),
                    colors = IconButtonDefaults.iconButtonColors(containerColor = Color.White, contentColor = Chocopie)
                ) {
                    Icon(
                        painterResource(id = R.drawable.baseline_arrow_back_ios_24),
                        contentDescription = "Back",
                        modifier = Modifier.size(23.dp).padding(start = 4.dp)
                    )
                }
                Text(
                    "Edit profile",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = Chocopie,
                    modifier = Modifier.weight(1f).padding(start = 14.dp)
                )
            }

            Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier.size(110.dp).clip(CircleShape).background(Butter)
                        .border(2.dp, Chocopie, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text("S", fontSize = 44.sp, fontWeight = FontWeight.Bold, color = Chocopie)
                }
                TextButton(
                    onClick = onChangePhoto,
                    modifier = Modifier.padding(top = 12.dp).height(34.dp),
                    shape = RoundedCornerShape(20.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    colors = ButtonDefaults.textButtonColors(containerColor = Blue, contentColor = Chocopie)
                ) {
                    Text("Change photo", fontSize = 13.sp, fontWeight = FontWeight.Medium)
                }
            }

            ProfileField("Full name", name, { name = it }, "Suzie Martinez", R.drawable.outline_person_24)
            ProfileField("Email", email, { email = it }, "Suzie@university.edu", R.drawable.outline_email_24)
            ProfileField("University", university, { university = it }, "Softwarica College", R.drawable.baseline_bookmark_border_24)
            ProfileField("Daily goal", goal, { goal = it }, "6 hours", R.drawable.baseline_track_changes_24)

            ElevatedButton(
                onClick = onSave,
                modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 28.dp).height(54.dp),
                shape = RoundedCornerShape(27.dp),
                colors = ButtonDefaults.elevatedButtonColors(containerColor = Chocopie, contentColor = Color.White)
            ) {
                Text("Save changes", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            }

            TextButton(
                onClick = onLogout,
                modifier = Modifier.align(Alignment.CenterHorizontally).padding(top = 8.dp, bottom = 24.dp),
                colors = ButtonDefaults.textButtonColors(contentColor = Chocopie)
            ) {
                Icon(
                    painterResource(id = R.drawable.baseline_logout_24),
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Text("Log out", fontSize = 15.sp, fontWeight = FontWeight.Medium, modifier = Modifier.padding(start = 8.dp))
            }
        }
    }
}

@Composable
fun ProfileField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    icon: Int
) {
    Text(
        label,
        fontSize = 14.sp,
        fontWeight = FontWeight.Medium,
        color = Chocopie,
        modifier = Modifier.padding(start = 20.dp, top = 16.dp, bottom = 8.dp)
    )
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholder) },
        leadingIcon = {
            Icon(painterResource(id = icon), contentDescription = null, tint = Chocopie)
        },
        singleLine = true,
        shape = RoundedCornerShape(18.dp),
        colors = TextFieldDefaults.colors(
            unfocusedContainerColor = Color.White,
            focusedContainerColor = Color.White,
            focusedIndicatorColor = Chocopie,
            unfocusedIndicatorColor = CardBorder,
            focusedTextColor = Chocopie,
            unfocusedTextColor = Chocopie,
            cursorColor = Chocopie
        ),
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp)
    )
}

@Preview
@Composable
fun EditProfilePreview() {
    EditProfileBody()
}