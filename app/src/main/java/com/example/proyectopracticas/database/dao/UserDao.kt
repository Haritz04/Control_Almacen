package com.example.proyectopracticas.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.proyectopracticas.database.entities.User

@Dao
interface UserDao {
    @Query("select * from users")
    fun getAll() : MutableList <User>
    @Insert
    fun insert(user: User)
    @Insert
    fun insertAll(users: List<User>)
}