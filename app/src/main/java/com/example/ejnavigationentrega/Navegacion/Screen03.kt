package com.example.ejnavigationentrega.Navegacion


import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Screen03(
    param: String,
    onBack: () -> Unit,
    onOpenBrowser: (String) -> Unit
) {
    var contador by remember { mutableIntStateOf(0) }
    val mostrarMensaje = contador >= 3

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(20.dp, Alignment.CenterVertically)
    ) {
        Text("Pantalla de detalle", fontSize = 22.sp)

        // parametro recibido de la pantalla 2
        Text("estas en: $param", fontSize = 18.sp)

        //contador animado
        Text("Contador:", fontSize = 16.sp)
        AnimatedContent(
            targetState = contador,
            label = "contador"
        ) { count ->
            Text(text = "$count", fontSize = 48.sp, color = Color.Blue)
        }

        Button(onClick = { contador++ }) {
            Text("Incrementar")
        }

        // mensaje cuando contador >= 3
        AnimatedVisibility(
            visible = mostrarMensaje,
            enter = fadeIn() + slideInVertically(),
            exit = fadeOut()
        ) {
            Text(
                text = "Llevas $contador pulsaciones",
                fontSize = 16.sp,
                color = Color(0xFF2E7D32)
            )
        }

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = onBack) {
                Text("Volver")
            }
            Button(onClick = {
                val url = "https://www.google.com/search?q=$param"
                onOpenBrowser(url)
            }) {
                Text("Abrir Web")
            }
        }
    }
}