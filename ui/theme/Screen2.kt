package com.example.zadanie1

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun Screen2(
    text: String,
    onTextChange: (String) -> Unit,
    next: () -> Unit,
    back: () -> Unit
) {
    Column(modifier = Modifier.padding(16.dp)) {

        Text("Ekran 2")
        Spacer(Modifier.height(16.dp))

        TextField(
            value = text,
            onValueChange = onTextChange,
            label = { Text("Tekst sie nie zmienił?") }
        )

        Spacer(Modifier.height(12.dp))

        Row {
            Button(
                onClick = back,
                modifier = Modifier.weight(1f)
            ) {
                Text("Wczesniejszy ekranik")
            }

            Spacer(Modifier.width(8.dp))

            Button(
                onClick = next,
                modifier = Modifier.weight(1f)
            ) {
                Text("Kolejny ekranik")
            }
        }
    }
}
