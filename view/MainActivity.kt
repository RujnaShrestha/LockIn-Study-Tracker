package com.example.lockin_apekshya.view

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.lockin_apekshya.ui.theme.LockInTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val intent = Intent(this, VerifyCodeActivity::class.java)
        startActivity(intent)
        enableEdgeToEdge()
        setContent {
            LockInTheme {
                DashboardScreen()
            }
        }
    }
}