package com.example.cartidecititapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.cartidecititapp.databinding.ItemNoteBinding
import com.example.cartidecititapp.NoteCarte

class NoteAdapter : ListAdapter<NoteCarte, NoteAdapter.NoteViewHolder>(NoteDiffCallback()) {

    inner class NoteViewHolder(private val binding: ItemNoteBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(note: NoteCarte) {
            binding.tvTitluCarte.text = note.titluCarte
            binding.tvDataFinalizarii.text = note.dataFinalizarii
            binding.tvImpresii.text = note.impresii
            binding.tvCitate.text = note.citate
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val binding = ItemNoteBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return NoteViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}

class NoteDiffCallback : DiffUtil.ItemCallback<NoteCarte>() {
    override fun areItemsTheSame(oldItem: NoteCarte, newItem: NoteCarte): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: NoteCarte, newItem: NoteCarte): Boolean {
        return oldItem == newItem
    }
}
