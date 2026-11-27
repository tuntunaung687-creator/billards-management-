package com.unik.billiardpos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.unik.billiardpos.ui.PosApp
import com.unik.billiardpos.ui.theme.BilliardPosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BilliardPosTheme {
                PosApp()
            }
        }
    }
}
