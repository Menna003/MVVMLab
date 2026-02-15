package com.example.coroutinesretrofit.view.listOfProducts.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.coroutinesretrofit.data.model.Product
import com.example.coroutinesretrofit.data.repo.ProductRepository
import kotlinx.coroutines.launch

class ProductViewModel(
    private val repository: ProductRepository
) : ViewModel() {

    private val _products = MutableLiveData<List<Product>>()
    val products: LiveData<List<Product>> = _products

    init {
        loadProducts()
    }

    private fun loadProducts() {
        viewModelScope.launch {
            val apiProducts = repository.getProductsFromApi()
            val favoriteIds = repository.getFavoriteIds()

            val updatedList = apiProducts.map {
                it.copy(isFavorite = favoriteIds.contains(it.id))
            }

            _products.value = updatedList
        }
    }

    fun toggleFavorite(product: Product) {
        viewModelScope.launch {
            if (product.isFavorite) {
                repository.removeFromFavorites(product)
            } else {
                repository.addToFavorites(product)
            }

            _products.value = _products.value?.map {
                if (it.id == product.id)
                    it.copy(isFavorite = !product.isFavorite)
                else it
            }
        }
    }
}