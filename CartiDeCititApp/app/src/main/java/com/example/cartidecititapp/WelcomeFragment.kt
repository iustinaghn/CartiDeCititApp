package com.example.cartidecititapp

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.ImageButton
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.navigation.fragment.findNavController
import com.example.cartidecititapp.adapter.CarteAdapter
import com.example.cartidecititapp.data.AppDatabase
import com.example.cartidecititapp.repository.CarteRepository
import com.example.cartidecititapp.viewmodel.CarteViewModel
import com.example.cartidecititapp.viewmodel.CarteViewModelFactory

class WelcomeFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: CarteAdapter
    private lateinit var carteViewModel: CarteViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_welcome, container, false)

        // Buton profil (dreapta sus)
        val btnProfile = view.findViewById<ImageButton>(R.id.btnProfile)
        btnProfile.setOnClickListener {
            findNavController().navigate(R.id.profilFragment)
        }

        // Emailul utilizatorului
        val prefs = requireActivity().getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
        val userEmail = prefs.getString("user_email", "utilizator")
        val welcomeTextView = view.findViewById<TextView>(R.id.tvWelcome)
        welcomeTextView.text = "Bine ai venit, $userEmail!"

        // Inițializare ViewModel
        val dao = AppDatabase.getDatabase(requireContext()).carteDao()
        val repository = CarteRepository(dao)
        val factory = CarteViewModelFactory(repository)
        carteViewModel = ViewModelProvider(this, factory)[CarteViewModel::class.java]

        // Inițializare adapter cu callback pentru inimioară
        adapter = CarteAdapter { carteActualizata ->
            carteViewModel.updateCarte(carteActualizata)
        }

        // Inițializare RecyclerView
        recyclerView = view.findViewById(R.id.recyclerViewCarti)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter

        // Observare LiveData din ViewModel (doar din Room)
        carteViewModel.incarcaCarti()
        carteViewModel.carti.observe(viewLifecycleOwner) { lista ->
            adapter.setCarti(lista)
        }

        return view
    }
}
