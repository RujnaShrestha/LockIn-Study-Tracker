package com.example.lockin_safalta.view

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.example.lockin_safalta.ui.theme.*

class WelcomePage : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        val controller = WindowCompat.getInsetsController(
            window,
            window.decorView
        )

        controller.hide(
            WindowInsetsCompat.Type.statusBars()
        )

        controller.systemBarsBehavior =
            WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE

        setContent {

            LockinsafaltaTheme {

                WelcomeBody(

                    onGetStarted = {


                        startActivity(
                            Intent(
                                this@WelcomePage,
                                RegisterPage::class.java
                            )
                        )
                    },

                    onHaveAccount = {


                        startActivity(
                            Intent(
                                this@WelcomePage,
                                LoginPage::class.java
                            )
                        )
                    }
                )
            }
        }
    }
}

@Composable
fun WelcomeBody(
    onGetStarted: () -> Unit = {},
    onHaveAccount: () -> Unit = {}
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LockBg)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(
                start = 20.dp,
                end = 20.dp,
                top = 24.dp,
                bottom = 12.dp
            )
    ) {


        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .size(30.dp)
                    .clip(RoundedCornerShape(3.dp))
                    .background(LockBrown),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = Icons.Outlined.Lock,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(16.dp)
                )
            }

            Spacer(
                modifier = Modifier.width(10.dp)
            )

            Text(
                text = "LockIn",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = LockInk
            )
        }

        Spacer(
            modifier = Modifier.height(24.dp)
        )


        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            InfoBubble(
                label = "Streak",
                value = "12 days",
                color = LockYellow,
                shape = RoundedCornerShape(26.dp),
                rotation = -5f,
                bordered = false,
                valueColor = LockInk,
                modifier = Modifier
                    .weight(1f)
                    .aspectRatio(1.25f)
            )

            InfoBubble(
                label = "Focus timer",
                value = "25:00",
                color = Color.White,
                shape = RoundedCornerShape(26.dp),
                rotation = 5f,
                bordered = true,
                valueColor = LockInk,
                modifier = Modifier
                    .weight(1f)
                    .aspectRatio(1.25f)
            )
        }

        Spacer(
            modifier = Modifier.height(10.dp)
        )


        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            InfoBubble(
                label = "Daily goal",
                value = "4h",
                color = Color.White,
                shape = CircleShape,
                rotation = 0f,
                bordered = true,
                valueColor = LockInk,
                modifier = Modifier
                    .weight(1f)
                    .aspectRatio(1f)
            )

            InfoBubble(
                label = "Study music",
                value = "Lo-fi",
                color = LockBlue,
                shape = CircleShape,
                rotation = 0f,
                bordered = false,
                valueColor = LockBlueInk,
                modifier = Modifier
                    .weight(1f)
                    .aspectRatio(1f)
            )
        }

        Spacer(
            modifier = Modifier.weight(1f)
        )

        Text(
            text = "Lock in.\nStudy smart.",
            fontSize = 32.sp,
            lineHeight = 36.sp,
            fontWeight = FontWeight.ExtraBold,
            color = LockInk
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )


        Text(
            text = "Track study sessions, build streaks and hit your daily goals.",
            fontSize = 14.sp,
            color = LockMuted,
            modifier = Modifier.fillMaxWidth(0.95f)
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )


        Button(
            onClick = {
                onGetStarted()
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

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {

                Text(
                    text = "Get started",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(
                    modifier = Modifier.width(8.dp)
                )

                Text(
                    text = "→",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(
            modifier = Modifier.height(16.dp)
        )


        Text(
            text = "I already have an account",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = LockInk,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .clickable {
                    onHaveAccount()
                }
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )
    }
}

@Composable
private fun InfoBubble(
    label: String,
    value: String,
    color: Color,
    shape: Shape,
    rotation: Float,
    bordered: Boolean,
    valueColor: Color,
    modifier: Modifier = Modifier
) {

    val borderModifier = if (bordered) {

        Modifier.border(
            BorderStroke(
                1.dp,
                LockBorder
            ),
            shape
        )

    } else {
        Modifier
    }

    Box(
        modifier = modifier
            .rotate(rotation)
            .clip(shape)
            .background(color)
            .then(borderModifier),
        contentAlignment = Alignment.CenterStart
    ) {

        Column(
            modifier = Modifier.padding(
                start = 18.dp,
                end = 8.dp
            )
        ) {

            Text(
                text = label,
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                color = LockInk
            )

            Spacer(
                modifier = Modifier.height(2.dp)
            )

            Text(
                text = value,
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                color = valueColor
            )
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = false
)
@Composable
fun WelcomePreview() {

    LockinsafaltaTheme {

        WelcomeBody()
    }
}