package com.example.mycity.ui.inicio

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.mycity.R

@Composable
fun PantallaInicio(navController: NavController) {

    val categorias = listOf(
        "Parques",
        "Museos",
        "Cafeterias",
        "Restaurantes",
        "Plazas"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Xalapa",
            fontSize = 32.sp
        )

        Spacer(modifier = Modifier.height(10.dp))

        Image(
            painter = painterResource(R.drawable.xalapa),
            contentDescription = "Ciudad",
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Categorias",
            fontSize = 24.sp
        )

        Spacer(modifier = Modifier.height(10.dp))

        LazyColumn {

            items(categorias) { categoria ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                        .clickable {

                            navController.navigate("categoria/$categoria")

                        }
                ) {

                    Text(
                        text = categoria,
                        modifier = Modifier.padding(16.dp),
                        fontSize = 20.sp
                    )

                }

            }

        }

    }

}