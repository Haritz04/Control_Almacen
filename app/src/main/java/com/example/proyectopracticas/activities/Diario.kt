package com.example.proyectopracticas.activities

import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.proyectopracticas.R
import com.example.proyectopracticas.adapters.UserAdapter
import com.example.proyectopracticas.database.MyDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class Diario : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_diario)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val db = MyDatabase(this)
        val recyclerView = findViewById<RecyclerView>(R.id.userList)
        recyclerView.layoutManager = GridLayoutManager(this, 3)
        val usersAdapter = UserAdapter(mutableListOf()){user ->
            val productPanel = findViewById<LinearLayout>(R.id.panelProductos)
            productPanel.visibility = View.VISIBLE
        }
        recyclerView.adapter = usersAdapter
        val insertExampleUsers = lifecycleScope.launch(Dispatchers.IO) {
            /*val sampleUsers = listOf(
                User(0, "Juan", "Pérez", true, true, "", "", ""),
                User(0, "María", "Gómez", true, true, "", "", ""),
                User(0, "Carlos", "Ramírez", true, false, "", "", ""),
                User(0, "Ana", "Torres", true, false, "", "", ""),
                User(0, "Luis", "Martínez", true, false, "", "", "")
            )
            db.getUserDao().insertAll(sampleUsers)*/
        }
        lifecycleScope.launch {
            insertExampleUsers.join()
            val userList = withContext(Dispatchers.IO) {
                db.getUserDao().getAll()
            }
            usersAdapter.update(userList)
        }

        /*
        Usar para guardar imagenes de productos y usuarios en el movil
        fun saveImageToInternalStorage(context: Context, bitmap: Bitmap, fileName: String): String {
            val file = File(context.filesDir, fileName) // ruta privada
            FileOutputStream(file).use { out ->
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
            }
            return file.absolutePath // ruta para acceder después
        }

        Usar para obtener la imagen almacenada correspondiente al producto o usuario
        fun loadImageFromInternalStorage(filePath: String): Bitmap? {
            return BitmapFactory.decodeFile(filePath)
        }
         */
    }
}