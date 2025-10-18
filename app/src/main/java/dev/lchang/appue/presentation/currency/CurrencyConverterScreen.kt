package dev.lchang.appue.presentation.currency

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
import java.text.NumberFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CurrencyConverterScreen(navController: NavController) {
    var amount by remember { mutableStateOf("") }
    val conversionTypes = listOf("USD a PEN", "PEN a USD")
    var expanded by remember { mutableStateOf(false) }
    var selectedConversion by remember { mutableStateOf(conversionTypes[0]) }
    var result by remember { mutableStateOf<String?>(null) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val usdToPenRate = 3.80

    fun formatResult(value: Double, currencyCode: String): String {
        val format = NumberFormat.getCurrencyInstance(Locale("es", "PE"))
        if (currencyCode == "USD") {
            format.currency = java.util.Currency.getInstance("USD")
        } else {
            format.currency = java.util.Currency.getInstance("PEN")
        }
        return format.format(value)
    }

    fun convertCurrency() {
        val amountToConvert = amount.toDoubleOrNull()
        if (amountToConvert == null || amountToConvert <= 0) {
            errorMessage = "Por favor, ingresa un monto válido y positivo."
            result = null
            return
        }

        errorMessage = null
        val convertedAmount = if (selectedConversion == "USD a PEN") {
            amountToConvert * usdToPenRate
        } else {
            amountToConvert / usdToPenRate
        }

        val resultCurrency = if (selectedConversion == "USD a PEN") "PEN" else "USD"
        result = formatResult(convertedAmount, resultCurrency)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Conversor de Divisas", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = amount,
            onValueChange = { amount = it },
            label = { Text("Monto a convertir") },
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
                    value = selectedConversion,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Tipo de Conversión") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    modifier = Modifier.menuAnchor().fillMaxWidth()
                )
                ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    conversionTypes.forEach { conversion ->
                        DropdownMenuItem(
                            text = { Text(conversion) },
                            onClick = {
                                selectedConversion = conversion
                                expanded = false
                            }
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(onClick = { convertCurrency() }) {
            Text("Convertir")
        }

        Spacer(modifier = Modifier.height(16.dp))

        errorMessage?.let {
            Text(text = it, color = MaterialTheme.colorScheme.error)
        }

        result?.let {
            Text("Resultado: $it", style = MaterialTheme.typography.headlineSmall)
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