package com.example.listaspeoductos.ui.theme.listasproductos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.listasproductos.listasproductos.InterfazCat
import com.example.listaspeoductos.ui.theme.listasproductos.PantallaProductos

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AppNavigation()
        }
    }
}

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "categorias"
    ) {

        composable("categorias") {
            InterfazCat(navController)
        }

        composable("productos/{categoria}") { backStackEntry ->
            val categoria = backStackEntry.arguments?.getString("categoria")
            PantallaProductos(categoria ?: "")
        }
    }
}