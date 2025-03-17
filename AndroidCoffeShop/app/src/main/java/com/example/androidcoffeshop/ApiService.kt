package com.example.androidcoffeshop

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.Path

data class CartUpdateRequest(
    val id: Int,
    val count:Int,
    val size:String,
    val product: Int
)

data class CartResponse(
    val total_price: Double
)

interface ApiService {
    @GET("product_list/")
    suspend fun getProducts(): List<Product>

    @GET("category_list/")
    suspend fun getCategories(): List<Category>

    @GET("cart_item/")
    suspend fun getCart(): List<Cart>

    @GET("cart_item/5/")
    suspend fun getFullCartPrice(): Call<CartResponse>
    @PUT("cart_item/{id}/")
    suspend fun addCount(@Path("id") id: Int, @Body request: CartUpdateRequest): List<Cart> // Fixed return type

    @PUT("cart_item/{id}/")
    suspend fun subCount(@Path("id") id: Int, @Body request: CartUpdateRequest): List<Cart> // Fixed return type

    @DELETE("cart_item/{id}/")
    suspend fun delCount(@Path("id") id: Int): Void // Removed Call<Void> and used proper return type
}