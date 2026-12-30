package com.example.composehello

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

const val NAME = "LE QUANG KHANH"
const val STUDENT_ID = "24090012"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { Surface(Modifier.fillMaxSize()) { CounterScreen() } } }
    }
}

@Composable
fun CounterScreen() {
    var count by remember { mutableStateOf(0) }
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Hello World – Jetpack Compose", fontSize = 20.sp)
        Text("$NAME - $STUDENT_ID")
        Text("$count", fontSize = 72.sp, modifier = Modifier.padding(24.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = { count-- }) { Text("−") }
            OutlinedButton(onClick = { count = 0 }) { Text("Reset") }
            Button(onClick = { count++ }) { Text("+") }
        }
    }
}