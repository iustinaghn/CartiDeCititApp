package com.example.cartidecititapp

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class ProfilFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_profile, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val prefs = requireActivity().getSharedPreferences("user_prefs", Context.MODE_PRIVATE)

        // Citim numele și preferințele
        val userName = prefs.getString("name", "Utilizator")
        val theme = prefs.getString("theme", "-")
        val genre = prefs.getString("genre", "-")

        // Afișăm în ecran
        view.findViewById<TextView>(R.id.tvUserName).text = "Salut, $userName!"
        view.findViewById<TextView>(R.id.tvThemePref).text = "Tema: $theme"
        view.findViewById<TextView>(R.id.tvGenrePref).text = "Gen preferat: $genre"

        // Buton spre preferințe
        view.findViewById<Button>(R.id.btnEditPreferences).setOnClickListener {
            findNavController().navigate(R.id.preferencesFragment)
        }

        // Buton logout – șterge datele și trimite la login
        view.findViewById<Button>(R.id.btnLogout).setOnClickListener {
            prefs.edit().clear().apply()
            val intent = Intent(requireContext(), MainActivity::class.java)
            startActivity(intent)
            requireActivity().finish()
        }
    }
}
