package com.example.cartidecititapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cartidecititapp.api.RetrofitClient
import com.example.cartidecititapp.api.toCarte
import com.example.cartidecititapp.model.Carte
import com.example.cartidecititapp.repository.CarteRepository
import kotlinx.coroutines.launch

class CarteViewModel(private val repository: CarteRepository) : ViewModel() {

    private val _carti = MutableLiveData<List<Carte>>()
    val carti: LiveData<List<Carte>> get() = _carti

    private val _favoriteCarti = MutableLiveData<List<Carte>>()
    val favoriteCarti: LiveData<List<Carte>> get() = _favoriteCarti

    fun incarcaCarti() {
        viewModelScope.launch {
            _carti.postValue(repository.getAllCarti())
        }
    }

    fun incarcaFavorite() {
        viewModelScope.launch {
            _favoriteCarti.postValue(repository.getFavoriteCarti())
        }
    }

    fun adaugaCarte(carte: Carte) {
        viewModelScope.launch {
            repository.insertCarte(carte)
            incarcaCarti()
        }
    }

    fun stergeCarte(carte: Carte) {
        viewModelScope.launch {
            repository.stergeCarte(carte)
            incarcaCarti()
        }
    }

    fun updateCarte(carte: Carte) {
        viewModelScope.launch {
            repository.updateCarte(carte)
            incarcaCarti()
        }
    }

    fun adaugaLaFavorite(carteId: Int) {
        viewModelScope.launch {
            repository.adaugaLaFavorite(carteId)
            incarcaFavorite()
        }
    }

    private val _cartiDinApi = MutableLiveData<List<Carte>>()
    val cartiDinApi: LiveData<List<Carte>> get() = _cartiDinApi

    fun cautaCartiDinApi(query: String) {
        viewModelScope.launch {
            try {
                val raspuns = RetrofitClient.apiService.cautaCarti(query)
                val cartiConvertite = raspuns.docs.map { it.toCarte() }
                _cartiDinApi.postValue(cartiConvertite)
            } catch (e: Exception) {
                e.printStackTrace()
                _cartiDinApi.postValue(emptyList())
            }
        }
    }


}
