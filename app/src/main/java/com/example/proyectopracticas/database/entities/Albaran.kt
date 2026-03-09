package com.example.proyectopracticas.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "albaranes")
data class Albaran (
    @PrimaryKey(autoGenerate = true)
    var id: Int,
    var cif: String,
    var name: String,
    var price: Double,
    var paid: Boolean,
    var date: Long,  //Fecha en milisegundos
    var albaranPhotoPath: String
)