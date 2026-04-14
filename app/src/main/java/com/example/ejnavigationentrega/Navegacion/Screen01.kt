package com.example.ejnavigationentrega.Navegacion

import androidx.compose.animation.core.animateOffsetAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Screen01(onNavigateToList: () -> Unit) {

    // pulsar el cuadro
    var pulsado by remember { mutableStateOf(false) }


    val color by animateColorAsState(
        //si se pulsa cambia de color
        targetValue = if (pulsado) Color.Blue else Color.Magenta,
        label = "colorBox"
    )

    val offset by animateOffsetAsState(
       //se desplaza a la derecha
        targetValue = if (pulsado) Offset(0f, -200f) else Offset(0f, 0f),
        animationSpec = spring(),
        label = "offsetBox"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(32.dp, Alignment.CenterVertically)
    ) {
        Text("Pantalla Inicio", fontSize = 20.sp)

        Box(
            modifier = Modifier
                .size(100.dp)
                .offset(x = offset.x.dp, y = offset.y.dp)
                 //offset pone el cuadrado en el valor de antes
                .background(color)
                .clickable { pulsado = !pulsado }
        )

        Button(onClick = onNavigateToList) {
            Text("Ir a la Lista")
        }
    }
}