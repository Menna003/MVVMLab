package com.example.coroutinesretrofit.view.details.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.coroutinesretrofit.data.model.Product
import com.example.coroutinesretrofit.data.repo.ProductRepository
import kotlinx.coroutines.launch

class DetailsViewModel(
    private val repository: ProductRepository
) : ViewModel() {

    private var productId: Int = -1

    private val _product = MutableLiveData<Product?>()
    val product: LiveData<Product?> = _product

    fun setProductId(id: Int) {
        productId = id
    }

    fun loadProduct() {
        viewModelScope.launch {
            val products = repository.getProductsFromApi()
            _product.value = products.find { it.id == productId }
        }
    }
}