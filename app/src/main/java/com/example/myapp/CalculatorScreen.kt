package com.example.myapp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapp.ui.theme.MyappTheme

data class Calculation(
    val number1: String,
    val number2: String,
    val operation: String,
    val result: String
)

@Composable
fun CalculatorScreen(onBack: () -> Unit) {
    var number1 by remember { mutableStateOf("") }
    var number2 by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    var showHistory by remember { mutableStateOf(false) }

    val historyList = remember { mutableStateListOf<Calculation>() }

    fun addToHistory(operation: String, res: String) {
        val calculation = Calculation(
            number1 = number1,
            number2 = number2,
            operation = operation,
            result = res
        )
        historyList.add(0, calculation)
        if (historyList.size > 10) {
            historyList.removeAt(10)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(onClick = onBack) {
                Text("Retour")
            }

            Button(
                onClick = { showHistory = !showHistory }
            ) {
                Text(if (showHistory) "Masquer Historique" else "Afficher Historique")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text("Calculatrice", fontSize = 24.sp)

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = number1,
            onValueChange = { number1 = it },
            label = { Text("Nombre 1") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        TextField(
            value = number2,
            onValueChange = { number2 = it },
            label = { Text("Nombre 2") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val a = number1.toDoubleOrNull() ?: 0.0
                val b = number2.toDoubleOrNull() ?: 0.0
                val res = (a + b).toString()
                result = res
                addToHistory("+", res)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Addition")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                val a = number1.toDoubleOrNull() ?: 0.0
                val b = number2.toDoubleOrNull() ?: 0.0
                val res = (a - b).toString()
                result = res
                addToHistory("-", res)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Soustraction")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                val a = number1.toDoubleOrNull() ?: 0.0
                val b = number2.toDoubleOrNull() ?: 0.0
                val res = (a * b).toString()
                result = res
                addToHistory("×", res)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Multiplication")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                val a = number1.toDoubleOrNull() ?: 0.0
                val b = number2.toDoubleOrNull() ?: 0.0
                val res = if (b != 0.0) {
                    (a / b).toString()
                } else {
                    "Erreur"
                }
                result = res
                addToHistory("÷", res)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Division")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF534AB7)),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "RÉSULTAT",
                    fontSize = 12.sp,
                    color = Color.White.copy(alpha = 0.7f)
                )
                Text(
                    text = if (result.isEmpty()) "0" else result,
                    fontSize = 32.sp,
                    color = Color.White,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }


        if (showHistory) {
            Spacer(modifier = Modifier.height(24.dp))

            Text("Historique", fontSize = 18.sp)

            Spacer(modifier = Modifier.height(8.dp))

            if (historyList.isEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F0))
                ) {
                    Text(
                        text = "Aucun calcul effectué",
                        modifier = Modifier.padding(16.dp),
                        color = Color.Gray
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.height(250.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(historyList) { calc ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F0))
                        ) {
                            Text(
                                text = "${calc.number1} ${calc.operation} ${calc.number2} = ${calc.result}",
                                modifier = Modifier.padding(12.dp),
                                fontSize = 14.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCalculatorScreen() {
    MyappTheme {
        CalculatorScreen(
            onBack = {}
        )
    }
}