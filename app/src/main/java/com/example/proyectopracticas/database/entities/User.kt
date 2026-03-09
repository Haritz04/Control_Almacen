package com.example.proyectopracticas.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User (
    @PrimaryKey (autoGenerate = true)
    var id: Int,
    var name: String,
    var lastName: String,
    var disabledUser: Boolean = false,
    var admin: Boolean,
    var adminPass: String,
    var adminEmail: String,
    var profilePhotoPath: String,
)