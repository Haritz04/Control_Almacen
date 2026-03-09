package com.example.proyectopracticas.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.proyectopracticas.database.dao.AlbaranDao
import com.example.proyectopracticas.database.dao.ProductDao
import com.example.proyectopracticas.database.dao.UserDao
import com.example.proyectopracticas.database.entities.Albaran
import com.example.proyectopracticas.database.entities.Product
import com.example.proyectopracticas.database.entities.User

@Database(entities = [User::class, Product::class, Albaran::class], version = 1)
abstract class MyDatabase : RoomDatabase() {

    companion object {

        @Volatile
        private var instance: MyDatabase? = null

        private val LOCK = Any()

        operator fun invoke(context: Context) = instance ?: synchronized(LOCK) {
            instance ?: buildDatabase(context).also { instance = it }
        }

        private fun buildDatabase(context: Context) = Room.databaseBuilder(
            context,
            MyDatabase::class.java,
            "myDataBase"
        )
            .build()
    }

    abstract fun getUserDao(): UserDao
    abstract fun getProductDao(): ProductDao
    abstract fun getAlbaranDao(): AlbaranDao

}