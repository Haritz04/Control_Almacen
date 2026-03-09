package com.example.proyectopracticas.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.proyectopracticas.R
import com.example.proyectopracticas.database.entities.User

class UserAdapter(
    private var userList: List<User>,
    private val onUserClick: (User) -> Unit
) :
    RecyclerView.Adapter<UserAdapter.UserViewHolder>() {

    class UserViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgItem: ImageView = itemView.findViewById(R.id.imgUser)
        val txtNombre: TextView = itemView.findViewById(R.id.txtNameUser)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.user_item, parent, false)
        return UserViewHolder(view)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        userList = userList.sortedByDescending { it.admin }
        val user = userList[position]
        holder.txtNombre.text = user.name

        // Falta insertar la foto

        holder.itemView.setOnClickListener {
            onUserClick(user)
        }
    }

    override fun getItemCount(): Int = userList.size

    fun update(users: MutableList<User>) {
        userList = users
        notifyDataSetChanged()
    }
}