package com.halu.tugas_a_jetpack_compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.halu.tugas_a_jetpack_compose.ui.ReviewComposeScreen
import com.halu.tugas_a_jetpack_compose.ui.StateDemoScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                StateDemoScreen()
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
fun ReviewComposeScreenPreview() {
    MaterialTheme {
        StateDemoScreen()
    }
}