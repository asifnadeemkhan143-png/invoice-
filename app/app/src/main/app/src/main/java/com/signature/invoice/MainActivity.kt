
package com.signature.invoice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class Invoice(
    val id: Int,
    val shopName: String,
    val amount: String,
    val date: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                InvoiceApp()
            }
        }
    }
}

@Composable
fun InvoiceApp() {
    var shopName by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var invoices by remember { mutableStateOf(listOf<Invoice>()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "SIGNATURE INVOICE",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = shopName,
            onValueChange = { shopName = it },
            label = { Text("Shop / Customer Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = amount,
            onValueChange = { amount = it },
            label = { Text("Invoice Amount (PKR)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                if (shopName.isNotBlank() && amount.isNotBlank()) {
                    val date = SimpleDateFormat(
                        "dd-MM-yyyy",
                        Locale.getDefault()
                    ).format(Date())

                    invoices = invoices + Invoice(
                        id = invoices.size + 1,
                        shopName = shopName,
                        amount = amount,
                        date = date
                    )

                    shopName = ""
                    amount = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("SAVE INVOICE")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "INVOICE HISTORY",
            style = MaterialTheme.typography.titleLarge
        )

        LazyColumn {
            items(invoices) { invoice ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 5.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("Shop: ${invoice.shopName}")
                        Text("Amount: Rs. ${invoice.amount}")
                        Text("Date: ${invoice.date}")
                    }
                }
            }
        }
    }
}
