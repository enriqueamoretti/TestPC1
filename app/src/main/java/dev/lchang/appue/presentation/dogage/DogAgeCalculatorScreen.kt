package dev.lchang.appue.presentation.dogage

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DogAgeCalculatorScreen(navController: NavController) {
    var dogAge by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }
    val sizes = listOf("Pequeño", "Mediano", "Grande")
    var selectedSize by remember { mutableStateOf(sizes[0]) }
    var calculatedAge by remember { mutableStateOf<Int?>(null) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    fun calculateDogAge() {
        val age = dogAge.toIntOrNull()
        if (age == null || age <= 0) {
            errorMessage = "Por favor, ingresa una edad válida y positiva."
            calculatedAge = null
            return
        }

        errorMessage = null
        calculatedAge = when (selectedSize) {
            "Pequeño" -> age * 5
            "Mediano" -> age * 6
            "Grande" -> age * 7
            else -> 0
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Calculadora de Edad Canina", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = dogAge,
            onValueChange = { dogAge = it },
            label = { Text("Edad de tu perro (años humanos)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))

        Box(modifier = Modifier.fillMaxWidth()) {
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = selectedSize,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Tamaño del perro") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    modifier = Modifier.menuAnchor().fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    sizes.forEach { size ->
                        DropdownMenuItem(
                            text = { Text(size) },
                            onClick = {
                                selectedSize = size
                                expanded = false
                            }
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(onClick = { calculateDogAge() }) {
            Text("Calcular Edad")
        }

        Spacer(modifier = Modifier.height(16.dp))

        errorMessage?.let {
            Text(text = it, color = MaterialTheme.colorScheme.error)
        }

        calculatedAge?.let {
            Text("¡Tu perro tiene $it años perrunos! ¡Guau!", style = MaterialTheme.typography.headlineSmall)
        }

        Spacer(modifier = Modifier.weight(1f))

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