package com.example.lockinkashyabi.ui.theme.ui.pages


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        WindowInsetsControllerCompat(
            window,
            window.decorView
        ).hide(WindowInsetsCompat.Type.statusBars())

        setContent {
            MaterialTheme {
                WeeklyReportScreen()
            }
        }
    }
}

// Colors
val CreamBackground = Color(0xFFFBF3E1)
val CardWhite = Color.White
val MainBlack = Color(0xFF171717)

val Lavender = Color(0xFFCEC9FA)
val MintGreen = Color(0xFFA8E3D8)
val GrayText = Color(0xFF777889)

val CalculusColor = Color(0xFFFF7777)
val BiologyColor = Color(0xFFA8BD80)
val HistoryColor = Color(0xFFB9C9F0)
val LiteratureColor = Color(0xFFF3B4D8)

@Composable
fun WeeklyReportScreen() {

    var weekIndex by remember {
        mutableIntStateOf(0)
    }

    val weeks = listOf(
        "26 Oct – 1 Nov",
        "2 Nov – 8 Nov",
        "9 Nov – 15 Nov",
        "16 Nov – 22 Nov"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground)
            .padding(horizontal = 20.dp)
    ) {

        Spacer(modifier = Modifier.height(48.dp))

        // Page heading
        Text(
            text = "Weekly Report",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MainBlack
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Week selector
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .background(
                    CardWhite,
                    RoundedCornerShape(50.dp)
                )
                .padding(horizontal = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            IconButton(
                onClick = {
                    if (weekIndex > 0) weekIndex--
                },
                modifier = Modifier
                    .size(36.dp)
                    .background(
                        Color(0xFFF0F0F8),
                        CircleShape
                    )
            ) {
                Icon(
                    Icons.Default.ChevronLeft,
                    contentDescription = "Previous week",
                    tint = MainBlack
                )
            }

            Text(
                text = weeks[weekIndex],
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = MainBlack
            )

            IconButton(
                onClick = {
                    if (weekIndex < weeks.lastIndex) weekIndex++
                },
                modifier = Modifier
                    .size(36.dp)
                    .background(
                        Color(0xFFF0F0F8),
                        CircleShape
                    )
            ) {
                Icon(
                    Icons.Default.ChevronRight,
                    contentDescription = "Next week",
                    tint = MainBlack
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Weekly hours card
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    CardWhite,
                    RoundedCornerShape(28.dp)
                )
                .padding(17.dp)
        ) {

            Text(
                text = "Hours per day",
                fontSize = 13.sp,
                color = GrayText
            )

            Spacer(modifier = Modifier.height(3.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "17h 40m",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = MainBlack
                )

                Box(
                    modifier = Modifier
                        .background(
                            MintGreen,
                            RoundedCornerShape(50.dp)
                        )
                        .padding(
                            horizontal = 12.dp,
                            vertical = 6.dp
                        )
                ) {
                    Text(
                        text = "+12% vs last week",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = MainBlack
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Weekly bar chart
            val hours = listOf(
                0.60f,
                0.86f,
                0.35f,
                1.00f,
                0.72f,
                0.07f,
                0.66f
            )

            val days = listOf(
                "M", "T", "W", "T", "F", "S", "S"
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(145.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {

                hours.forEachIndexed { index, height ->

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Bottom
                    ) {

                        Box(
                            modifier = Modifier
                                .width(32.dp)
                                .height((height * 118).dp)
                                .background(
                                    if (index == 3)
                                        MainBlack
                                    else
                                        Lavender,
                                    RoundedCornerShape(12.dp)
                                )
                        )

                        Spacer(
                            modifier = Modifier.height(7.dp)
                        )

                        Text(
                            text = days[index],
                            fontSize = 11.sp,
                            color = GrayText
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Time by subject card
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    CardWhite,
                    RoundedCornerShape(28.dp)
                )
                .padding(17.dp)
        ) {

            Text(
                text = "Time by subject",
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = MainBlack
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Subject progress bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(18.dp),
                horizontalArrangement = Arrangement.spacedBy(3.dp)
            ) {

                SubjectBar(CalculusColor, 38f)
                SubjectBar(BiologyColor, 26f)
                SubjectBar(HistoryColor, 20f)
                SubjectBar(LiteratureColor, 16f)
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Subject details
            SubjectRow("Calculus", "38%", CalculusColor)
            SubjectRow("Biology", "26%", BiologyColor)
            SubjectRow("History", "20%", HistoryColor)
            SubjectRow("Literature", "16%", LiteratureColor)
        }

        Spacer(modifier = Modifier.weight(1f))

        // Bottom navigation
        BottomReportNavigation()

        Spacer(modifier = Modifier.height(20.dp))
    }
}

// Subject progress bar
@Composable
fun RowScope.SubjectBar(
    color: Color,
    percentage: Float
) {

    Box(
        modifier = Modifier
            .weight(percentage)
            .fillMaxHeight()
            .background(
                color,
                RoundedCornerShape(20.dp)
            )
    )
}

// Subject details
@Composable
fun SubjectRow(
    subject: String,
    percentage: String,
    color: Color
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(10.dp)
                .background(color, CircleShape)
        )

        Spacer(modifier = Modifier.width(8.dp))

        Text(
            text = subject,
            fontSize = 13.sp,
            color = MainBlack,
            modifier = Modifier.weight(1f)
        )

        Text(
            text = percentage,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            color = MainBlack
        )
    }
}

// Bottom navigation
@Composable
fun BottomReportNavigation() {

    var selectedItem by remember {
        mutableIntStateOf(3)
    }

    val icons = listOf(
        Icons.Default.Home,
        Icons.Default.AccessTime,
        Icons.Default.CheckBox,
        Icons.Default.BarChart,
        Icons.Default.Apps
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .background(
                CardWhite,
                RoundedCornerShape(50.dp)
            )
            .padding(horizontal = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {

        icons.forEachIndexed { index, icon ->

            Box(
                modifier = Modifier
                    .size(46.dp)
                    .background(
                        if (selectedItem == index)
                            Lavender
                        else
                            Color.Transparent,
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {

                IconButton(
                    onClick = {
                        selectedItem = index
                    }
                ) {

                    Icon(
                        imageVector = icon,
                        contentDescription = "Navigation $index",
                        tint = if (selectedItem == index)
                            MainBlack
                        else
                            GrayText,
                        modifier = Modifier.size(21.dp)
                    )
                }
            }
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = false
)
@Composable
fun WeeklyReportPreview() {
    MaterialTheme {
        WeeklyReportScreen()
    }
}
