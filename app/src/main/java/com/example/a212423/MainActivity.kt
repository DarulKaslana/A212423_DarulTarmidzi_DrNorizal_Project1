package com.example.a212423

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.a212423.ui.navigation.LaluanUkmApp
import com.example.a212423.ui.theme.A212423Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            A212423Theme {
                LaluanUkmApp()
            }
        }
    }
}
