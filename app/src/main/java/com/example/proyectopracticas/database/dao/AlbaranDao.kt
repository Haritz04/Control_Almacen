package com.example.proyectopracticas.database.dao

import androidx.room.Dao
import androidx.room.Query
import com.example.proyectopracticas.database.entities.Albaran

@Dao
interface AlbaranDao {
    @Query("select * from albaranes")
    fun getAll() : MutableList<Albaran>
}