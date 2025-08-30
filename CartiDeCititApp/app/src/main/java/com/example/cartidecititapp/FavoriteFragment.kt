package com.example.cartidecititapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.cartidecititapp.adapter.CarteAdapter
import com.example.cartidecititapp.model.Carte
import com.example.cartidecititapp.repository.CarteRepository
import com.example.cartidecititapp.data.AppDatabase
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class FavoriteFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: CarteAdapter
    private lateinit var carteRepository: CarteRepository

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_favorite, container, false)

        // Inițializare baza de date și repository
        val db = AppDatabase.getDatabase(requireContext())
        carteRepository = CarteRepository(db.carteDao())

        // Inițializare RecyclerView și Adapter
        recyclerView = view.findViewById(R.id.recyclerViewFavorite)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        adapter = CarteAdapter { carteActualizata ->
            viewLifecycleOwner.lifecycleScope.launch {
                withContext(Dispatchers.IO) {
                    carteRepository.updateCarte(carteActualizata)
                }
                // Reîncarcă lista de favorite după update
                val cartiFavorite = withContext(Dispatchers.IO) {
                    carteRepository.getFavoriteCarti()
                }
                adapter.setCarti(cartiFavorite)
            }
        }

        recyclerView.adapter = adapter

        // Încărcare inițială a cărților favorite
        viewLifecycleOwner.lifecycleScope.launch {
            val cartiFavorite = withContext(Dispatchers.IO) {
                carteRepository.getFavoriteCarti()
            }
            adapter.setCarti(cartiFavorite)
        }

        return view
    }
}
