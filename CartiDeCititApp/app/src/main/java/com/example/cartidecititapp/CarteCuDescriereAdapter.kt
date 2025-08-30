package com.example.cartidecititapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.cartidecititapp.R
import com.example.cartidecititapp.model.CarteCuDescriere

class CarteCuDescriereAdapter(private val lista: List<CarteCuDescriere>) :
    RecyclerView.Adapter<CarteCuDescriereAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvTitlu: TextView = view.findViewById(R.id.tvTitlu)
        val tvDescriere: TextView = view.findViewById(R.id.tvDescriere)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_carte_descriere, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val carte = lista[position]
        holder.tvTitlu.text = carte.titlu
        holder.tvDescriere.text = carte.descriere
    }

    override fun getItemCount(): Int = lista.size
}
