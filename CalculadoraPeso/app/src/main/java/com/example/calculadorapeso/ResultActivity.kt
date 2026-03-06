package com.example.calculadorapeso

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.calculadorapeso.ui.theme.CalculadoraPesoTheme

class ResultActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val peso = intent.getStringExtra("peso") ?: "0"
        val planeta = intent.getStringExtra("planeta") ?: "Tierra"

        setContent {
            CalculadoraPesoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        peso,
                        planeta,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(peso:String, planeta:String, modifier: Modifier = Modifier) {

    val pesoDouble = peso.toDoubleOrNull() ?: 0.0

    val gravedad = mapOf(
        "Mercurio" to 0.38,
        "Venus" to 0.91,
        "Tierra" to 1.0,
        "Marte" to 0.38,
        "Jupiter" to 2.34,
        "Saturno" to 1.06,
        "Urano" to 0.92,
        "Neptuno" to 1.19
    )

    val pesoCalculado = pesoDouble * (gravedad[planeta] ?: 1.0)

    val imagen = when(planeta){

        "Mercurio" -> R.drawable.mercury
        "Venus" -> R.drawable.venus
        "Tierra" -> R.drawable.tierra
        "Marte" -> R.drawable.marte
        "Jupiter" -> R.drawable.jupiter
        "Saturno" -> R.drawable.saturno
        "Urano" -> R.drawable.urano
        "Neptuno" -> R.drawable.neptuno

        else -> R.drawable.tierra
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ){

        Text("Resultado en $planeta")

        Spacer(modifier = Modifier.height(20.dp))

        Image(
            painter = painterResource(imagen),
            contentDescription = planeta,
            modifier = Modifier.size(200.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text("Tu peso sería: %.2f kg".format(pesoCalculado))

        Spacer(modifier = Modifier.height(20.dp))

        Text("Esto ocurre porque cada planeta tiene diferente gravedad.")

    }

}

@Preview(showBackground = true)
@Composable
fun PreviewResultado() {
    CalculadoraPesoTheme {
        Greeting("70","Marte")
    }
}