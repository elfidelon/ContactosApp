package com.example.contactosapp.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.contactosapp.ui.screens.DetalleContactoScreen
import com.example.contactosapp.ui.screens.ListaContactosScreen

object Rutas {
    const val LISTA = "lista"
    const val DETALLE = "detalle/{nombre}/{telefono}/{fotoRes}"

    fun detalleRuta(nombre: String, telefono: String, fotoRes: Int): String {
        val nombreEnc = Uri.encode(nombre)
        val telefonoEnc = Uri.encode(telefono)
        return "detalle/$nombreEnc/$telefonoEnc/$fotoRes"
    }
}

@Composable
fun AppNavigation() {
    // Controlador de navegación: recuerda el estado del back stack
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Rutas.LISTA
    ) {


        composable(route = Rutas.LISTA) {
            ListaContactosScreen(
                onContactoClick = { nombre, telefono, fotoRes ->
                    navController.navigate(
                        Rutas.detalleRuta(nombre, telefono, fotoRes)
                    )
                }
            )
        }


        composable(
            route = Rutas.DETALLE,
            arguments = listOf(
                navArgument("nombre") {
                    type = NavType.StringType

                },
                navArgument("telefono") {
                    type = NavType.StringType
                },
                navArgument("fotoRes") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val nombre = Uri.decode(backStackEntry.arguments?.getString("nombre") ?: "")
            val telefono = Uri.decode(backStackEntry.arguments?.getString("telefono") ?: "")
            val fotoRes = backStackEntry.arguments?.getInt("fotoRes") ?: 0

            DetalleContactoScreen(
                nombre = nombre,
                telefono = telefono,
                fotoRes = fotoRes,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
