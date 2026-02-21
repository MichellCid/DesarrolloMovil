package com.example.driverlicense

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.ReportDrawn
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.driverlicense.ui.theme.DriverLicenseTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
      //  enableEdgeToEdge()
        setContent {
            DriverLicenseTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    GreetingBackGround(
                        "CIRM051121MVZDDCA4",
                        "CID",
                        "RODRIGUEZ",
                        "MICHELL",
                        "21/11/2005",
                        "03/12/2023",
                        "03/12/2030",
                        "A",
                        "1234567890"
                    )
                }
            }
        }
    }
}

@Composable
fun GreetingLicense(curp: String, lastName1: String, lastName2: String, name: String, birthDay: String, expeditionDate: String, expiredDate: String, kindLicense: String, numLicense: String, modifier: Modifier = Modifier) {
    Column {
        Row() {
            Box(modifier = Modifier.weight(0.5f).height(100.dp)){
                Image(
                    painter = painterResource(R.drawable.esculic),
                    contentDescription = null,
                    modifier = Modifier.padding(10.dp)
                )
            }
            Box(modifier = Modifier.weight(1.5f).height(100.dp)){
                Text(
                    text = "GOBIERNO DEL ESTADO DE MÉXICO",
                    modifier = Modifier.padding(10.dp)
                )
            }
            Box(modifier = Modifier.weight(1.5f).height(100.dp)){
                Column {
                    Text(
                        text = "ESTADOS UNIDOS MÉXICANOS",
                    )
                    Text(
                        text = "LICENCIA PARA CONDUCIR",
                        fontWeight = FontWeight.Bold,
                    )
                }
            }
            Box(modifier = Modifier.weight(0.5f).height(100.dp)){
                Image(
                    painter = painterResource(R.drawable.sellomexlic),
                    contentDescription = null,
                    modifier = Modifier.padding(10.dp)
                        .size(80.dp)
                )

            }
        }
        Row() {
            Box(){
                Column() {
                    val perfil = painterResource(R.drawable.imperfil)
                    val mexico = painterResource(R.drawable.pallic)
                    Image(
                        painter = perfil,
                        contentDescription = null,
                        modifier = Modifier.padding(10.dp)
                            .size(200.dp)
                    )
                    Image(
                        painter = mexico,
                        contentDescription = null,
                        modifier = Modifier.padding(10.dp)
                            .size(200.dp)
                    )

                }
            }
            Box(){
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = "CURP:",
                    )
                    Text(
                        text = curp,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        text = "APELLIDO PATERNO:",
                    )
                    Text(
                        text = lastName1,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        text = "APELLIDO MATERNO:",
                    )
                    Text(
                        text = lastName2,
                        fontWeight = FontWeight.Bold,

                    )
                    Text(
                        text = "NOMBRE:",
                    )
                    Text(
                        text = name,
                        fontWeight = FontWeight.Bold,

                    )
                    Text(
                        text = "FECHA DE NACIMIENTO:",
                    )
                    Text(
                        text = birthDay,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        text = "FECHA DE EXPEDICIÓN:",
                    )
                    Text(
                        text = expeditionDate,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        text = "FECHA DE VENCIMIENTO:",
                    )
                    Text(
                        text = expiredDate,
                        fontWeight = FontWeight.Bold,
                    )

                }

            }
            Box(){
                Column() {
                    Text(
                        text = "TIPO DE LICENCIA:",
                    )
                    Text(
                        text = kindLicense,
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        text = "NÚMERO DE LICENCIA:",
                    )
                    Text(
                        text = numLicense,
                    )
                    val perfil = painterResource(R.drawable.imperfil)
                    Image(
                        painter = perfil,
                        contentDescription = null,
                        modifier = Modifier.padding(10.dp)
                    )
                    val selloM = painterResource(R.drawable.mlic)
                    Image(
                        painter = selloM,
                        contentDescription = null,
                        modifier = Modifier.padding(8.dp)
                            .size(70.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun GreetingBackGround(curp: String, lastName1: String, lastName2: String, name: String, birthDay: String, expeditionDate: String, expiredDate: String, kindLicense: String, numLicense: String, modifier: Modifier = Modifier){
    val fondo = painterResource(R.drawable.fonli)
    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = fondo,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),

        )
        GreetingLicense(
            curp = curp,
            lastName1 = lastName1,
            lastName2 = lastName2,
            name = name,
            birthDay = birthDay,
            expeditionDate = expeditionDate,
            expiredDate = expiredDate,
            kindLicense = kindLicense,
            numLicense = numLicense,
            modifier = modifier
        )
    }
}

@Preview(
    name = "Horizontal",
    showBackground = true,
    widthDp = 900,
    heightDp = 400
)
@Composable
fun GreetingPreview() {
    DriverLicenseTheme {
        GreetingBackGround(
            "CIRM051121MVZDDCA4",
            "CID",
            "RODRIGUEZ",
            "MICHELL",
            "21/11/2005",
            "03/12/2023",
            "03/12/2030",
            "A",
            "1234567890"
        )
    }
}
