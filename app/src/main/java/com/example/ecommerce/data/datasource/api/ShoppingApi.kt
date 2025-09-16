package com.example.ecommerce.data.datasource.api

import com.example.ecommerce.model.product.Product
import com.example.ecommerce.utils.EndPoints
import retrofit2.http.GET


interface ShoppingApi{

    @GET(EndPoints.PRODUCT)
    suspend fun getProducts(): List<Product>
}