package com.example.calculadorapeso

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.calculadorapeso.ui.theme.CalculadoraPesoTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalculadoraPesoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Greeting(modifier: Modifier = Modifier) {

    val contexto = LocalContext.current

    var peso by remember { mutableStateOf("") }

    var planetaSeleccionado by remember { mutableStateOf("Mercurio") }

    var expanded by remember { mutableStateOf(false) }

    val planetas = listOf(
        "Mercurio","Venus","Tierra","Marte",
        "Jupiter","Saturno","Urano","Neptuno"
    )

    val imagen = when(planetaSeleccionado){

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

        Text("Calculadora de peso en planetas")

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = peso,
            onValueChange = {peso = it},
            label = { Text("Peso en la Tierra (kg)") }
        )

        Spacer(modifier = Modifier.height(20.dp))

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ){

            TextField(
                value = planetaSeleccionado,
                onValueChange = {},
                readOnly = true,
                label = { Text("Selecciona un planeta") },
                modifier = Modifier.menuAnchor()
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ){

                planetas.forEach{ planeta ->

                    DropdownMenuItem(
                        text = { Text(planeta) },
                        onClick = {
                            planetaSeleccionado = planeta
                            expanded = false
                        }
                    )

                }

            }

        }

        Spacer(modifier = Modifier.height(20.dp))

        Image(
            painter = painterResource(imagen),
            contentDescription = planetaSeleccionado,
            modifier = Modifier.size(200.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                val intent = Intent(contexto, ResultActivity::class.java)

                intent.putExtra("peso",peso)
                intent.putExtra("planeta",planetaSeleccionado)

                contexto.startActivity(intent)

            }
        ){

            Text("Calcular")

        }

    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CalculadoraPesoTheme {
        Greeting()
    }
}