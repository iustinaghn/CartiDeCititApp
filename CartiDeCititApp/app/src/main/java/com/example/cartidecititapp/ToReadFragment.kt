package com.example.cartidecititapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.cartidecititapp.adapter.CarteCuDescriereAdapter
import com.example.cartidecititapp.data.AppDatabase
import com.example.cartidecititapp.model.CarteCuDescriere
import com.example.cartidecititapp.repository.CarteCuDescriereRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ToReadFragment : Fragment() {

    private lateinit var adapter: CarteCuDescriereAdapter
    private lateinit var repository: CarteCuDescriereRepository
    private val cartiDeCitit = mutableListOf<CarteCuDescriere>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_to_read, container, false)

        val etTitlu = view.findViewById<EditText>(R.id.etTitluCarte)
        val etDescriere = view.findViewById<EditText>(R.id.etDescriereCarte)
        val btnAdauga = view.findViewById<Button>(R.id.btnAdaugaCarte)
        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerToRead)

        val db = AppDatabase.getDatabase(requireContext())
        repository = CarteCuDescriereRepository(db.carteCuDescriereDao())

        adapter = CarteCuDescriereAdapter(cartiDeCitit)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter

        // Încarcă cărțile existente din baza de date
        viewLifecycleOwner.lifecycleScope.launch {
            val cartiDinDB = withContext(Dispatchers.IO) {
                repository.toateCartileCuDescriere()
            }
            cartiDeCitit.clear()
            cartiDeCitit.addAll(cartiDinDB)
            adapter.notifyDataSetChanged()
        }

        // Adaugă o carte nouă
        btnAdauga.setOnClickListener {
            val titlu = etTitlu.text.toString().trim()
            val descriere = etDescriere.text.toString().trim()

            if (titlu.isNotBlank()) {
                val carteNoua = CarteCuDescriere(titlu = titlu, descriere = descriere)

                viewLifecycleOwner.lifecycleScope.launch {
                    withContext(Dispatchers.IO) {
                        repository.adaugaCarte(carteNoua)
                    }

                    // Reîncarcă lista după inserare
                    val cartiActualizate = withContext(Dispatchers.IO) {
                        repository.toateCartileCuDescriere()
                    }
                    cartiDeCitit.clear()
                    cartiDeCitit.addAll(cartiActualizate)
                    adapter.notifyDataSetChanged()

                    etTitlu.text.clear()
                    etDescriere.text.clear()
                }
            }
        }

        return view
    }
}
