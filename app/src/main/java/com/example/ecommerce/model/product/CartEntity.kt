package com.example.ecommerce.model.product

import androidx.compose.runtime.Immutable
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Immutable
@Entity
data class CartEntity(

    @PrimaryKey
    @ColumnInfo("id")
    val id : Int,

    @ColumnInfo("price")
    val price : String,

    @ColumnInfo("title")
    val title : String,

    @ColumnInfo("image")
    val image: String,

    @ColumnInfo("count")
    val count: Int

)
