package com.kpdh.app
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

class MainActivity : ComponentActivity() {
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  setContent {
   MaterialTheme {
    var count by remember { mutableStateOf(0) }
    Column(
     modifier = Modifier.fillMaxSize().padding(24.dp),
     verticalArrangement = Arrangement.Center,
     horizontalAlignment = Alignment.CenterHorizontally
    ) {
     Text("KPDH App", fontSize = 32.sp)
     Text("Namaskar! App Chalu Heigala")
     Spacer(Modifier.height(20.dp))
     Text("Count: $count", fontSize = 24.sp)
     Spacer(Modifier.height(12.dp))
     Button(onClick = { count++ }) {
      Text("Dabaa +1")
     }
    }
   }
  }
 }
}
