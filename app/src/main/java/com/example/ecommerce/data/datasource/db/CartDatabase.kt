package com.example.ecommerce.data.datasource.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.ecommerce.model.product.CartEntity

@Database(entities = [CartEntity::class], version = 1)
abstract class CartDatabase : RoomDatabase(){

    abstarct fun cartDao(): CartDao
}
