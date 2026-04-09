package com.example.listasproductos.listasproductos

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.listaspeoductos.ui.theme.listasproductos.categorias
import com.example.listaspeoductos.R
import androidx.navigation.NavController


@Composable
fun InterfazCat(navController: NavController) {

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        LazyColumn {

            // 🔹 HEADER
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.logoaddidas),
                        contentDescription = "Logo Adidas",
                        modifier = Modifier.size(50.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "ROPA DEPORTIVA\nPARA MUJER",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.5.sp
                    )
                }
                Spacer(modifier = Modifier.padding(6.dp))
                Text(
                    text = "A continuación las categorías de ropa para ti",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.1.sp
                )
            }

            // 🔹 SOLO CATEGORÍAS
            item {
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp)
                ) {
                    items(categorias) { categoria ->
                        Column(
                            modifier = Modifier
                                .padding(8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(200.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFFEAEEEF))
                                    .clickable{
                                        navController.navigate("productos/${categoria.nombre}")
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Image(
                                    painter = painterResource(id = categoria.imagen),
                                    contentDescription = categoria.nombre,
                                    modifier = Modifier.size(190.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(text = categoria.nombre)
                        }
                    }
                }
            }
        }
    }
}