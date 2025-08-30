package com.example.cartidecititapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.cartidecititapp.R
import com.example.cartidecititapp.model.Carte

class CarteAdapter(
    private val onFavoriteToggle: (Carte) -> Unit
) : RecyclerView.Adapter<CarteAdapter.CarteViewHolder>() {

    private val carti = mutableListOf<Carte>()

    fun setCarti(nouaLista: List<Carte>) {
        carti.clear()
        carti.addAll(nouaLista)
        notifyDataSetChanged()
    }

    inner class CarteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitlu: TextView = itemView.findViewById(R.id.tvTitluCarte)
        val tvAutor: TextView = itemView.findViewById(R.id.tvAutorCarte)
        val ivHeart: ImageView = itemView.findViewById(R.id.ivHeart)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarteViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.carte_item, parent, false)
        return CarteViewHolder(view)
    }

    override fun onBindViewHolder(holder: CarteViewHolder, position: Int) {
        val carte = carti[position]

        holder.tvTitlu.text = carte.titlu
        holder.tvAutor.text = carte.autor

        val iconRes = if (carte.isFavorite) {
            R.drawable.ic_heart_filled
        } else {
            R.drawable.ic_heart_outline
        }

        holder.ivHeart.setImageDrawable(
            ContextCompat.getDrawable(holder.itemView.context, iconRes)
        )

        holder.ivHeart.setOnClickListener {
            val carteActualizata = carte.copy(isFavorite = !carte.isFavorite)
            carti[position] = carteActualizata
            notifyItemChanged(position)
            onFavoriteToggle(carteActualizata)
        }
    }

    override fun getItemCount(): Int = carti.size
}
