package com.example.lockin_safalta

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.example.lockin_safalta.ui.theme.LockinsafaltaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val controller = WindowCompat.getInsetsController(window, window.decorView)
        controller.hide(WindowInsetsCompat.Type.statusBars())
        controller.systemBarsBehavior =
            WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE

        setContent {
            LockinsafaltaTheme {
                WelcomeBody(
                    onGetStarted = {
                        startActivity(Intent(this@MainActivity, RegisterPage::class.java))
                    },
                    onHaveAccount = {
                        startActivity(Intent(this@MainActivity, LoginPage::class.java))
                    }
                )
            }
        }
    }
}

private val LockYellow = Color(0xFFF9D56E)
private val LockPink = Color(0xFFF4B8DB)
private val LockCream = Color(0xFFFCF3DF)
private val LockGreen = Color(0xFFA9BD7F)
private val LockBlue = Color(0xFFB9C9EE)
private val LockBlack = Color(0xFF111111)

@Composable
fun WelcomeBody(
    onGetStarted: () -> Unit = {},
    onHaveAccount: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LockYellow)
            .navigationBarsPadding()
            .padding(start = 16.dp, end = 16.dp, top = 24.dp, bottom = 12.dp)
    ) {

        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(LockBlack),
                contentAlignment = Alignment.Center
            ) {
                Text("🔒", fontSize = 15.sp)
            }
            Spacer(Modifier.width(8.dp))
            Text("LockIn", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = LockBlack)
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(340.dp)
        ) {
            InfoBubble(
                label = "Streak", value = "12 days",
                color = LockPink, shape = RoundedCornerShape(36.dp),
                width = 150.dp, height = 140.dp, rotation = -10f,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset(x = 8.dp, y = 24.dp)
            )
            InfoBubble(
                label = "Focus timer", value = "25:00",
                color = LockCream, shape = RoundedCornerShape(30.dp),
                width = 150.dp, height = 110.dp, rotation = 8f,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = (-4).dp, y = 20.dp)
            )
            InfoBubble(
                label = "Daily goal", value = "4h",
                color = LockGreen, shape = CircleShape,
                width = 112.dp, height = 112.dp, rotation = 0f,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset(x = 8.dp, y = 200.dp)
            )
            InfoBubble(
                label = "Study music", value = "Lo-fi",
                color = LockBlue, shape = CircleShape,
                width = 150.dp, height = 150.dp, rotation = 0f,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 0.dp, y = 150.dp)
            )
        }

        Spacer(Modifier.height(8.dp))

        Text(
            text = "Lock in.\nStudy smart.",
            fontSize = 36.sp,
            lineHeight = 40.sp,
            fontWeight = FontWeight.ExtraBold,
            color = LockBlack
        )
        Spacer(Modifier.height(10.dp))
        Text(
            text = "Track study sessions, build streaks and hit your daily goals.",
            fontSize = 14.sp,
            color = LockBlack,
            modifier = Modifier.fillMaxWidth(0.9f)
        )

        Spacer(Modifier.weight(1f))

        Button(
            onClick = onGetStarted,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(
                containerColor = LockBlack,
                contentColor = Color.White
            )
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text("Get started", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.width(8.dp))
                Text("→", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(Modifier.height(14.dp))

        Text(
            text = "I already have an account",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = LockBlack,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .clickable { onHaveAccount() }
        )
        Spacer(Modifier.height(8.dp))
    }
}

@Composable
private fun InfoBubble(
    label: String,
    value: String,
    color: Color,
    shape: Shape,
    width: Dp,
    height: Dp,
    rotation: Float,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(width, height)
            .rotate(rotation)
            .clip(shape)
            .background(color),
        contentAlignment = Alignment.CenterStart
    ) {
        Column(modifier = Modifier.padding(start = 18.dp, end = 8.dp)) {
            Text(label, fontSize = 12.sp, color = LockBlack)
            Text(value, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = LockBlack)
        }
    }
}

@Preview(showBackground = true, showSystemUi = false)
@Composable
fun WelcomePreview() {
    LockinsafaltaTheme {
        WelcomeBody()
    }
}