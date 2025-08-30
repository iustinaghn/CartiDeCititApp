package com.example.cartidecititapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.cartidecititapp.data.AppDatabase
import com.example.cartidecititapp.model.Carte
import com.example.cartidecititapp.NoteCarte
import com.example.cartidecititapp.repository.CarteRepository
import com.example.cartidecititapp.repository.NoteRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class NotesFragment : Fragment() {

    private lateinit var carteRepository: CarteRepository
    private lateinit var noteRepository: NoteRepository

    private lateinit var spinnerCarti: Spinner
    private lateinit var etDataFinalizarii: EditText
    private lateinit var etImpresii: EditText
    private lateinit var etCitate: EditText
    private lateinit var btnSalveaza: Button
    private lateinit var recyclerView: RecyclerView
    private lateinit var noteAdapter: NoteAdapter

    private var listaCarti: List<Carte> = emptyList()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val view = inflater.inflate(R.layout.fragment_notes, container, false)

        initRepositories()
        initViews(view)
        incarcaCartiFavorite()
        incarcaNotiteSalvate()

        btnSalveaza.setOnClickListener { salveazaNotita() }

        return view
    }

    private fun initRepositories() {
        val db = AppDatabase.getDatabase(requireContext())
        carteRepository = CarteRepository(db.carteDao())
        noteRepository = NoteRepository(db.noteDao())
    }

    private fun initViews(view: View) {
        spinnerCarti = view.findViewById(R.id.spinnerCartiFavorite)
        etDataFinalizarii = view.findViewById(R.id.etDataFinalizarii)
        etImpresii = view.findViewById(R.id.etImpresii)
        etCitate = view.findViewById(R.id.etCitate)
        btnSalveaza = view.findViewById(R.id.btnSalveaza)

        recyclerView = view.findViewById(R.id.recyclerViewNotes)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        noteAdapter = NoteAdapter()
        recyclerView.adapter = noteAdapter
    }

    private fun incarcaCartiFavorite() {
        viewLifecycleOwner.lifecycleScope.launch {
            listaCarti = withContext(Dispatchers.IO) {
                carteRepository.getFavoriteCarti()
            }

            val titluri = listaCarti.map { it.titlu }
            val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, titluri)
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinnerCarti.adapter = adapter
        }
    }

    private fun salveazaNotita() {
        val indexSelectat = spinnerCarti.selectedItemPosition
        val carteSelectata = listaCarti.getOrNull(indexSelectat)

        val data = etDataFinalizarii.text.toString().trim()
        val impresii = etImpresii.text.toString().trim()
        val citate = etCitate.text.toString().trim()

        if (carteSelectata == null || data.isEmpty() || impresii.isEmpty()) {
            Toast.makeText(requireContext(), "Completează toate câmpurile!", Toast.LENGTH_SHORT).show()
            return
        }

        val notita = NoteCarte(
            carteId = carteSelectata.id,
            titluCarte = carteSelectata.titlu,
            dataFinalizarii = data,
            impresii = impresii,
            citate = citate
        )

        viewLifecycleOwner.lifecycleScope.launch {
            withContext(Dispatchers.IO) {
                noteRepository.insertNote(notita)
            }
            Toast.makeText(requireContext(), "Notiță salvată pentru: ${carteSelectata.titlu}", Toast.LENGTH_SHORT).show()
            curataCampuri()
            incarcaNotiteSalvate()
        }
    }

    private fun curataCampuri() {
        etDataFinalizarii.text.clear()
        etImpresii.text.clear()
        etCitate.text.clear()
    }

    private fun incarcaNotiteSalvate() {
        viewLifecycleOwner.lifecycleScope.launch {
            val notite = withContext(Dispatchers.IO) {
                noteRepository.getAllNotes()
            }
            noteAdapter.submitList(notite)
        }
    }
}
