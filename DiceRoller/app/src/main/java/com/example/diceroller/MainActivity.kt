package com.example.diceroller

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.diceroller.ui.theme.DiceRollerTheme
import androidx.compose.ui.draw.alpha


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DiceRollerTheme {
                DiceRollerApp()
            }
        }
    }
}

@Preview
@Composable
fun DiceRollerApp() {
    DiceWithButtons(
        modifier = Modifier
            .fillMaxSize()
            .wrapContentSize(Alignment.Center)
    )
}

@Composable
fun DiceWithButtons(modifier: Modifier = Modifier) {
    var result1 by remember { mutableStateOf(1) }
    var result2 by remember { mutableStateOf(1) }
    var segundodadoactivo by remember { mutableStateOf(true) }
    var tipodetirada by remember { mutableStateOf("none") } // para saber si la tirada fue simple o doble

    fun getDiceImage(result: Int): Int {
        return when (result) {
            1 -> R.drawable.dice_1
            2 -> R.drawable.dice_2
            3 -> R.drawable.dice_3
            4 -> R.drawable.dice_4
            5 -> R.drawable.dice_5
            else -> R.drawable.dice_6
        }
    }

    Column(
        modifier = modifier.background(Color(0xFF121212)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Primer dado
        Image(
            painter = painterResource(getDiceImage(result1)),
            contentDescription = result1.toString()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Segundo dado
        Image(
            painter = painterResource(getDiceImage(result2)),
            contentDescription = result2.toString(),
            modifier = if (segundodadoactivo) Modifier else Modifier.alpha(0.3f)
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Mostrar resultados según la tirada
        when (tipodetirada) {
            "primero" -> Text(
                text = "Resultado: $result1",
                color = Color.White
            )
            "ambos" -> Text(
                text = "Resultados: $result1 y $result2 (Total: ${result1 + result2})",
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Boton para primer dado solo
        Button(
            onClick = {
                result1 = (1..6).random()
                segundodadoactivo = false // oscurecer el segundo
                tipodetirada = "primero" // recordar tipo de tirada
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5E4BCE))
        ) {
            Text("Lanzar el primer dado")
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Boton para los 2 dados
        Button(
            onClick = {
                result1 = (1..6).random()
                result2 = (1..6).random()
                segundodadoactivo = true
                tipodetirada = "ambos" // recordar tipo de tirada
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5E4BCE))
        ) {
            Text("Lanzar ambos")
        }
    }
}
