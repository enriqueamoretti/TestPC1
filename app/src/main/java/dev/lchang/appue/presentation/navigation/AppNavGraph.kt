package dev.lchang.appue.presentation.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import dev.lchang.appue.presentation.auth.LoginScreen
import dev.lchang.appue.presentation.auth.RegisterScreen
import dev.lchang.appue.presentation.catalog.TechProductsCatalogScreen
import dev.lchang.appue.presentation.currency.CurrencyConverterScreen
import dev.lchang.appue.presentation.dogage.DogAgeCalculatorScreen
import dev.lchang.appue.presentation.home.HomeScreen
import dev.lchang.appue.presentation.home.MainScreen
import dev.lchang.appue.presentation.permissions.GalleryPermissionsScreen

@Composable
fun AppNavGraph(){

    val navController = rememberNavController()

    NavHost(navController = navController,
        startDestination = "main"){

        composable("main") { MainScreen(navController) }

        composable("dog_age_calculator") {
            DogAgeCalculatorScreen(navController)
        }

        composable("currency_converter") {
            CurrencyConverterScreen(navController)
        }

        composable("tech_products_catalog") {
            TechProductsCatalogScreen(navController)
        }

        composable("register") { RegisterScreen(navController) }
        composable ("login") { LoginScreen(navController) }

        composable ("home") {
            DrawerScaffold(navController) {
                HomeScreen()
            }
        }
        composable ("permissions") {
            DrawerScaffold(navController) {
                GalleryPermissionsScreen()
            }
        }
        composable ("Favorites") {
            DrawerScaffold(navController) {
                Text("Pantalla de favoritos próximamente")
            }
        }
    }
}