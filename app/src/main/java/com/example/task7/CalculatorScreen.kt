package com.example.task7

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun CalculatorScreen(
    isDarkMode: Boolean,
    onToggleTheme: () -> Unit
) {
    var number1 by remember { mutableStateOf("") }
    var number2 by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.End,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = if (isDarkMode) "Dark Mode" else "Light Mode")
            Switch(checked = isDarkMode, onCheckedChange = { onToggleTheme() })
        }

        TextField(
            value = number1,
            onValueChange = { number1 = it },
            label = { Text("Enter first number") },
            keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number),
            singleLine = true
        )

        TextField(
            value = number2,
            onValueChange = { number2 = it },
            label = { Text("Enter second number") },
            keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number),
            singleLine = true
        )

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = { result = calculate(number1, number2, "+") }) { Text("+") }
            Button(onClick = { result = calculate(number1, number2, "-") }) { Text("-") }
            Button(onClick = { result = calculate(number1, number2, "*") }) { Text("×") }
            Button(onClick = { result = calculate(number1, number2, "/") }) { Text("÷") }
        }

        Text(text = "Result: $result", style = MaterialTheme.typography.headlineSmall)

        Button(onClick = {
            number1 = ""
            number2 = ""
            result = ""
        }) {
            Text("Reset")
        }
    }
}

fun calculate(num1: String, num2: String, op: String): String {
    val n1 = num1.toDoubleOrNull()
    val n2 = num2.toDoubleOrNull()

    return if (n1 != null && n2 != null) {
        when (op) {
            "+" -> (n1 + n2).toString()
            "-" -> (n1 - n2).toString()
            "*" -> (n1 * n2).toString()
            "/" -> if (n2 != 0.0) (n1 / n2).toString() else "Cannot divide by zero"
            else -> "Invalid operation"
        }
    } else {
        "Invalid input"
    }
}
