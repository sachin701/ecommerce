package com.example.ecommerce.data.datasource

import com.example.ecommerce.model.product.CartEntity
import retrofit2.Response

interface CartLocalData{
    suspend fun addproductTocart(cartEntity: CartEntity) : Response<Unit>
    suspend fun removeProductFromCart(productId: Int): Response<Unit>
    suspend fun getCart():Response<List<CartEntity>>
    suspend fun findCartItem(productId: Int): Response<CartEntity>
    suspend fun increaseCartItemCount(cartItemID : Int) : Response<Unit>
    suspend fun decreaseCartItemCount(cartItemID : Int) : Response<Unit>
    suspend fun deleteAllItemsFromCart(): Response<Unit>
}