package dev.lchang.appue.presentation.catalog

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import java.text.NumberFormat
import java.util.Locale

data class Product(
    val name: String,
    val price: Double,
    val category: String,
    val description: String,
    val imageUrl: String
)

val techProducts = listOf(
    Product(
        name = "Laptop Gamer Lenovo Legion 5",
        price = 5500.00,
        category = "Laptop",
        description = "Procesador de última generación y tarjeta gráfica dedicada.",
        imageUrl = "https://p3-ofp.static.pub//fes/cms/2024/09/12/m1jnssoporjtlmma8zqy3ssoour2yj992790.png"
    ),
    Product(
        name = "Samsung Galaxy S25 Ultra",
        price = 3200.00,
        category = "Smartphone",
        description = "Cámara de alta resolución, pantalla OLED y batería de larga duración.",
        imageUrl = "https://images.samsung.com/pe/smartphones/galaxy-s25-ultra/buy/product_color_silverBlue_MO.png?imbypass=true"
    ),
    Product(
        name = "Galaxy Buds 3 Pro",
        price = 750.00,
        category = "Audifono",
        description = "Cancelación de ruido activa y sonido de alta fidelidad.",
        imageUrl = "https://coolboxpe.vtexassets.com/arquivos/ids/484968/Samsung-Galaxy-Buds-3-Pro_1.jpg?v=638920773953500000"
    ),
    Product(
        name = "Galaxy Watch Ultra",
        price = 1200.00,
        category = "Smartwatch",
        description = "Monitor de actividad física, notificaciones y GPS integrado.",
        imageUrl = "https://images.samsung.com/pe/galaxy-watch-ultra/feature/galaxy-watch-ultra-kv-pc.jpg"
    )
)

fun formatPrice(price: Double): String {
    val format = NumberFormat.getCurrencyInstance(Locale("es", "PE"))
    format.currency = java.util.Currency.getInstance("PEN")
    return format.format(price)
}

@Composable
fun TechProductsCatalogScreen(navController: NavController) {
    val totalPrice = techProducts.sumOf { it.price }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Catálogo de Productos Tecnológicos",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(techProducts) { product ->
                ProductCard(product)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Total Acumulado: ${formatPrice(totalPrice)}",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            navController.navigate("main") {
                popUpTo("main") {
                    inclusive = true
                }
                launchSingleTop = true
            }
        }) {
            Text("Volver al Menú Principal")
        }
    }
}

@Composable
fun ProductCard(product: Product) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Image(
                painter = rememberAsyncImagePainter(product.imageUrl),
                contentDescription = product.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = product.name, style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Categoría: ${product.category}", style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = formatPrice(product.price), style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = product.description, style = MaterialTheme.typography.bodyMedium)
        }
    }
}