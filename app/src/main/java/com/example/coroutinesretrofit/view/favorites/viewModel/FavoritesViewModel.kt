package com.example.coroutinesretrofit.view.favorites.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.coroutinesretrofit.data.model.Product
import com.example.coroutinesretrofit.data.repo.ProductRepository
import kotlinx.coroutines.launch

class FavoritesViewModel(
    private val repository: ProductRepository
) : ViewModel() {

    private val _favorites = MutableLiveData<List<Product>>()
    val favorites: LiveData<List<Product>> = _favorites

    fun removeFromFavorites(product: Product) {
        viewModelScope.launch {
            repository.removeFromFavorites(product)
            loadFavorites()
        }
    }

    fun loadFavorites() {
        viewModelScope.launch {
            _favorites.value = repository.getFavorites()
        }
    }
}

