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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appprueba.ui.theme.AppGreen
import com.example.appprueba.ui.theme.AppPruebaTheme

// 1. Define una clase de datos para el perro
data class Dog(
    val id: Int,
    val name: String,
    val location: String,
    val imageRes: Int // Usará el ID del drawable (ej. R.drawable.roco)
)

// 2. Crea los datos de ejemplo
// 2. Crea los datos de ejemplo
val dummyDogList = listOf(
    Dog(1, "Roco", "Av. 40 N°768", R.drawable.perro1),
    Dog(2, "Teo", "Av. Siempre viva N°1203", R.drawable.perro2),
    Dog(3, "Locki", "Edificio Vistamar N°961", R.drawable.perro3),
    Dog(4, "Tobi", "Calle 18 N°2161", R.drawable.perro4)
)

// 3. Crea el Composable para la pantalla principal
@Composable
fun LostDogsScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Título
        Text(
            text = "Perros Perdidos cerca tuyo",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            modifier = Modifier.padding(vertical = 16.dp)
        )

        // Botón "Publicar perro"
        Button(
            onClick = { /* TODO: Acción para publicar */ },
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = AppGreen),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text("Publicar perro", color = Color.White, fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Lista de perros
        LazyColumn(
            modifier = Modifier.weight(1f), // Hace que la lista ocupe el espacio disponible
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(dummyDogList) { dog ->
                DogListItem(dog = dog)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Botón "Ver en el Mapa"
        Button(
            onClick = { /* TODO: Acción para ver mapa */ },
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

// 4. Crea el Composable para cada ítem de la lista
@Composable
fun DogListItem(dog: Dog, modifier: Modifier = Modifier) {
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
                painter = painterResource(id = dog.imageRes),
                contentDescription = "Foto de ${dog.name}",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape)
            )

            Spacer(modifier = Modifier.width(16.dp))

            // Nombre y Ubicación
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = dog.name,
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
                    text = dog.location,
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

// 5. (Opcional) Agrega un Preview para ver tu diseño
@Preview(showBackground = true)
@Composable
fun LostDogsScreenPreview() {
    AppPruebaTheme {
        // Usa un Surface con el color de fondo para el preview
        Surface(color = com.example.appprueba.ui.theme.AppBackground) {
            // Reemplaza las imágenes de R.drawable por el ícono de la app
            // SOLO PARA EL PREVIEW, ya que no puede encontrar R.drawable.roco
            val previewDogs = listOf(
                Dog(1, "Roco", "Av. 40 N°768", R.mipmap.ic_launcher),
                Dog(2, "Teo", "Av. Siempre viva N°1203", R.mipmap.ic_launcher),
                Dog(3, "Locki", "Edificio Vistamar N°961", R.mipmap.ic_launcher),
                Dog(4, "Tobi", "Calle 18 N°2161", R.mipmap.ic_launcher)
            )
            // Llama a la pantalla principal, pero sin la lista real
            // (Esta es una forma de hacerlo, o puedes crear un `LostDogsScreen`
            // que acepte la lista como parámetro)
            Text("El preview real se verá en el emulador. Asegúrate de tener las imágenes en drawable.")
        }
    }
}