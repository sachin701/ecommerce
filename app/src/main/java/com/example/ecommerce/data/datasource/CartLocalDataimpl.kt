package com.example.ecommerce.data.datasource

import com.example.ecommerce.data.datasource.db.CartDao
import javax.inject.Inject

class CartLocalDataimpl @Inject constructor(
    private val dao : CartDao
)
