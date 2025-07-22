package com.example.task7

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Brightness4
import androidx.compose.material.icons.filled.Brightness7
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun CalculatorScreen() {
    val context = LocalContext.current

    var number1 by remember { mutableStateOf("") }
    var number2 by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    var isDarkMode by remember { mutableStateOf(false) }

    MaterialTheme(
        colorScheme = if (isDarkMode) darkColorScheme() else lightColorScheme()
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    IconButton(onClick = { isDarkMode = !isDarkMode }) {
                        Icon(
                            imageVector = if (isDarkMode) Icons.Filled.Brightness7 else Icons.Filled.Brightness4,
                            contentDescription = "Toggle Theme"
                        )
                    }
                }

                TextField(
                    value = number1,
                    onValueChange = { number1 = it },
                    label = { Text("Enter First Number") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                TextField(
                    value = number2,
                    onValueChange = { number2 = it },
                    label = { Text("Enter Second Number") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Button(onClick = {
                        result = calculate(number1, number2, "+", context)
                    }) { Text("+") }

                    Button(onClick = {
                        result = calculate(number1, number2, "-", context)
                    }) { Text("-") }

                    Button(onClick = {
                        result = calculate(number1, number2, "*", context)
                    }) { Text("×") }

                    Button(onClick = {
                        result = calculate(number1, number2, "/", context)
                    }) { Text("÷") }
                }

                Text(
                    text = "Result: $result",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Button(
                    onClick = {
                        number1 = ""
                        number2 = ""
                        result = ""
                        Toast.makeText(context, "Reset Successful", Toast.LENGTH_SHORT).show()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Reset")
                }
            }
        }
    }
}

fun calculate(num1: String, num2: String, operator: String, context: android.content.Context): String {
    if (num1.isBlank() || num2.isBlank()) {
        Toast.makeText(context, "Please enter both numbers", Toast.LENGTH_SHORT).show()
        return ""
    }

    val n1 = num1.toDoubleOrNull()
    val n2 = num2.toDoubleOrNull()

    if (n1 == null || n2 == null) {
        Toast.makeText(context, "Invalid input", Toast.LENGTH_SHORT).show()
        return ""
    }

    return when (operator) {
        "+" -> (n1 + n2).toString()
        "-" -> (n1 - n2).toString()
        "*" -> (n1 * n2).toString()
        "/" -> {
            if (n2 == 0.0) {
                Toast.makeText(context, "Cannot divide by zero", Toast.LENGTH_SHORT).show()
                ""
            } else (n1 / n2).toString()
        }
        else -> ""
    }
}
