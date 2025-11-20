package com.example.zadanie1

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun Screen1(
    text: String,
    onTextChange: (String) -> Unit,
    next: () -> Unit
) {
    Column(modifier = Modifier.padding(16.dp)) {

        Text("Ekran 1")
        Spacer(Modifier.height(16.dp))

        TextField(
            value = text,
            onValueChange = onTextChange,
            label = { Text("Wpisz tekst") }
        )

        Spacer(Modifier.height(16.dp))

        Button(onClick = next) {
            Text("kolejny ekranik")
        }
    }
}
