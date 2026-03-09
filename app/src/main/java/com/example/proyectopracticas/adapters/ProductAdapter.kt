package com.example.proyectopracticas.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.proyectopracticas.R
import com.example.proyectopracticas.database.entities.Product

class ProductAdapter(
    private var productList: List<Product>,
    private val onProductClick: (Product) -> Unit
) :
    RecyclerView.Adapter<ProductAdapter.UserViewHolder>() {

    class UserViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgItem: ImageView = itemView.findViewById(R.id.imgProduct)
        val txtNombre: TextView = itemView.findViewById(R.id.txtNameProduct)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.product_item, parent, false)
        return UserViewHolder(view)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        productList = productList.filter { it.disabledProduct }
        val product = productList[position]
        holder.txtNombre.text = product.name

        // Falta insertar la foto

        holder.itemView.setOnClickListener {
            onProductClick(product)
        }
    }

    override fun getItemCount(): Int = productList.size

    fun update(users: MutableList<Product>) {
        productList = users
        notifyDataSetChanged()
    }
}