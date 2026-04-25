package com.example.italianmenuapp

import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST
// cổng giao tiếp
interface ApiService {
    // 1. Lấy danh sách món ăn
    @GET("api.php")
    suspend fun getProducts(): List<Product>

    // 2. Thêm món ăn mới
    @FormUrlEncoded
    @POST("add_product.php")
    suspend fun addProduct(
        @Field("ProductName") name: String,
        @Field("ProductDescription") description: String,
        @Field("ProductPrice") price: String
    ): Response<ResponseBody>

    // 3. Cập nhật món ăn
    @FormUrlEncoded
    @POST("update_product.php")
    suspend fun updateProduct(
        @Field("ProductID") id: Int,
        @Field("ProductName") name: String,
        @Field("ProductDescription") description: String,
        @Field("ProductPrice") price: String
    ): Response<ResponseBody>

    // 4. Xóa món ăn
    @FormUrlEncoded
    @POST("delete_product.php")
    suspend fun deleteProduct(
        @Field("ProductID") id: Int // Chữ P, I, D phải viết hoa đúng như PHP nhận
    ): Response<ResponseBody>
}