package com.example.zadanie1
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.compose.material3.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApp()
        }
    }
}

@Composable
fun MyApp() {


    var screen by remember { mutableStateOf(1) }


    var text by remember { mutableStateOf("") }

    when (screen) {
        1 -> Screen1(
            text = text,
            onTextChange = { text = it },
            next = { screen = 2 }
        )

        2 -> Screen2(
            text = text,
            onTextChange = { text = it },
            next = { screen = 3 },
            back = { screen = 1 }
        )

        3 -> Screen3(
            text = text,
            onTextChange = { text = it },
            back = { screen = 2 }
        )
    }
}
