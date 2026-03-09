package com.example.proyectopracticas.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class Product(
    @PrimaryKey(autoGenerate = true)
    var id: Int,
    var name: String,
    var price: Double,
    var inStock: Int,
    var minimumInStock: Int,
    var disabledProduct: Boolean = false,
    var productPhotoPath: String
)