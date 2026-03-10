package com.example.mycity.ui.detalle

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.mycity.datos.RepositorioLugares

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaDetalle(
    navController: NavController,
    nombre: String
) {

    val lugar = RepositorioLugares.lugares.find {
        it.nombre == nombre
    }

    Scaffold(

        topBar = {

            TopAppBar(

                title = { Text(lugar?.nombre ?: "") },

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

        lugar?.let {

            Column(
                modifier = Modifier
                    .padding(padding)
                    .padding(16.dp)
                    .fillMaxSize()
            ) {

                Image(
                    painter = painterResource(it.imagen),
                    contentDescription = it.nombre,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Dirección:",
                    fontSize = 20.sp
                )

                Text(
                    text = it.direccion,
                    fontSize = 18.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Descripción:",
                    fontSize = 20.sp
                )

                Text(
                    text = it.descripcion,
                    fontSize = 18.sp
                )

            }

        }

    }

}
