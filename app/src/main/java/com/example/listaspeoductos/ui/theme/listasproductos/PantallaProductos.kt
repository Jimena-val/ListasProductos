package com.example.listaspeoductos.ui.theme.listasproductos

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PantallaProductos(categoria: String) {

    val productosFiltrados = productos.filter {
        it.categoria.equals(categoria, ignoreCase = true)
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        Text(
            text = "Categoría: $categoria",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(16.dp)
        )

        LazyColumn {
            // 🔹 Lista de productos
            items(productosFiltrados) { producto ->
                ProductoCard(producto)
            }
        }
    }
}