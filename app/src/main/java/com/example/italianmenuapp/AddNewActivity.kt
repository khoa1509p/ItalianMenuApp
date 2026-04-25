package com.example.italianmenuapp

import android.app.Activity
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

class AddNewActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                AddNewProductScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddNewProductScreen() {
    // Các biến để lưu trữ dữ liệu người dùng gõ vào
    var name by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }

    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope() // Dùng để chạy tác vụ mạng ngầm

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Thêm Món Ăn Mới") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Tên món ăn (VD: Pizza Hải Sản)") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Mô tả chi tiết") },
                modifier = Modifier.fillMaxWidth(),
                maxLines = 3
            )

            OutlinedTextField(
                value = price,
                onValueChange = { price = it },
                label = { Text("Giá tiền (VD: 150000)") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    // Kiểm tra xem có ô nào bị bỏ trống không
                    if (name.isNotEmpty() && description.isNotEmpty() && price.isNotEmpty()) {
                        coroutineScope.launch {
                            try {
                                // Gọi hàm gửi dữ liệu lên Server
                                val response = RetrofitClient.instance.addProduct(name, description, price)
                                if (response.isSuccessful) {
                                    Toast.makeText(context, "Thêm thành công!", Toast.LENGTH_SHORT).show()
                                    // Đóng màn hình này và quay lại màn hình chính
                                    (context as? Activity)?.finish()
                                } else {
                                    Toast.makeText(context, "Lỗi Server, chưa thêm được!", Toast.LENGTH_SHORT).show()
                                }
                            } catch (e: Exception) {
                                Toast.makeText(context, "Lỗi kết nối: ${e.message}", Toast.LENGTH_SHORT).show()
                            }
                        }
                    } else {
                        Toast.makeText(context, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) {
                Text("Lưu món ăn")
            }
        }
    }
}