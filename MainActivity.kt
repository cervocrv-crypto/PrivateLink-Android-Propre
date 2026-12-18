package com.privatelink

import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.setFlags(
            WindowManager.LayoutParams.FLAG_SECURE,
            WindowManager.LayoutParams.FLAG_SECURE
        )
        setContent { PrivateLinkScreen() }
    }
}

@Composable
fun PrivateLinkScreen() {
    var mode by remember { mutableStateOf("Appel individuel") }
    var message by remember { mutableStateOf("Prototype prêt. Les appels audio/vidéo ne sont pas encore intégrés.") }
    MaterialTheme(colorScheme = darkColorScheme(
        background = Color(0xFF080B12),
        surface = Color(0xFF151B27),
        primary = Color(0xFF5B8CFF)
    )) {
        Column(
            modifier = Modifier.fillMaxSize().background(Color(0xFF080B12)).padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("PRIVATE LINK", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            Text("Communication privée", color = Color.LightGray)
            Spacer(Modifier.height(32.dp))
            Text("Créer un salon", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(16.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Appel individuel", "Groupe").forEach {
                    FilterChip(selected = mode == it, onClick = { mode = it }, label = { Text(it) })
                }
            }
            Spacer(Modifier.height(20.dp))
            Surface(color = Color(0xFF151B27), shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(18.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Invitation par QR code", color = Color.White, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    Text("Mode : $mode", color = Color.LightGray)
                    Spacer(Modifier.height(12.dp))
                    Text("Le partage QR sera activé dans une prochaine étape.", color = Color.LightGray)
                }
            }
            Spacer(Modifier.height(24.dp))
            Button(onClick = { message = "La création réelle d'un appel n'est pas encore disponible dans ce prototype." }) {
                Text("Créer un salon")
            }
            Spacer(Modifier.height(16.dp))
            Text(message, color = Color(0xFFB9C4D8), fontSize = 12.sp)
        }
    }
}
