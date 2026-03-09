package com.example.proyectopracticas.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.proyectopracticas.database.entities.Product

@Dao
interface ProductDao {
    @Query("select * from products")
    fun getAll() : MutableList <Product>
    @Insert
    fun insert(product: Product)
    @Insert
    fun insertAll(products: List<Product>)
}