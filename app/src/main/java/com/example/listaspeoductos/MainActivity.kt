import androidx.navigation.compose.*
import androidx.compose.runtime.Composable
import com.example.listaspeoductos.ui.theme.listasproductos.PantallaProductos
import com.example.listasproductos.listasproductos.InterfazCat

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "categorias") {

        composable("categorias") {
            InterfazCat(navController)
        }

        composable("productos/{categoria}") { backStackEntry ->
            val categoria = backStackEntry.arguments?.getString("categoria")
            PantallaProductos(categoria ?: "")
        }
    }
}