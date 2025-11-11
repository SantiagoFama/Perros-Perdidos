package com.example.appprueba

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appprueba.ui.theme.AppGreen
import androidx.navigation.NavController

data class Perro(
    val id: Int,
    val name: String,
    val location: String,
    val imageRes: Int
)

val listaPerros = listOf(
    Perro(1, "Roco", "Av. 40 N°768", R.drawable.perro1),
    Perro(2, "Teo", "Av. Siempre viva N°1203", R.drawable.perro2),
    Perro(3, "Locki", "Edificio Vistamar N°961", R.drawable.perro3),
    Perro(4, "Tobi", "Calle 18 N°2161", R.drawable.perro4)
)


@Composable
fun MenuPrincipalScreen(navController: NavController, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Perros Perdidos cerca tuyo",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            modifier = Modifier.padding(vertical = 16.dp)
        )

        Button(
            onClick = {navController.navigate("publicar_perro")},
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = AppGreen),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text("Publicar perro", color = Color.White, fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))


        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(listaPerros) { dog ->
                DogListItem(perro = dog)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))


        Button(
            onClick = {navController.navigate("ver_mapa")},
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = AppGreen),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text("Ver en el Mapa", color = Color.White, fontSize = 16.sp)
        }
    }
}

@Composable
fun DogListItem(perro: Perro, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = perro.imageRes),
                contentDescription = "Foto de ${perro.name}",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = perro.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = Color.Black,
                    modifier = Modifier.weight(0.4f)
                )

                Divider(
                    modifier = Modifier
                        .height(40.dp)
                        .width(1.dp),
                    color = Color.Gray
                )

                Text(
                    text = perro.location,
                    fontSize = 15.sp,
                    color = Color.Black,
                    modifier = Modifier
                        .weight(0.6f)
                        .padding(start = 16.dp)
                )
            }
        }
    }
}