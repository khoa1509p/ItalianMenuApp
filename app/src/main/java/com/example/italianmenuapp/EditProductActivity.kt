package com.example.italianmenuapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

class EditProductActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Nhận dữ liệu từ màn hình chính gửi sang
        val id = intent.getIntExtra("p_id", -1)
        val oldName = intent.getStringExtra("p_name") ?: ""
        val oldDesc = intent.getStringExtra("p_desc") ?: ""
        val oldPrice = intent.getStringExtra("p_price") ?: ""

        setContent {
            MaterialTheme {
                var name by remember { mutableStateOf(oldName) }
                var desc by remember { mutableStateOf(oldDesc) }
                var price by remember { mutableStateOf(oldPrice) }
                val scope = rememberCoroutineScope()

                Column(modifier = Modifier.padding(16.dp).fillMaxSize(), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Chỉnh sửa món ăn", style = MaterialTheme.typography.headlineMedium)

                    OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Tên món") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = desc, onValueChange = { desc = it }, label = { Text("Mô tả") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = price, onValueChange = { price = it }, label = { Text("Giá") }, modifier = Modifier.fillMaxWidth())

                    Button(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = {
                            scope.launch {
                                try {
                                    val response = RetrofitClient.instance.updateProduct(id, name, desc, price)
                                    if (response.isSuccessful) {
                                        Toast.makeText(this@EditProductActivity, "Cập nhật thành công!", Toast.LENGTH_SHORT).show()
                                        finish() // Đóng màn hình quay về danh sách
                                    }
                                } catch (e: Exception) {
                                    Toast.makeText(this@EditProductActivity, "Lỗi: ${e.message}", Toast.LENGTH_SHORT).show()
                                }
                            }
                        }
                    ) {
                        Text("Lưu thay đổi")
                    }
                }
            }
        }
    }
}