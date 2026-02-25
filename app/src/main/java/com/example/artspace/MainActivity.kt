package com.example.artspace


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.artspace.ui.theme.ArtSpaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSpaceTheme {
                Greeting()
            }
        }
    }
}

@Composable
fun Greeting() {

    var showProfile by remember { mutableStateOf(true) }
    var currentIndex by remember { mutableStateOf(0) }

    val artImages = listOf(
        Obra(
            R.drawable.lacolumnarota,
            "La columna rota",
            "1944",
            "En este cuadro, Frida Kahlo representa el sufrimiento derivado de su accidente, que a pesar del paso de los años, sigue haciéndose sentir."
        ),
        Obra(
            R.drawable.flordelavida,
            "Flor de la vida",
            "1943",
            "Es una representación simbolíca de la fecundación y la vida"
        ),

        Obra(
            R.drawable.elciervoherido,
            "El ciervo herido",
            "1946",
            "Decepcionada por los resultados de sus cirugía de columna, se representó a sí misma como un ciervo herido en cacería"
        ),
        Obra(
            R.drawable.minacimiento,
            "Mi nacimiento",
            "1932",
            "Se trata de un exvoto que quedó inconcluso. Parte de su estilo fue, de hecho, una revisión del arte de los exvotos populares, que se basaban en una ofrenda a Dios que contaba mediante la imagen y un texto alusivo, el milagro por el cual se agradecía."
        ),
        Obra(
            R.drawable.naturalezamuerta,
            "Naturaleza muerta",
            "1942",
            "El cuadro se encuentra enmarcado en una circunferencia que alude al útero materno. Dentro de este, se incluyen plantas y frutas con connotaciones eróticas, razón por la que la pieza fue rechazada."
        ),
        Obra(
            R.drawable.thesuicideofdorothyhale,
            "Diego en mi pensamiento",
            "1938",
            "Esta obra retrata el tragico evento de la actriz Dorothy Hale quien salto de la ventana de su apartamento en Nueva York"
        ),
        Obra(
            R.drawable.henryfordhospital,
            "Henry Ford Hospital o la cama volando",
            "1932",
            "La obra refleja el dolor físico y emocional que experimentó tras sufrir un aborto espontáneo. Se trata de un testimonio de su lucha con la maternidad frustrada, la fragilidad del cuerpo y la soledad."
        ),
        Obra(
            R.drawable.vivalavida,
            "Viva la vida",
            "1954",
            "Se trata de una celebración a la vida. La sandía, conocida en algunos países como patilla, es una fruta asociada a los esqueletos de los días de muertos."
        ),
        Obra(
            R.drawable.lasdosfridas,
            "Las dos Fridas",
            "1931",
            "En este cuadro, la artista representa sus dos herencias culturales: a la izquierda, la europea; a la derecha, la indígena."
        ),
        Obra(
            R.drawable.elabrazodelamordeluniverso,
            "El abrazo del amor del universo",
            "1949",
            "La Madre Tierra acoge en su seno a Frida, que a su vez arrulla a Diego Rivera como si de un niño se tratase. Rivera lleva en su frente un tercer ojo que observa toda la escena.\n" +
                    "\n" +
                    "El universo que los envuelve expresa la dualidad del día y de la noche. Cielo y tierra tienen rostro y de los senos de la tierra materna gotea la leche que alimenta, mientras las raíces se extienden buscando el suelo."
        ),
        Obra(
            R.drawable.girlwithdeathmasksheplaysalone,
            "Niña con masara mortuoria",
            "1938",
            "Esta pintura es en parte representante de la fiesta mexicana del Día de los Muertos, o Dia de los Muertos."
        ),
        Obra(
            R.drawable.itzcuintlidogwithme,
            "Chien Itzcuintli avec moi",
            "1938",
            "Esta es una obra personal que muestra su fuerza y su conexión con sus animales, especialmente con su perro Itzcuintli, que representa un compañero fiel y un símbolo de la cultura mexicana."
        )
    )

    val obraActual = artImages[currentIndex]

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)) {

        if (showProfile) {
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Image(
                        painter = painterResource(R.drawable.perfilfrida),
                        contentDescription = "Perfil artista",
                        modifier = Modifier.size(120.dp)
                    )

                    Column(modifier = Modifier.padding(start = 16.dp)) {

                        Text(
                            text = "Frida Kahlo",
                            style = MaterialTheme.typography.titleLarge
                        )

                        Text(
                            text = "Pintora mexicana del siglo XX."
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Button(onClick = { showProfile = false }) {
                            Text("Ocultar")
                        }
                    }
                }
            }
        } else {
            Button(
                onClick = { showProfile = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Mostrar perfil")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Sus Obras",
                    style = MaterialTheme.typography.titleLarge
                )

                Spacer(modifier = Modifier.height(12.dp))

                Image(
                    painter = painterResource(obraActual.imageRes),
                    contentDescription = obraActual.name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = obraActual.name,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(text = obraActual.year)

                Spacer(modifier = Modifier.height(8.dp))

                Text(text = obraActual.description)

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Button(
                        onClick = {
                            if (currentIndex > 0) currentIndex--
                        },
                        enabled = currentIndex > 0
                    ) {
                        Text("Anterior")
                    }

                    Button(
                        onClick = {
                            if (currentIndex < artImages.size - 1) currentIndex++
                        },
                        enabled = currentIndex < artImages.size - 1
                    ) {
                        Text("Siguiente")
                    }
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ArtSpaceTheme {
        Greeting()
    }
}

data class Obra(
    val imageRes: Int,
    val name: String,
    val year: String,
    val description: String
)