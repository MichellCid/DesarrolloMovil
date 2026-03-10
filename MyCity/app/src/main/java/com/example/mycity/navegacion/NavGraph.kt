package com.example.mycity.navegacion

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.mycity.ui.inicio.PantallaInicio
import com.example.mycity.ui.categoria.PantallaCategoria
import com.example.mycity.ui.detalle.PantallaDetalle


@Composable
fun NavegacionApp() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "inicio"
    ) {

        composable("inicio") {
            PantallaInicio(navController)
        }

        composable(
            route = "categoria/{categoria}",
            arguments = listOf(navArgument("categoria") { type = NavType.StringType })
        ) {

            val categoria = it.arguments?.getString("categoria") ?: ""
            PantallaCategoria(navController, categoria)

        }

        composable(
            route = "detalle/{nombre}",
            arguments = listOf(navArgument("nombre") { type = NavType.StringType })
        ) {

            val nombre = it.arguments?.getString("nombre") ?: ""
            PantallaDetalle(navController, nombre)

        }

    }

}
