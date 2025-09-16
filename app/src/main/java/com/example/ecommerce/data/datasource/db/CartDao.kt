package com.example.ecommerce.data.datasource.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.ecommerce.model.product.CartEntity


@Dao
interface CartDao{

    @Insert
    suspend fun addProductToCart(cartEntity: CartEntity)

    @Query("DELETE FROM CartEntity WHERE id == :productId")
    suspend fun removeProductFromCart(productId:Int)
}