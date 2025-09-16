package com.example.ecommerce.domain

import com.example.ecommerce.model.product.CartEntity
import com.example.ecommerce.model.product.Product
import com.example.ecommerce.model.product.ProductEntity
import retrofit2.Response

interface ShoppingRepository {

    suspend fun getProducts() : Response<List<Product>>

    suspend fun addProduct(getProductEntity: ProductEntity) : Response<Unit>

    suspend fun getAllProducts(): Response<List<ProductEntity>>

    suspend fun getCart() : Response<List<CartEntity>>

    suspend fun findCartItem(productId : Int): Response<CartEntity>
}