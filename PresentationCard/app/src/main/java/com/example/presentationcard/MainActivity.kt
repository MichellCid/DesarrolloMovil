package com.example.presentationcard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.heightIn
//import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
//import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.presentationcard.ui.theme.PresentationCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            PresentationCardTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    GreetingImage(

                        name = "Michell Cid Rodriguez",
                        title = "System Enginery",
                        desc = "Actualmente estudio el 6 semestre de ingenieria en sistemas y tecnologias de la informacion en la UV",
                        phone = "+52 0384756204",
                        personalEmail = "yoyo@gmail.com",
                        workEmail = "ycid@gmail.google.com",
                        modifier = Modifier.padding(8.dp)


                    )
                }
            }
        }
    }
}

@Composable
fun PresentationCard(name: String, title: String, desc: String, phone: String,personalEmail: String, workEmail: String, modifier: Modifier = Modifier) {
    val image = painterResource(R.drawable.imperfil)
    Column(modifier = modifier.fillMaxWidth()) {
        Column(horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 40.dp)) {
            Image(
                painter = image,
                contentDescription = null,
                modifier = Modifier
                    .padding(8.dp)
                    .size(150.dp)
                    .align(Alignment.CenterHorizontally)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = name,
                fontSize = 30.sp,
                textAlign = TextAlign.Center,
                color = Color.White

            )
            Text(
                text = title,
                fontSize = 30.sp,
                textAlign = TextAlign.Center,
                color = Color.White

            )
        }
        Spacer(modifier = Modifier.height(50.dp))
        Column(modifier = Modifier.padding(bottom = 200.dp)) {
            //Spacer(modifier = Modifier.weight(1F))

            Text(
                text = desc,
                fontSize = 20.sp,
                color = Color.White

            )
        }



        Spacer(modifier = Modifier.height(15.dp))
        Column(modifier = Modifier.padding(bottom = 15.dp)) {
            Spacer(modifier = Modifier.weight(1F))
            Text(
                text = phone,
                fontSize = 20.sp,
                color = Color.White

            )
            Text(
                text = personalEmail,
                fontSize = 20.sp,
                color = Color.White
            )
            Text(
                text = workEmail,
                fontSize = 20.sp,
                color = Color.White
            )
        }
    }
}

@Composable
fun GreetingImage(name: String, title: String,desc: String, phone: String,personalEmail: String, workEmail: String,  modifier: Modifier = Modifier) {
    val image = painterResource(R.drawable.fondocard)
    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = image,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            alpha = 0.9F,
            modifier = Modifier.fillMaxSize()
        )
        PresentationCard(
            name = name,
            title = title,
            phone = phone,
            desc = desc,
            personalEmail = personalEmail,
            workEmail = workEmail,
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PresentationCardTheme {
        GreetingImage("Michell Cid Rodriguez", "System Enginery Student", "Actualmente estudio el 6 semestre de LISTI en la UV. Estoy aprendiendo a desarrollar aplicaciones moviles en Android Studio  y Kotlin.", "+52 8492064735", "yoyo@gmil.com", "ycid@gmail.apple.com")
    }
}