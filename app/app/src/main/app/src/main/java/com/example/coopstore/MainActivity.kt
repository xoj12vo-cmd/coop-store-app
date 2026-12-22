package com.example.coopstore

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

data class Product(val id: Int, val name: String, val price: Int, val stock: Int)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CoopStoreApp()
        }
    }
}

@Composable
fun CoopStoreApp() {
    var products by remember {
        mutableStateOf(
            listOf(
                Product(1, "สมุดปกแข็ง", 25, 15),
                Product(2, "ปากกาน้ำเงิน", 12, 30),
                Product(3, "น้ำดื่มขวด", 10, 20)
            )
        )
    }
    var totalSales by remember { mutableStateOf(0) }
    var message by remember { mutableStateOf("พร้อมขายสินค้า") }

    Scaffold(
        topBar = {
            @OptIn(ExperimentalMaterial3Api::class)
            TopAppBar(title = { Text("ร้านสหกรณ์") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            Text("ยอดขายรวม: $totalSales บาท", style = MaterialTheme.typography.titleMedium)
            Text(message, style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(12.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(products, key = { it.id }) { item ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier
                                .padding(12.dp)
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(item.name, style = MaterialTheme.typography.titleSmall)
                                Text("ราคา ${item.price} บาท | คงเหลือ ${item.stock}")
                            }
                            Button(
                                enabled = item.stock > 0,
                                onClick = {
                                    if (item.stock <= 0) {
                                        message = "สินค้า ${item.name} หมดสต็อก"
                                        return@Button
                                    }
                                    products = products.map {
                                        if (it.id == item.id) it.copy(stock = it.stock - 1) else it
                                    }
                                    totalSales += item.price
                                    message = "ขาย ${item.name} สำเร็จ"
                                }
                            ) {
                                Text("ขาย 1")
                            }
                        }
                    }
                }
            }
        }
    }
}
