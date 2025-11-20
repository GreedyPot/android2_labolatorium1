package com.example.zadanie1

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun Screen3(
    text: String,
    onTextChange: (String) -> Unit,
    back: () -> Unit
) {
    Column(modifier = Modifier.padding(16.dp)) {

        Text("Ekran 3")
        Spacer(Modifier.height(16.dp))

        TextField(
            value = text,
            onValueChange = onTextChange,
            label = { Text("Tekst nadal jest ten sam aha :c") }
        )

        Spacer(Modifier.height(16.dp))

        Button(onClick = back) {
            Text("Wczesniejszy ekranik")
        }
    }
}
