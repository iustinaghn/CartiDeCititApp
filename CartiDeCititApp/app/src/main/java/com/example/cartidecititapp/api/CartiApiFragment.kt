package com.example.cartidecititapp.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.cartidecititapp.R
import com.example.cartidecititapp.adapter.CarteAdapter
import com.example.cartidecititapp.api.RetrofitClient
import com.example.cartidecititapp.api.toCarte
import com.example.cartidecititapp.data.AppDatabase
import com.example.cartidecititapp.model.Carte
import com.example.cartidecititapp.repository.CarteRepository
import com.example.cartidecititapp.viewmodel.CarteViewModel
import com.example.cartidecititapp.viewmodel.CarteViewModelFactory
import kotlinx.coroutines.launch

class CartiApiFragment : Fragment() {

    private lateinit var etCautare: EditText
    private lateinit var btnCauta: Button
    private lateinit var recyclerView: RecyclerView
    private lateinit var carteAdapter: CarteAdapter
    private lateinit var carteViewModel: CarteViewModel

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val view = inflater.inflate(R.layout.fragment_carti_api, container, false)

        etCautare = view.findViewById(R.id.etCautare)
        btnCauta = view.findViewById(R.id.btnCauta)
        recyclerView = view.findViewById(R.id.recyclerViewCarti)

        // Inițializare ViewModel
        val dao = AppDatabase.getDatabase(requireContext()).carteDao()
        val repository = CarteRepository(dao)
        val factory = CarteViewModelFactory(repository)
        carteViewModel = ViewModelProvider(this, factory)[CarteViewModel::class.java]

        // Inițializare adapter cu callback pentru salvare
        carteAdapter = CarteAdapter { carteActualizata ->
            carteViewModel.adaugaCarte(carteActualizata)
            Toast.makeText(requireContext(), "Carte salvată!", Toast.LENGTH_SHORT).show()
        }

        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = carteAdapter

        btnCauta.setOnClickListener {
            val query = etCautare.text.toString().trim()
            if (query.isNotEmpty()) {
                cautaCarti(query)
            } else {
                Toast.makeText(requireContext(), "Introdu un titlu!", Toast.LENGTH_SHORT).show()
            }
        }

        return view
    }

    private fun cautaCarti(query: String) {
        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val response = RetrofitClient.apiService.cautaCarti(query)
                val cartiDinApi = response.docs.map { it.toCarte() }
                carteAdapter.setCarti(cartiDinApi)
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Eroare la încărcarea datelor", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
