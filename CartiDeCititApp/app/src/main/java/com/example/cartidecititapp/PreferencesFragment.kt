package com.example.cartidecititapp

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment

class PreferencesFragment : Fragment() {

    private lateinit var radioGroup: RadioGroup
    private lateinit var spinner: Spinner
    private lateinit var prefs: SharedPreferences

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_preferences, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        radioGroup = view.findViewById(R.id.radioGroupTheme)
        spinner = view.findViewById(R.id.spinnerGenres)

        prefs = requireActivity().getSharedPreferences("user_prefs", Context.MODE_PRIVATE)

        // Setăm spinner-ul cu opțiuni
        val genres = arrayOf("Fantasy", "Thriller", "Romance", "Science Fiction")
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, genres)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        loadPreferences()

        radioGroup.setOnCheckedChangeListener { _, checkedId ->
            val theme = when (checkedId) {
                R.id.radioLight -> "Light"
                R.id.radioDark -> "Dark"
                else -> "Light"
            }

            prefs.edit().putString("theme", theme).apply()

            // Aplicăm efectiv tema și recreăm activitatea
            val mode = if (theme == "Dark") {
                AppCompatDelegate.MODE_NIGHT_YES
            } else {
                AppCompatDelegate.MODE_NIGHT_NO
            }
            AppCompatDelegate.setDefaultNightMode(mode)

            requireActivity().recreate() // Refacem activitatea ca să se vadă tema imediat
        }

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>, view: View?, position: Int, id: Long
            ) {
                val selectedGenre = parent.getItemAtPosition(position).toString()
                prefs.edit().putString("genre", selectedGenre).apply()
            }

            override fun onNothingSelected(parent: AdapterView<*>) {}
        }
    }

    private fun loadPreferences() {
        val savedTheme = prefs.getString("theme", "Light")
        val savedGenre = prefs.getString("genre", "Fantasy")

        if (savedTheme == "Dark") {
            radioGroup.check(R.id.radioDark)
        } else {
            radioGroup.check(R.id.radioLight)
        }

        val genres = arrayOf("Fantasy", "Thriller", "Romance", "Science Fiction")
        val index = genres.indexOf(savedGenre)
        if (index != -1) {
            spinner.setSelection(index)
        }
    }
}
