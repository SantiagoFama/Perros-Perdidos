package com.example.appprueba

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.appprueba.ui.theme.AppBackground
import com.example.appprueba.ui.theme.AppPruebaTheme
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppPruebaTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = AppBackground
                ) {
                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = "menu_principal"
                    ) {
                        composable(route = "menu_principal") {
                            MenuPrincipalScreen(navController = navController)
                        }
                        composable(route = "publicar_perro") {
                            PublicarPerroScreen(navController = navController)
                        }
                        composable(route = "ver_mapa") {
                            MapaScreen(navController = navController)
                        }
                    }
                }
            }
        }
    }
}
