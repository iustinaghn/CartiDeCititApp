package com.example.cartidecititapp

import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.NavHostFragment
import com.example.cartidecititapp.api.RetrofitClient
import com.example.cartidecititapp.api.toCarte
import com.example.cartidecititapp.data.AppDatabase
import com.example.cartidecititapp.model.Carte
import com.example.cartidecititapp.model.CarteCuDescriere
import com.example.cartidecititapp.repository.CarteRepository
import com.example.cartidecititapp.repository.CarteCuDescriereRepository
import com.google.android.material.navigation.NavigationView
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class BooksActivity : AppCompatActivity() {

    private lateinit var drawerLayout: DrawerLayout
    private lateinit var carteRepository: CarteRepository
    private lateinit var carteCuDescriereRepository: CarteCuDescriereRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_books)

        val email = intent.getStringExtra("email")
        val prefs = getSharedPreferences("user_prefs", MODE_PRIVATE)
        val savedEmail = prefs.getString("user_email", null)

        if (savedEmail == email) {
            val themePref = prefs.getString("theme", "Light")
            AppCompatDelegate.setDefaultNightMode(
                if (themePref == "Dark") AppCompatDelegate.MODE_NIGHT_YES
                else AppCompatDelegate.MODE_NIGHT_NO
            )
        }

        drawerLayout = findViewById(R.id.drawerLayout)
        val btnDrawer = findViewById<ImageButton>(R.id.btnDrawer)
        btnDrawer.setOnClickListener {
            drawerLayout.openDrawer(GravityCompat.START)
        }

        val navigationView = findViewById<NavigationView>(R.id.navigationView)
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController

        navigationView.setNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.welcomeFragment -> navController.navigate(R.id.welcomeFragment)
                R.id.nav_favorite -> navController.navigate(R.id.favoriteFragment)
                R.id.nav_toread -> navController.navigate(R.id.toReadFragment)
                R.id.nav_notes -> navController.navigate(R.id.notesFragment)
            }
            drawerLayout.closeDrawer(GravityCompat.START)
            true
        }

        val navGraph = navController.navInflater.inflate(R.navigation.nav_graph)
        val bundle = Bundle().apply { putString("email", email) }
        navGraph.setStartDestination(R.id.welcomeFragment)
        navController.setGraph(navGraph, bundle)

        lifecycleScope.launch {
            val db = withContext(Dispatchers.IO) {
                AppDatabase.getDatabase(applicationContext)
            }

            carteRepository = CarteRepository(db.carteDao())
            carteCuDescriereRepository = CarteCuDescriereRepository(db.carteCuDescriereDao())

            withContext(Dispatchers.IO) {
                val count = carteRepository.getCartiCount()
                println("Carti in baza de date: $count")

                if (count == 0) {
                    try {
                        val response = RetrofitClient.apiService.cautaCarti("harry potter")
                        val cartiDinApi = response.docs.map { it.toCarte() }
                        carteRepository.insertCarti(cartiDinApi)
                        println("Carti din API salvate în baza de date.")
                    } catch (e: Exception) {
                        e.printStackTrace()
                        println("Eroare la preluarea din API.")
                    }
                }

                val carti = carteRepository.getAllCarti()
                carti.forEach {
                    println("Carte: ${it.titlu} - ${it.autor}")
                }

                // Exemplu pentru CarteCuDescriere (opțional)
                // carteCuDescriereRepository.adaugaCarte(
                //     CarteCuDescriere(titlu = "Baltagul", descriere = "Roman polițist rural")
                // )
                // val cartiDescrise = carteCuDescriereRepository.toateCartileCuDescriere()
                // cartiDescrise.forEach {
                //     println("Descriere: ${it.titlu} - ${it.descriere}")
                // }
            }
        }
    }
}
