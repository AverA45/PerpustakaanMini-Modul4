package com.halu.tugas_a_jetpack_compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.halu.tugas_a_jetpack_compose.navigation.LibraryApp
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { LibraryApp() }
    }
}



@Preview(showBackground = true)
@Composable
fun LibraryPreview() {
    LibraryApp()
}