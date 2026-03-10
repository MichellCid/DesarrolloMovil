package com.example.mycity.ui.categoria

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.mycity.datos.RepositorioLugares

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaCategoria(
    navController: NavController,
    categoria: String
) {

    val lugares = RepositorioLugares.lugares.filter {
        it.categoria == categoria
    }

    Scaffold(

        topBar = {

            TopAppBar(

                title = { Text(categoria) },

                navigationIcon = {

                    IconButton(onClick = { navController.popBackStack() }) {

                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Regresar"
                        )

                    }

                }

            )

        }

    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            items(lugares) { lugar ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                        .clickable {

                            navController.navigate("detalle/${lugar.nombre}")

                        }
                ) {

                    Text(
                        text = lugar.nombre,
                        modifier = Modifier.padding(16.dp),
                        fontSize = 20.sp
                    )

                }

            }

        }

    }

}