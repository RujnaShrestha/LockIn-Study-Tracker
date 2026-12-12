package com.example.lockin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lockin.ui.theme.LockInTheme

class EditProfile : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LockInTheme {
                EditProfileBody()
            }
        }
    }
}

@Composable
fun EditProfileBody() {
    var name by remember() { mutableStateOf("") }
    var email by remember() { mutableStateOf("") }
    var university by remember() { mutableStateOf("") }
    var goal by remember() { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().background(color = Color(0xFFF7D774))) {
        Spacer(modifier = Modifier.height(48.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 10.dp,)
        ) {
            Box(
                modifier = Modifier.size(50.dp).clip(shape = CircleShape)
                    .background(color = Color.White),
                contentAlignment = Alignment.Center,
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
                color = Color.Black,
                modifier = Modifier.weight(1f).padding(start = 14.dp)
            )
        }

        Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(modifier = Modifier.size(110.dp).clip(shape = CircleShape).background(color = Color(0xFFE8B4B8)), contentAlignment = Alignment.Center) {
                Text("S", fontSize = 44.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            }
            Box(modifier = Modifier.padding(top = 12.dp).clip(shape = RoundedCornerShape(20.dp)).background(color = Color(0xFFFBF1D9)).padding(horizontal = 16.dp, vertical = 8.dp)) {
                Text("Change photo", fontSize = 13.sp, fontWeight = FontWeight.Medium, color = Color.Black)
            }
        }

        Text("Full name", fontSize = 14.sp, fontWeight = FontWeight.Medium, color = Color.Black, modifier = Modifier.padding(start = 20.dp, top = 16.dp, bottom = 8.dp))
        OutlinedTextField(
            value = name,
            onValueChange = {
                name = it
            },
            placeholder = {
                Text("Suzie Martinez")
            },
            leadingIcon = {
                Icon(painterResource(id = R.drawable.outline_person_24), contentDescription = null, tint = Color.Gray)
            },
            singleLine = true,
            shape = RoundedCornerShape(18.dp),
            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = Color.White,
                focusedContainerColor = Color.White,
                focusedIndicatorColor = Color.Black,
                unfocusedIndicatorColor = Color.Transparent
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
        )

        Text("Email", fontSize = 14.sp, fontWeight = FontWeight.Medium, color = Color.Black, modifier = Modifier.padding(start = 20.dp, top = 16.dp, bottom = 8.dp))
        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
            },
            placeholder = {
                Text("Suzie@university.edu")
            },
            leadingIcon = {
                Icon(painterResource(id = R.drawable.outline_email_24), contentDescription = null, tint = Color.Gray)
            },
            singleLine = true,
            shape = RoundedCornerShape(18.dp),
            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = Color.White,
                focusedContainerColor = Color.White,
                focusedIndicatorColor = Color.Black,
                unfocusedIndicatorColor = Color.Transparent
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
        )

        Text("University", fontSize = 14.sp, fontWeight = FontWeight.Medium, color = Color.Black, modifier = Modifier.padding(start = 20.dp, top = 16.dp, bottom = 8.dp))
        OutlinedTextField(
            value = university,
            onValueChange = {
                university = it
            },
            placeholder = {
                Text("Softwarica College")
            },
            leadingIcon = {
                Icon(painterResource(id = R.drawable.baseline_bookmark_border_24), contentDescription = null, tint = Color.Gray)
            },
            singleLine = true,
            shape = RoundedCornerShape(18.dp),
            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = Color.White,
                focusedContainerColor = Color.White,
                focusedIndicatorColor = Color.Black,
                unfocusedIndicatorColor = Color.Transparent
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
        )

        Text("Daily goal", fontSize = 14.sp, fontWeight = FontWeight.Medium, color = Color.Black, modifier = Modifier.padding(start = 20.dp, top = 16.dp, bottom = 8.dp))
        OutlinedTextField(
            value = goal,
            onValueChange = {
                goal = it
            },
            placeholder = {
                Text("6 hours")
            },
            leadingIcon = {
                Icon(painterResource(id = R.drawable.baseline_track_changes_24), contentDescription = null, tint = Color.Gray)
            },
            singleLine = true,
            shape = RoundedCornerShape(18.dp),
            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = Color.White,
                focusedContainerColor = Color.White,
                focusedIndicatorColor = Color.Black,
                unfocusedIndicatorColor = Color.Transparent
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 28.dp).height(54.dp)
                .clip(shape = RoundedCornerShape(27.dp)).background(color = Color.Black),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Save changes", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(painterResource(id = R.drawable.baseline_logout_24), contentDescription = null, tint = Color.Black, modifier = Modifier.size(18.dp))
            Text("Log out", fontSize = 15.sp, fontWeight = FontWeight.Medium, color = Color.Black, modifier = Modifier.padding(start = 8.dp))
        }
    }
}

@Preview
@Composable
fun EditProfilePreview(){
    EditProfileBody()
}
